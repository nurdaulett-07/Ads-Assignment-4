import java.util.*;

class Edge {
    String target;
    int weight;

    public Edge(String target, int weight) {
        this.target = target;
        this.weight = weight;
    }
}

class Node implements Comparable<Node> {
    String name;
    int distance;

    public Node(String name, int distance) {
        this.name = name;
        this.distance = distance;
    }

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.distance, other.distance);
    }
}

public class DijkstraNetwork {
    private Map<String, List<Edge>> adjList = new HashMap<>();

    public void addEdge(String source, String target, int weight) {
        adjList.putIfAbsent(source, new ArrayList<>());
        adjList.putIfAbsent(target, new ArrayList<>());
        adjList.get(source).add(new Edge(target, weight));
        adjList.get(target).add(new Edge(source, weight));
    }

    public void findShortestPath(String start, String finish) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        for (String vertex : adjList.keySet()) {
            if (vertex.equals(start)) {
                distances.put(vertex, 0);
                pq.add(new Node(vertex, 0));
            } else {
                distances.put(vertex, Integer.MAX_VALUE);
            }
        }

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            if (current.name.equals(finish)) break;

            if (current.distance > distances.get(current.name)) continue;

            for (Edge edge : adjList.get(current.name)) {
                int newDist = distances.get(current.name) + edge.weight;

                if (newDist < distances.get(edge.target)) {
                    distances.put(edge.target, newDist);
                    previous.put(edge.target, current.name);
                    pq.add(new Node(edge.target, newDist));
                }
            }
        }

        List<String> path = new ArrayList<>();
        String step = finish;

        path.add(step);
        while (previous.containsKey(step)) {
            step = previous.get(step);
            path.add(step);
        }
        Collections.reverse(path);

        System.out.println("Shortest path from " + start + " to " + finish + ": " + String.join(" -> ", path));
        System.out.println("Total distance: " + distances.get(finish));
    }

    public static void main(String[] args) {
        DijkstraNetwork network = new DijkstraNetwork();

        network.addEdge("Edinburgh", "Glasgow", 70);
        network.addEdge("Edinburgh", "Stirling", 50);
        network.addEdge("Edinburgh", "Perth", 100);
        network.addEdge("Glasgow", "Stirling", 50);
        network.addEdge("Stirling", "Perth", 40);
        network.addEdge("Perth", "Dundee", 60);

        network.findShortestPath("Edinburgh", "Dundee");
    }
}