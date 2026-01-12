import java.net.InetSocketAddress;
import java.io.IOException;
import java.io.OutputStream;
import java.io.File;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Stream;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpContext;

public class WebApp {
    // Default port to 8080 if not specified
    private static final int DEFAULT_PORT = 8080;

    public static void main(String[] args) throws IOException {
        int portNumber = DEFAULT_PORT;
        
        // Allow user to override port via command line
        if(args.length > 0) {
            try {
                portNumber = Integer.parseInt(args[0]);
            } catch(NumberFormatException e) {
                System.err.println("Invalid port number. Using default: " + DEFAULT_PORT);
            }
        }

        // Configure and start server
        InetSocketAddress address = new InetSocketAddress(portNumber);
        HttpServer server = HttpServer.create(address, 0);
        HttpContext context = server.createContext("/");
        context.setHandler(WebApp::requestHandler);
        
        System.out.println("Starting Campus Navigator Server...");
        System.out.println("Go to: http://localhost:" + portNumber + "/"); // Clickable link
        server.start();
    }

    public static void requestHandler(HttpExchange exchange) {
        try {
            // Log the request
            String query = exchange.getRequestURI().getQuery();     
            System.out.println("Received Request: " + exchange.getRequestURI());

            // Extract args
            Map<String,String> keyValuePairs = parseQuery(query);
            
            // Create backend and frontend objects
            // Ensure campus.dot is in the same directory!
            FrontendInterface frontend = createWorkingFrontend("campus.dot");
            
            // Generate content
            String response = generateResponseHTML(keyValuePairs, frontend);
            String prompts = generatePromptHTML(frontend);
            String html = composeHTML(response, prompts);
        
            // Send response
            byte[] bytes = html.getBytes();
            exchange.sendResponseHeaders(200, bytes.length);
            OutputStream out = exchange.getResponseBody();
            out.write(bytes);
            out.close();
            
        } catch (Exception e) {
            System.err.println("Error handling request: " + e.getMessage());
            e.printStackTrace();
            try { 
                exchange.sendResponseHeaders(500, -1); 
            } catch(IOException i) { } 
        }
    }

    private static Map<String,String> parseQuery(String query) {
        HashMap<String,String> map = new HashMap<>();
        if(query != null && !query.isEmpty()) {
            Stream.of(query.split("&")).forEach(arg -> {
                String[] pair = arg.split("=");
                if(pair.length == 2) {
                    map.put(pair[0], pair[1]);
                }
            });
        }
        return map;
    }

    private static FrontendInterface createWorkingFrontend(String filename) throws IOException {
        GraphADT<String,Double> graph = new DijkstraGraph<>();
        BackendInterface backend = new Backend(graph);
        backend.loadGraphData(filename);            
        FrontendInterface frontend = new Frontend(backend);
        return frontend;
    }

    private static String generateResponseHTML(Map<String,String> keyValuePairs, FrontendInterface frontend) {
        String response = "<div id=\"response\">";
        if(keyValuePairs.containsKey("start") && keyValuePairs.containsKey("end")) {
            response += frontend.generateShortestPathResponseHTML(
                keyValuePairs.get("start"), keyValuePairs.get("end")) + "</div>";
        } else if(keyValuePairs.containsKey("from")) {
            response += frontend.generateClosestDestinationsFromAllResponseHTML(
                keyValuePairs.get("from")) + "</div>";
        } else {
            response += "</div>";
        }
        return response;
    }

    private static String generatePromptHTML(FrontendInterface frontend) {
        String firstPrompt = "<div id=\"firstPrompt\">" + frontend.generateShortestPathPromptHTML() + "</div>";
        String secondPrompt = "<div id=\"secondPrompt\">" + frontend.generateClosestDestinationsFromAllPromptHTML() + "</div>";
        return firstPrompt + secondPrompt;
    }

    private static String composeHTML(String response, String prompts) throws IOException {
        StringBuilder html = new StringBuilder();
        // Ensure template.html is in the same directory
        try (Scanner in = new Scanner(new File("template.html"))) {
            while(in.hasNextLine()) {
                html.append(in.nextLine()).append("\n");
            }
        }
        
        String result = html.toString();
        result = result.replace("", response);
        result = result.replace("", prompts);
        return result;
    }
}