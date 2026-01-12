import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.*;

public class BackendTests {

    /**
     * This test checks that loadGraphData correctly parses a .dot file and populates the graph.
     */
    @Test
    public void backendTest1() throws IOException {
        MockGraph graph = new MockGraph();
        Backend backend = new Backend(graph);
        backend.loadGraphData("campus.dot"); // you should have a test.dot file with valid format for real tests
	List<String> s = backend.getListOfAllLocations();
        assertTrue(graph.containsNode("Memorial Union"), "Graph should contain node Memorial Union after loading"+s);
        assertTrue(graph.containsEdge("Memorial Union", "Science Hall"), "Graph should contain edge Memorial Union--Science Hall after loading");
    }

    /**
     * This test checks that getListOfAllLocations returns the correct set of nodes in the graph.
     */
    @Test
    public void backendTest2() {
        MockGraph graph = new MockGraph();
        graph.insertNode("X");
        graph.insertNode("Y");
        Backend backend = new Backend(graph);

        List<String> locations = backend.getListOfAllLocations();
        assertEquals(2, locations.size(), "Should return 2 locations");
        assertTrue(locations.contains("X"));
        assertTrue(locations.contains("Y"));
    }

    /**
     * This test checks that findLocationsOnShortestPath, findTimesOnShortestPath, and
     * getClosestDestinationFromAll correctly delegate and process results from the graph.
     */
    @Test
    public void backendTest3() {
        MockGraph graph = new MockGraph();
        graph.insertNode("Start");
        graph.insertNode("Mid");
        graph.insertNode("End");
        graph.insertEdge("Start", "Mid", 2.0);
        graph.insertEdge("Mid", "End", 3.0);

        Backend backend = new Backend(graph);
        List<String> path = backend.findLocationsOnShortestPath("Start", "End");
        List<Double> times = backend.findTimesOnShortestPath("Start", "End");
        String closest = backend.getClosestDestinationFromAll(List.of("Start"));

        assertEquals(List.of("Start", "Mid", "End"), path);
        assertEquals(List.of(2.0, 3.0), times);
        assertEquals("Mid", closest);
    }

    /**
     * A basic mock implementation of GraphADT for testing.
     */
    private static class MockGraph implements GraphADT<String, Double> {
        private final Map<String, Map<String, Double>> adjacencyList = new HashMap<>();

        public boolean insertNode(String data) {
            if (data == null || adjacencyList.containsKey(data)) return false;
            adjacencyList.put(data, new HashMap<>());
            return true;
        }

        public boolean removeNode(String data) {
            if (!adjacencyList.containsKey(data)) return false;
            adjacencyList.remove(data);
            for (Map<String, Double> edges : adjacencyList.values()) {
                edges.remove(data);
            }
            return true;
        }

        public boolean containsNode(String data) {
            return adjacencyList.containsKey(data);
        }

        public List<String> getAllNodes() {
            return new ArrayList<>(adjacencyList.keySet());
        }

        public int getNodeCount() {
            return adjacencyList.size();
        }

        public boolean insertEdge(String pred, String succ, Double weight) {
            if (!containsNode(pred) || !containsNode(succ) || weight <= 0) return false;
            adjacencyList.get(pred).put(succ, weight);
            return true;
        }

        public boolean removeEdge(String pred, String succ) {
            return adjacencyList.getOrDefault(pred, new HashMap<>()).remove(succ) != null;
        }

        public boolean containsEdge(String pred, String succ) {
            return adjacencyList.getOrDefault(pred, new HashMap<>()).containsKey(succ);
        }

        public Double getEdge(String pred, String succ) {
            if (!containsEdge(pred, succ)) throw new NoSuchElementException();
            return adjacencyList.get(pred).get(succ);
        }

        public int getEdgeCount() {
            int count = 0;
            for (Map<String, Double> edges : adjacencyList.values()) count += edges.size();
            return count;
        }

        public List<String> shortestPathData(String start, String end) {
            if (start.equals("Start") && end.equals("End"))
                return List.of("Start", "Mid", "End");
            return new ArrayList<>();
        }

        public double shortestPathCost(String start, String end) {
            if (start.equals("Start") && end.equals("End")) return 5.0;
            if (start.equals("Start") && end.equals("Mid")) return 2.0;
            if (start.equals("Mid") && end.equals("End")) return 3.0;
            throw new NoSuchElementException();
        }
    }
}
