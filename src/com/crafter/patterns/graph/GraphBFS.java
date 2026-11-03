package com.crafter.patterns.graph;

// ArrayList is used to create a list that can grow dynamically.
import java.util.ArrayList;

// LinkedList is used here to implement the Queue.
import java.util.LinkedList;

// List is an interface used to store the BFS traversal result.
import java.util.List;

// Queue is an interface that follows FIFO (First In, First Out) order.
import java.util.Queue;

public class GraphBFS {

    public static void main(String[] args) {

        // adjacency list representation of the graph
        // each index is a vertex, and its array holds that vertex's neighbours
        //
        // vertex 0 -> neighbours: 1, 2
        // vertex 1 -> neighbours: 0, 2
        // vertex 2 -> neighbours: 0, 1, 3, 4
        // vertex 3 -> neighbour:  2
        // vertex 4 -> neighbour:  2
        int[][] adj = {
            {1, 2},
            {0, 2},
            {0, 1, 3, 4},
            {2},
            {2}
        };

        // the vertex we start BFS from
        int source = 0;

        // run BFS and store the order in which vertices get visited
        List<Integer> bfsList = bfs(adj, source);

        // print each visited vertex in order
        bfsList.forEach(data -> System.out.println(data));
    }

    // takes the graph (adjacency list) and the starting vertex
    // returns the order in which vertices were visited
    static List<Integer> bfs(int[][] adj, int start) {

        // 0 = not visited yet, 1 = already visited
        int[] visited = new int[adj.length];

        int source = start;

        // queue holds vertices waiting to be processed, FIFO order
        // (first one added is the first one processed)
        Queue<Integer> queue = new LinkedList<>();

        // add starting vertex and mark it visited right away
        queue.add(source);
        visited[source] = 1;

        // this will store the final visit order to return
        List<Integer> returnList = new ArrayList<>();

        // keep going as long as there are vertices waiting in the queue
        while (!queue.isEmpty()) {

            // take the vertex at the front of the queue to process next
            Integer head = queue.poll();

            // get all neighbours of this vertex
            int[] adjList = adj[head];

            // check each neighbour one by one
            for (int neighbour : adjList) {

                // only process it if we haven't visited it before
                if (visited[neighbour] != 1) {

                    // mark visited immediately, so it's never added twice
                    visited[neighbour] = 1;

                    // add it to the queue - it will be processed later, in order
                    queue.add(neighbour);

                    // record it as part of the BFS result
                    returnList.add(neighbour);
                }
            }
        }

        return returnList;
    }
}