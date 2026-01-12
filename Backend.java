import java.util.HashMap;
import java.util.Map;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.ArrayList;



public class Backend implements BackendInterface {

    private GraphADT<String, Double> graph;
    
    public Backend(GraphADT<String, Double> graph) {
        this.graph = graph;
    }
    
    /**
     * Loads graph data from a dot file. Deletes the existing graph before loading.
     * @param filename the path to a dot file to read graph data from
     * @throws IOException if there was any problem reading from this file
     */
    @Override
    public void loadGraphData(String filename) throws IOException {
        List<String> allNodes = graph.getAllNodes();
        for (String node : allNodes) {
            graph.removeNode(node);
        }

        // Open the DOT file for reading
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        // Pattern to match edges: "Node A" -> "Node B" [seconds=123.45];
        Pattern edgePattern = Pattern.compile("\"([^\"]+)\"\\s*->\\s*\"([^\"]+)\"\\s*\\[seconds=([\\d.]+)\\];");

        while ((line = reader.readLine()) != null) {
            line = line.trim();

            // Skip irrelevant lines
            if (line.isEmpty() || line.startsWith("//") || line.startsWith("/*") || line.startsWith("digraph") || line.equals("{") || line.equals("}")) {
                continue;
            }

            // Match edge lines
            Matcher matcher = edgePattern.matcher(line);
            if (matcher.matches()) {
                String fromNode = matcher.group(1);
                String toNode = matcher.group(2);
                double weight = Double.parseDouble(matcher.group(3));

                // Add nodes if not already in the graph
                if (!graph.containsNode(fromNode)) {
                    graph.insertNode(fromNode);
                }
                if (!graph.containsNode(toNode)) {
                    graph.insertNode(toNode);
                }

                // Insert edge
                graph.insertEdge(fromNode, toNode, weight);
            }
        }

        reader.close();
    }
    
    /**
     * Returns a list of all locations (node data) available in the graph.
     * @return list of all location names
     */
    @Override
    public List<String> getListOfAllLocations() {
      return graph.getAllNodes();
    }
    
    /**
     * Returns the sequence of locations along the shortest path from startLocation to endLocation,
     * or an empty list if no such path 
     s.
     * @param startLocation the start location of the path
     * @param endLocation the end location of the path
     * @return a list with the nodes along the shortest path
     */
    @Override
    public List<String> findLocationsOnShortestPath(String startLocation, String endLocation) {
        return graph.shortestPathData(startLocation, endLocation);
    }
    
    /**
     * Returns the walking times in seconds between each two nodes on the shortest path,
     * or an empty list if no such path exists.
     * @param startLocation the start location of the path
     * @param endLocation the end location of the path
     * @return a list with the walking times in seconds
     */
    @Override
    public List<Double> findTimesOnShortestPath(String startLocation, String endLocation) {
      List<String> path = graph.shortestPathData(startLocation, endLocation);
        
        // If path exists, compute the walking times between nodes on the path
        if (!path.isEmpty()) {
            List<Double> times = new ArrayList<>();
            for (int i = 0; i < path.size() - 1; i++) {
                String from = path.get(i);
                String to = path.get(i + 1);
                // Get the walking time between nodes from the graph
                times.add(graph.getEdge(from, to));
            }
            return times;
        }
        
        // Return empty list if no path exists
        return new ArrayList<>();
    }
    
    /**
     * Returns the location that can be reached in the shortest total time from all the specified start locations.
     * @param startLocations the list of locations to minimize travel time from
     * @return the location that can be reached in the shortest total time
     * @throws NoSuchElementException if no destination can be reached from all start locations
     */
    @Override
    public String getClosestDestinationFromAll(List<String> startLocations) throws NoSuchElementException {
        // Check if any of the start locations do not exist in the graph
        for (String start : startLocations) {
            if (!graph.containsNode(start)) {
                System.out.println(start);
                throw new NoSuchElementException("Start location does not exist: " + start);
            }
        }
    
        // Initialize a map to store the sum of travel times for each destination
        Map<String, Double> destinationTravelTimeSum = new HashMap<>();
    
        // For each destination node, sum the shortest path costs from each start location
        for (String destination : graph.getAllNodes()) {
            double totalTime = 0.0;
            for (String start : startLocations) {
                try {
                    totalTime += graph.shortestPathCost(start, destination);
                } catch (NoSuchElementException e) {
                    // If there's no valid path from start to destination, this destination is invalid
                    totalTime = Double.POSITIVE_INFINITY;
                    break;
                }
            }
            destinationTravelTimeSum.put(destination, totalTime);
        }
    
        // Find the destination with the smallest total travel time
        String closestDestination = null;
        double minTotalTime = Double.POSITIVE_INFINITY;
        for (Map.Entry<String, Double> entry : destinationTravelTimeSum.entrySet()) {
            if (entry.getValue() < minTotalTime) {
                minTotalTime = entry.getValue();
                closestDestination = entry.getKey();
            }
        }
    
        // If no valid destination is found, throw an exception
        if (closestDestination == null) {
            throw new NoSuchElementException("No destination reachable from all start locations.");
        }
    
        return closestDestination;
  }
}

    
    
    
    
    



