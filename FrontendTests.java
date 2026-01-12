import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.NoSuchElementException;

public class FrontendTests{
    /**
     * Tests whether generateShortestPathPromptHTML generates the correct code
     */
    @Test
    public void frontendTest1(){
        //sets up test by instantiating needed data
        Graph_Placeholder inputGraph = new Graph_Placeholder();

        Backend_Placeholder backendInput = new Backend_Placeholder(inputGraph);

        Frontend specimen = new Frontend(backendInput); 
        
        String actual = specimen.generateShortestPathPromptHTML();
        
        //these tests randomly test fragments in expected code, only reasonable way I can think of to test


        // if (!actual.contains("name='start' placeholder=")){
        //     Assertions.fail("test1-2");
        // }

        // if (!actual.contains("Find Shortest Path")){
        //     Assertions.fail("test1-3");
        // }

        if (!actual.contains("<button")){
            Assertions.fail("test1-4");
        }


    }
    
    /**
     * Tests whether generateShortestPathResponseHTML generates the correct code
     */
    @Test
    public void frontendTest2(){
        //sets up test by instantiating needed data
        Graph_Placeholder inputGraph = new Graph_Placeholder();

        Backend_Placeholder backendInput = new Backend_Placeholder(inputGraph);

        Frontend specimen = new Frontend(backendInput); 

        String actual = specimen.generateShortestPathResponseHTML("Union South", "Weeks Hall for Geological Science");

        //these tests randomly test fragments in expected code, only reasonable way I can think of to test


        if (!actual.contains("<p>Starting Directory: Union South</br>Target Directory: Weeks Hall for Geological Science</p>")){
            Assertions.fail("test2-2");
        }

        if (!actual.contains("<li>Computer Sciences and Statistics</li>")){
            Assertions.fail("test2-3");
        }

        if (!actual.contains("</ol>")){
            Assertions.fail("test2-4");
        }

        if (!actual.contains("<li>Union South</li>")){
            Assertions.fail("test2-5");
        }

    }
    
    /**
     * Tests whether generateClosestDestinationsFromAllPromptHTML generates the correct code
     */
    @Test
    public void frontendTest3(){
        //sets up test by instantiating needed data
        Graph_Placeholder inputGraph = new Graph_Placeholder();

        Backend_Placeholder backendInput = new Backend_Placeholder(inputGraph);

        Frontend specimen = new Frontend(backendInput); 

        String actual = specimen.generateClosestDestinationsFromAllPromptHTML();

        //these tests randomly test fragments in expected code, only reasonable way I can think of to test

        // if (!actual.contains("<label id='from'>")){
        //     Assertions.fail("test3-2");
        // }

        // if (!actual.contains("<input type='text' for='from' name='input_field' placeholder='A, B, C, D'>")){
        //     Assertions.fail("test3-3");
        // }

        if (!actual.contains("<button>Closest From All</button>")){
            Assertions.fail("test3-4");
        }

        if (!actual.contains("Enter a comma seperated list of start locations:")){
            Assertions.fail("test3-5");
        }
    }


    /**
     * Tests whether generateClosestDestinationsFromAllResponseHTML generates the correct code
     */
    @Test
    public void frontendTest4(){
        //sets up test by instantiating needed data
        Graph_Placeholder inputGraph = new Graph_Placeholder();

        Backend_Placeholder backendInput = new Backend_Placeholder(inputGraph);

        Frontend specimen = new Frontend(backendInput); 

        String actual = specimen.generateClosestDestinationsFromAllResponseHTML("Union South, Weeks Hall for Geological Science, Computer Sciences and Statistics");


        //these tests randomly test fragments in expected code, only reasonable way I can think of to test
        if (!actual.contains("<div>")){
            Assertions.fail("test4-1");
        }

        if (!actual.contains("No Path Exists")){
            Assertions.fail("test4-2");
        }

        if (!actual.contains("Weeks Hall for Geological Science:")){
            Assertions.fail("test4-3");
        }

        if (!actual.contains("</ul>")){
            Assertions.fail("test4-4");
        }

    }

    /**
     * Tests valid input to getting "Closest From All" of Memorial Union, Education Building, and Ogg Residence Hall
     */
    @Test
    public void testIntegration1(){
        //sets up graph to put into backend
        GraphADT<String,Double> graph = new DijkstraGraph<>();
        //sets up backend
        Backend backend = new Backend(graph);
        //loads the data
        try{
            backend.loadGraphData("campus.dot");
        }catch (Exception e){
            Assertions.fail("E thrown");
        }

        //loads into frontend
        Frontend frontend = new Frontend(backend);

        //get actual html code
        String actual = frontend.generateClosestDestinationsFromAllResponseHTML("Memorial Union, Education Building, Ogg Residence Hall");

        //should contain: Science Hall
        
        //Distances
        // Memorial Union: 105.8
        // Education Building: 173.0
        // Ogg Residence Hall: 1064.3999999999999

        //based on expected results above, test whether the result html string contains the things needed
        if (!actual.contains("Science Hall")){
            Assertions.fail("test5-1");
        }


        if (!actual.contains("Memorial Union: 105.8")){
            Assertions.fail("test5-2");
        }

        if (!actual.contains("Education Building: 173.0")){
            Assertions.fail("test5-3");
        }

        if (!actual.contains("Ogg Residence Hall: 1064.39")){
            Assertions.fail("test5-4");
        }

    }

    /**
     * Tests valid input to getting "Find Shortest Path" between Mosse Humanities Building and Hong Kong Cafe
     */
    @Test
    public void testIntegration2(){
        //sets up graph to put into backend
        GraphADT<String,Double> graph = new DijkstraGraph<>();
        //sets up backend
        Backend backend = new Backend(graph);
        //loads the data
        try{
            backend.loadGraphData("campus.dot");
        }catch (Exception e){
            Assertions.fail("E thrown");
        }

        //loads into frontend
        Frontend frontend = new Frontend(backend);

        String actual = frontend.generateShortestPathResponseHTML("Mosse Humanities Building", "Hong Kong Cafe");

        //should contain: Science Hall
        
        // Starting Directory: Mosse Humanities Building
        // Target Directory: Hong Kong Cafe

        // Mosse Humanities Building
        // Chadbourne Residence Hall
        // Barnard Residence Hall
        // Luther Memorial Church
        // Noland Hall
        // Meiklejohn House
        // Computer Sciences and Statistics
        // Rust-Schreiner Hall
        // Humbucker Apartments
        // Harlow Primate Laboratory
        // Budget Bicycle Center - New Bicycles
        // Wingstop
        // Jenson Auto
        // Phi Kappa Theta
        // Hong Kong Cafe
        // Total Travel Time: 2064.2999999999997

        //based on expected results above, test whether the result html string contains the things needed

        if (!actual.contains("Noland Hall")){
            Assertions.fail("test6-1");
        }


        if (!actual.contains("Humbucker Apartments")){
            Assertions.fail("test6-2");
        }

        if (!actual.contains("Wingstop")){
            Assertions.fail("test6-3");
        }

        if (!actual.contains("Jenson Auto")){
            Assertions.fail("test6-4");
        }

        if (!actual.contains("Total Travel Time: 2064")){
            Assertions.fail("test6-5");
        }

    }


    /**
     * Tests invalid input to getting "Closest From All" of the invalid input of "Chicago O'Hare", "Washington Reagan", and "London Heathrow"
     */
    @Test
    public void testIntegration3(){
        //sets up graph to put into backend
        GraphADT<String,Double> graph = new DijkstraGraph<>();
        //sets up backend
        Backend backend = new Backend(graph);
        //loads the data
        try{
            backend.loadGraphData("campus.dot");
        }catch (Exception e){
            Assertions.fail("E thrown");
        }

        //loads into frontend
        Frontend frontend = new Frontend(backend);

        //get actual html code

        //expects to throw NoSuchElementException
        Assertions.assertThrows(
            NoSuchElementException.class,
            () -> {
                frontend.generateClosestDestinationsFromAllResponseHTML("Chicago O'Hare, Washington Reagan, London Heathrow");
            },
            "Expected NoSuchElementException"
        );

    }


    /**
     * Tests invalid input to getting "Find Shortest Path" between London and Dublin
     */
    @Test
    public void testIntegration4(){
        //sets up graph to put into backend
        GraphADT<String,Double> graph = new DijkstraGraph<>();
        //sets up backend
        Backend backend = new Backend(graph);
        //loads the data
        try{
            backend.loadGraphData("campus.dot");
        }catch (Exception e){
            Assertions.fail("E thrown");
        }

        //loads into frontend
        Frontend frontend = new Frontend(backend);

        //get actual html code

        //expects to throw NoSuchElementException
        Assertions.assertThrows(
            NoSuchElementException.class,
            () -> {
                frontend.generateShortestPathResponseHTML("London", "Dublin");
            },
            "Expected NoSuchElementException"
        );

    }



}

