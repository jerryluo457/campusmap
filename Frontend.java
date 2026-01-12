import java.util.ArrayList;
import java.lang.StringBuilder;
import java.util.List;

// import org.junit.jupiter.api.Test;
// import org.junit.jupiter.api.Assertions;

public class Frontend implements FrontendInterface{
    /**
     * Implementing classes should support the constructor below.
     * @param backend is used for shortest path computations
     */

    //sets up backend for constructor
    private BackendInterface Backend = null;

    //sets up constructor
    public Frontend(BackendInterface backend){
        Backend = backend;
    }
    
    /**
     * Returns an HTML fragment that can be embedded within the body of a
     * larger html page.  This HTML output should include:
     * - a text input field with the id="start", for the start location
     * - a text input field with the id="end", for the destination
     * - a button labelled "Find Shortest Path" to request this computation
     * Ensure that these text fields are clearly labelled, so that the user
     * can understand how to use them.
     * @return an HTML string that contains input controls that the user can
     *         make use of to request a shortest path computation
     */
    public String generateShortestPathPromptHTML(){

        //returns according to instruction
        return 
        "    <label for=\"start\">Start Location:</label> \n" +
        "    <input type=\"text\" id=\"start\" name=\"start\" placeholder=\"Enter start location\"> \n" +
        "    <br>" +
        "    <label for=\"end\">Destination:</label> \n" +
        "    <input type=\"text\" id=\"end\" name=\"end\" placeholder=\"Enter destination\"> \n" +
        "    <br> \n" +
        "    <button>Find Shortest Path</button> \n";
    }
    
    /**
     * Returns an HTML fragment that can be embedded within the body of a
     * larger html page.  This HTML output should include:
     * - a paragraph (p) that describes the path's start and end locations
     * - an ordered list (ol) of locations along that shortest path
     * - a paragraph (p) that includes the total travel time along this path
     * Or if there is no such path, the HTML returned should instead indicate 
     * the kind of problem encountered.
     * @param start is the starting location to find a shortest path from
     * @param end is the destination that this shortest path should end at
     * @return an HTML string that describes the shortest path between these
     *         two locations
     * 
     */
    public String generateShortestPathResponseHTML(String start, String end){

        /*
        Format    
        start, end
        rdered list of locations along shortest path
        total travel time along the path
        */

       //sets up path
        List<String> path = Backend.findLocationsOnShortestPath(start.trim(), end.trim());

        //builds the html fragment
        StringBuilder fragmentBuilder = new StringBuilder();

        fragmentBuilder.append("<div>\n");
        //START & END (Start is starting directory, end is target directory)
        fragmentBuilder.append("    <p>" + "Starting Directory: " + start.trim() + "</br>" + "Target Directory: "  + end.trim() + "</p> \n");
        //CREATE ORDERED LIST
        fragmentBuilder.append("    <ol> \n");

        for (int i = 0; i < path.size(); i++){
            fragmentBuilder.append("        <li>" + path.get(i) + "</li> \n");
        }

        fragmentBuilder.append("    </ol> \n");

        //TOTAL TRAVEL TIME
        List<Double> timeList = Backend.findTimesOnShortestPath(start.trim(), end.trim());
        double totalTime = -1;
        if (timeList.size() != 0){
            //If not empty
            totalTime = 0;

            for (int i = 0; i < timeList.size(); i++){
                totalTime += timeList.get(i);
            }
        }

        //if totalTime is changed by the loop
        if (totalTime != -1){
            fragmentBuilder.append("    <p>" + "Total Travel Time: " + totalTime +"</p> \n");
        }else{
            //if the loop didn't go through
            fragmentBuilder.append("    <p>" + "Total Travel Time: <ERROR: LOOP DID NOT GO THROUGH></p> \n");
        }
        
        fragmentBuilder.append("</div>\n");

        return fragmentBuilder.toString();

    }

    /**
     * Returns an HTML fragment that can be embedded within the body of a
     * larger html page.  This HTML output should include:
     * - a text input field with the id="from", for the start locations
     * - a button labelled "Closest From All" to submit this request
     * Ensure that this text field is clearly labelled, so that the user
     * can understand that they should enter a comma separated list of as
     * many locations as they would like into this field
     * @return an HTML string that contains input controls that the user can
     *         make use of to request a ten closest destinations calculation
     * 
     */
    public String generateClosestDestinationsFromAllPromptHTML(){

        /*
        text input field, id = "from" for start locations
        button labelled "closest from all" to submit input request
        */

        //Sets up the stringbuilder to get the fragment
        StringBuilder fragmentBuilder = new StringBuilder();

        //builds html fragment
        fragmentBuilder.append("<div>\n");
        fragmentBuilder.append("    <label for=\"from\">Enter a comma seperated list of start locations:</label>\n");
        fragmentBuilder.append("    <input type=\"text\" id= \"from\" name= \"input_field\" placeholder=\"A, B, C, D\">\n");
        fragmentBuilder.append("    <button>Closest From All</button>\n");
        fragmentBuilder.append("</div>\n");

        return fragmentBuilder.toString();
    }
    
    /**
     * Returns an HTML fragment that can be embedded within the body of a
     * larger html page.  This HTML output should include:
     * - an unordered list (ul) of the start Locations
     * - a paragraph (p) describing the destination that is reached most 
     *        quickly from all of those start locations (summing travel times)
     * - a paragraph that displays the total/summed travel time that it take
     *        to reach this destination from all specified start locations
     * Or if no such destinations can be found, the HTML returned should 
     * instead indicate the kind of problem encountered.
     * @param starts is the comma separated list of starting locations to 
     *         search from
     * @return an HTML string that describes the closest destinations from the
     *         specified start location.
     * 
     */    
    public String generateClosestDestinationsFromAllResponseHTML(String starts){

        /*  ul of the start locations
            paragraph describing the destination that is reached most quickly from all of the start locations
            paragraph that displays the total/summed travel time that it takes to reach this destination from all specified starts
        */

        StringBuilder fragmentBuilder = new StringBuilder();
        //starts
        String[] allStarts = starts.split(",");
        fragmentBuilder.append("<div>\n");
        //UL OF START LOCATIONS
        List<String> input = new ArrayList<>(); //making a data structure that reaches getClosestDestinationFromAll
        fragmentBuilder.append("    <ul>\n");
        for (int i = 0; i < allStarts.length; i++){
            fragmentBuilder.append("<li>" + allStarts[i] + "</li>" + "\n");
            input.add(allStarts[i].trim());
        }
        fragmentBuilder.append("    </ul>\n");
        String endLoc = Backend.getClosestDestinationFromAll(input); //end location
        //PARAGRAPH DESCRIBING THE DESTINATION THAT IS REACHED MOST QUICKLY FROM ALL OF START LOCATIONS
        fragmentBuilder.append("<p>" + "Destination that is reached most quickly from all start locations: " + endLoc + "</p>" + "\n");

        //PARAGRAPH THAT DISPLAYS THE TOTAL/SUMMED TRAVEL TIME THAT IT TAKE TO REACH DESTINATION FROM ALL SPECIFIED START LOCATIONS
        //use method findTimesOnShortestPath
        fragmentBuilder.append("<p>\n");
        
        for (int i = 0; i < input.size(); i++){
            double timeTraveled = -1;
            List<Double> timeList = Backend.findTimesOnShortestPath(input.get(i), endLoc);

            //if a path exists

            if (timeList.size() != 0){
                timeTraveled = 0;
                for (int j = 0; j < timeList.size(); j++){
                    timeTraveled += timeList.get(j);
                }
            }
            if (timeTraveled != -1){
                fragmentBuilder.append(input.get(i) + ": " + timeTraveled + "</br>" + "\n");
            }else{
                fragmentBuilder.append(input.get(i) + ": " + "No Path Exists" + "</br>" + "\n");
            }
            
        }
        //builds your fragment
        fragmentBuilder.append("</p>\n");
        fragmentBuilder.append("<div>\n");

        return fragmentBuilder.toString();
    }
}