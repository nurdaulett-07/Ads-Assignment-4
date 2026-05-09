import java.util.*;

public class GraphTraversal {
    private Map<String, List<String>> adjList;

    public GraphTraversal() {
        adjList = new LinkedHashMap<>();
    }

    public void addVertex(String label) {
        adjList.putIfAbsent(label, new ArrayList<>());
    }

    public void addEdge(String src, String dest) {
        adjList.get(src).add(dest);
    }

    public void dfs(String start) {
        Set<String> visited = new LinkedHashSet<>();
        System.out.print("DFS Order: ");
        dfsRecursive(start, visited);
        System.out.println();
    }

    private void dfsRecursive(String current, Set<String> visited) {
        visited.add(current);
        System.out.print(current + " ");

        for (String neighbor : adjList.get(current)) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    public void bfs(String start) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);
        System.out.print("BFS Order: ");

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");

            for (String neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        GraphTraversal graph = new GraphTraversal();

        String[] nodes = {"A", "B", "C", "D", "E", "F", "G"};
        for (String node : nodes) graph.addVertex(node);

        graph.addEdge("A", "C"); graph.addEdge("A", "B"); graph.addEdge("A", "D");
        graph.addEdge("B", "A"); graph.addEdge("B", "C"); graph.addEdge("B", "E"); graph.addEdge("B", "G");
        graph.addEdge("C", "A"); graph.addEdge("C", "B"); graph.addEdge("C", "D");
        graph.addEdge("D", "C"); graph.addEdge("D", "A");
        graph.addEdge("E", "G"); graph.addEdge("E", "F"); graph.addEdge("E", "B");
        graph.addEdge("F", "G"); graph.addEdge("F", "E");
        graph.addEdge("G", "F"); graph.addEdge("G", "B");

        graph.dfs("A");
        graph.bfs("A");
    }
}