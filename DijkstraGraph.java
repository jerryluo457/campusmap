// === CS400 File Header Information ===
// Name: <your full name>
// Email: <your @wisc.edu email address>
// Group and Team: <your group name: two letters, and team color>
// Group TA: <name of your group's ta>
// Lecturer: <name of your lecturer>
// Notes to Grader: <optional extra notes>

//javac: javac -cp .:../junit5.jar DijkstraGraph.java
//java:  java -jar ../junit5.jar -cp . -c DijkstraGraph

import java.util.PriorityQueue;
import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;

/**
 * This class extends the BaseGraph data structure with additional methods for
 * computing the total cost and list of node data along the shortest path
 * connecting a provided starting to ending nodes. This class makes use of
 * Dijkstra's shortest path algorithm.
 */
public class DijkstraGraph<NodeType, EdgeType extends Number> //edgetype is data, nodetype is data type in node
        extends BaseGraph<NodeType, EdgeType>
        implements GraphADT<NodeType, EdgeType> {

    /**
     * While searching for the shortest path between two nodes, a SearchNode
     * contains data about one specific path between the start node and another
     * node in the graph. The final node in this path is stored in its node
     * field. The total cost of this path is stored in its cost field. And the
     * predecessor SearchNode within this path is referened by the predecessor
     * field (this field is null within the SearchNode containing the starting
     * node in its node field).
     *
     * SearchNodes are Comparable and are sorted by cost so that the lowest cost
     * SearchNode has the highest priority within a java.util.PriorityQueue.
     */

    //forms element of priority queue
    protected class SearchNode implements Comparable<SearchNode> {
        public Node node;
        public double cost;
        public SearchNode predecessor;

        public SearchNode(Node node, double cost, SearchNode predecessor) {
            this.node = node;
            this.cost = cost;
            this.predecessor = predecessor;
        }

        public int compareTo(SearchNode other) {
            if (cost > other.cost)
                return +1;
            if (cost < other.cost)
                return -1;
            return 0;
        }
    }

    /**
     * Constructor that sets the map that the graph uses.
     */
    public DijkstraGraph() {
        super(new HashtableMap<>());
    }

    /**
     * This helper method creates a network of SearchNodes while computing the
     * shortest path between the provided start and end locations. The
     * SearchNode that is returned by this method is represents the end of the
     * shortest path that is found: it's cost is the cost of that shortest path,
     * and the nodes linked together through predecessor references represent
     * all of the nodes along that shortest path (ordered from end to start).
     *
     * @param start the data item in the starting node for the path
     * @param end   the data item in the destination node for the path
     * @return SearchNode for the final end node within the shortest path
     * @throws NoSuchElementException when no path from start to end is found
     *                                or when either start or end data do not
     *                                correspond to a graph node
     */
    protected SearchNode computeShortestPath(NodeType start, NodeType end) {

        //check inputs
        if (!this.containsNode(start) || !this.containsNode(end)){
            throw new NoSuchElementException("start or end not in graph");
        }

        // implement in step 5.3
        //note that nodes have array of edges entering and leaving
        PriorityQueue<SearchNode> pq = new PriorityQueue<>();
        //per algorithm from lecture, data=start, cost=0, prev=null
        pq.add(new SearchNode(nodes.get(start), 0, null));

        //stores visited nodes
        HashtableMap<Node, SearchNode> visited = new HashtableMap<>(); 
        //stores data of all visited searchNodes to keep track

        while(!pq.isEmpty()){ //NOT TERMINATING
            // System.out.println("**PING**");
            SearchNode current = pq.poll();
            //checks if visited
            if (!visited.containsKey(current.node)){
                //unvisited
                visited.put(current.node, current); //marks dest as visited
                // dataStore.add(current); //store pred and cost for dest, ONLY POPPED ELEMENTS ARE IN E

                for (Edge e : current.node.edgesLeaving){


                    //note that e are Edges
                    //SearchNode(node, cost, pred)
                    // pq.add(new SearchNode(e.successor.data, (double)this.getEdge(e.predecessor.data, e.successor.data), visited.get(e.predecessor)));

                     //if the successor node is not visited
                    if (!visited.containsKey(e.successor)){
                        double cumEdgeWeight = this.getEdge(e.predecessor.data, e.successor.data).doubleValue() + visited.get(e.predecessor).cost;
                        pq.add(new SearchNode(e.successor, cumEdgeWeight, visited.get(e.predecessor)));
                    }
                }
            }

        }

        //if predecessor of the end is null it means the end is an isolated node of the graph
        //NO DIRECT CONNECTION
        if (visited.get(nodes.get(end)).predecessor == null){ 
            throw new NoSuchElementException("Graph is disconnected");
        }else{
            Node currNode = nodes.get(end); //dummy / iterative variable that will lead path to end
            while (!currNode.data.equals(start)){

                //get the prevous node
                //visited.get(currNode) will get searchNode for the current currNode

                //if predecessor is null it means end is reached, no directed connection
                if (visited.get(currNode).predecessor == null){
                    throw new NoSuchElementException("Graph is disconnected");
                }
                //resets temp/dummy
                currNode = visited.get(currNode).predecessor.node;
            
            }
            //a previous node exists, so return SearchNode of the final node

            return visited.get(nodes.get(end));
        }

        
    }

    /**
     * Returns the list of data values from nodes along the shortest path
     * from the node with the provided start value through the node with the
     * provided end value. This list of data values starts with the start
     * value, ends with the end value, and contains intermediary values in the
     * order they are encountered while traversing this shorteset path. This
     * method uses Dijkstra's shortest path algorithm to find this solution.
     *
     * @param start the data item in the starting node for the path
     * @param end   the data item in the destination node for the path
     * @return list of data item from node along this shortest path
     */
    public List<NodeType> shortestPathData(NodeType start, NodeType end) {
        //Get the searchNode of the end
        //a SearchNode has
        // public Node node;
        // public double cost;
        // public SearchNode predecessor;
        LinkedList<NodeType> toReturn = new LinkedList<>();
        
        SearchNode currReference = computeShortestPath(start, end); //dummy / iterative variable that will lead path to end
        
        
        //now trace the path
        //prevNode will be null if not connected (checked by previous method)
        while (!currReference.node.data.equals(start)){
            toReturn.push(currReference.node.data);
            currReference = currReference.predecessor;
        }
        toReturn.push(start);
        
        return toReturn; //returns list of shortest paths
	}

    /**
     * Returns the cost of the path (sum over edge weights) of the shortest
     * path freom the node containing the start data to the node containing the
     * end data. This method uses Dijkstra's shortest path algorithm to find
     * this solution.
     *
     * @param start the data item in the starting node for the path
     * @param end   the data item in the destination node for the path
     * @return the cost of the shortest path between these nodes
     */
    public double shortestPathCost(NodeType start, NodeType end) {
        // implement in step 5.4
        //Get the searchNode of the end
        //a SearchNode has
        // public Node node;
        // public double cost;
        // public SearchNode predecessor;
        // double toReturn = 0;
        
        // SearchNode currReference = computeShortestPath(start, end); //dummy / iterative variable that will lead path to end
        
        // //now trace the path
        // //prevNode will be null if not connected (checked by previous method)
        // while (currReference.node.data != start){
        //     toReturn += currReference.cost;
        //     currReference = currReference.predecessor;
        // }
        // //right now currentReference.node.data == start, we are at start but havn't updated
        // //but at the start the weight is always 0 so no need to increment toreturn
        
        // return toReturn; 
        
        //just realized edge costs are cumulative, no need for complex calculations
        SearchNode currReference = computeShortestPath(start, end);

        //just a one step process
        return currReference.cost;

    }

    @Override
    public boolean containsNode(NodeType data) {
        if (data == null) {
            throw new IllegalArgumentException("data cannot be null");
        }
        return nodes.containsKey(data);
    }



    // TODO: implement 3+ tests in step 4.1

    /**
     * Create a test that makes use of an example that you traced through in lecture, 
     * and confirm that the results of your implementation match what you previously computed by hand.
     */
    @Test
    public void test1(){
        //this graph has string contents and integer graph weights
        DijkstraGraph<String, Integer> testGraph = new DijkstraGraph<>();

        //insert nodes
        testGraph.insertNode("A");
        testGraph.insertNode("B");
        testGraph.insertNode("C");
        testGraph.insertNode("D");
        testGraph.insertNode("E");
        testGraph.insertNode("F");
        testGraph.insertNode("G");
        testGraph.insertNode("H");

        //insert edges
        testGraph.insertEdge("A", "C", 2);
        testGraph.insertEdge("A", "B", 4);
        testGraph.insertEdge("A", "E", 15);
        testGraph.insertEdge("C", "D", 5);
        testGraph.insertEdge("B", "D", 1);
        testGraph.insertEdge("B", "E", 10);
        testGraph.insertEdge("D", "E", 3);
        testGraph.insertEdge("D", "F", 0);
        testGraph.insertEdge("F", "D", 2);
        testGraph.insertEdge("F", "H", 4);
        testGraph.insertEdge("G", "H", 4);
        
        //sets up comparisons
        List<String> actual = testGraph.shortestPathData("A", "E");
        List<String> expected = new ArrayList<>();
        expected.add("A");
        expected.add("B");
        expected.add("D");
        expected.add("E");

        Assertions.assertTrue(testGraph.containsNode("A"));

        //size must be same
        if (actual.size() != expected.size()){
            Assertions.fail("size error");
        }

        //checks if expected meets actual, for some reason containsAll did not show up in suggestions
        for (int i = 0; i < expected.size(); i++){
            if (!actual.get(i).equals(expected.get(i))){
                Assertions.fail("mismatch error");
            }
        }      
    }
    /**
     * Create another test using the same graph as you did for the test above, 
     * but check the cost and sequence of data along the shortest path between a different start and end node.
     */
    @Test
    public void test2(){
        //this graph has string contents and integer graph weights
        DijkstraGraph<String, Integer> testGraph = new DijkstraGraph<>();

        //insert nodes
        testGraph.insertNode("A");
        testGraph.insertNode("B");
        testGraph.insertNode("C");
        testGraph.insertNode("D");
        testGraph.insertNode("E");
        testGraph.insertNode("F");
        testGraph.insertNode("G");
        testGraph.insertNode("H");

        //insert edges
        testGraph.insertEdge("A", "C", 2);
        testGraph.insertEdge("A", "B", 4);
        testGraph.insertEdge("A", "E", 15);
        testGraph.insertEdge("C", "D", 5);
        testGraph.insertEdge("B", "D", 1);
        testGraph.insertEdge("B", "E", 10);
        testGraph.insertEdge("D", "E", 3);
        testGraph.insertEdge("D", "F", 0);
        testGraph.insertEdge("F", "D", 2);
        testGraph.insertEdge("F", "H", 4);
        testGraph.insertEdge("G", "H", 4);
        
        //sets up comparisons
        List<String> actualSequence = testGraph.shortestPathData("A", "F");
        List<String> expectedSequence = new ArrayList<>();
        expectedSequence.add("A");
        expectedSequence.add("B");
        expectedSequence.add("D");
        expectedSequence.add("F");


        //checks if expectedSequence sequence meets actualSequence, for some reason containsAll did not show up in suggestions
        for (int i = 0; i < expectedSequence.size(); i++){
            if (!actualSequence.get(i).equals(expectedSequence.get(i))){
                Assertions.fail("sequence error");
            }
        }  

        //now check cost
        double actualCost = testGraph.shortestPathCost("A", "F");
        int expectedCost = 5;

        //checks cost
        if (actualCost != expectedCost){
            Assertions.fail("sequence error");
        }
    }
    /**
     * Create a test that checks the behavior of your implementation when the nodes that you are searching
     *  for a path between existing nodes in the graph, but there is no sequence of directed edges that connects them 
     * from the start to the end.
     */
    @Test
    public void test3(){
        //if no sequence of directed edges connects start to end, the program throws NoSuchElementException
        //this graph has string contents and integer graph weights
        DijkstraGraph<String, Integer> testGraph = new DijkstraGraph<>();

        //insert nodes
        testGraph.insertNode("A");
        testGraph.insertNode("B");
        testGraph.insertNode("C");
        testGraph.insertNode("D");
  
        //insert edges
        testGraph.insertEdge("A", "B", 2);
        testGraph.insertEdge("B", "C", 4);
        testGraph.insertEdge("A", "C", 15);

        //D is isolated
        
        //sets up comparisons
        try{
            List<String> actualSequence = testGraph.shortestPathData("A", "D");
        }catch (NoSuchElementException e){
            //good
            return;
        }catch (Exception e){
            Assertions.fail("wrong exception thrown");
        }
        Assertions.fail("no exceptions thrown");
    }
}
