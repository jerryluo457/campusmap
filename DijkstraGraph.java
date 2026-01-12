//javac: javac -cp .:../junit5.jar DijkstraGraph.java
//java:  java -jar ../junit5.jar -cp . -c DijkstraGraph

import java.util.PriorityQueue;
import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;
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

}
