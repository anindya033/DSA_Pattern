package com.crafter.patterns.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class GraphDFS {

    public static void main(String[] args) {
        // adjacency list: index = vertex, row = its neighbours
        int[][] adj = {
                { 1, 2 }, // 0
                { 3, 4 }, // 1
                { 5, 6 }, // 2
                { 7 }, // 3
                { 8, 9 }, // 4
                { 10 } // 5
        };

        int source = 0;

        // System.out.println("Recursive: " + dfsRecursive(adj, source));
        System.out.println("Iterative: " + dfsIterative(adj, source));
    }

    // ---------- Recursive DFS ----------

    // entry point: sets up the state, then starts the recursion
    public static List<Integer> dfsRecursive(int[][] adj, int source) {
        boolean[] visited = new boolean[getMaxNode(adj) + 1];
        List<Integer> order = new ArrayList<>();
        dfsRecursiveHelper(adj, source, visited, order);
        return order;
    }

    // does the actual recursion
    private static void dfsRecursiveHelper(int[][] adj, int node, boolean[] visited, List<Integer> order) {
        visited[node] = true; // mark BEFORE recursing, so cycles can't loop forever
        order.add(node);

        if (node >= adj.length) {
            return; // leaf with no adjacency row (e.g. 6 to 10)
        }

        for (int neighbor : adj[node]) {
            if (!visited[neighbor]) {
                dfsRecursiveHelper(adj, neighbor, visited, order);
            }
        }
    }

    // ---------- Iterative DFS ----------

    public static List<Integer> dfsIterative(int[][] adj, int source) {

        // Stores nodes in the exact order they are visited (final DFS result)
        List<Integer> returnList = new ArrayList<>();
        // LIFO stack replaces recursion to track nodes waiting to be explored
        Stack<Integer> stack = new Stack<>();
        // Tracks visited nodes using max node ID + 1 so indices stay in bounds
        boolean[] visited = new boolean[getMaxNode(adj) + 1];

        // Mark the starting node as visited before pushing it to the stack
        visited[source] = true;
        // Push the starting node onto the stack to begin traversal
        stack.add(source);

        // Keep exploring until no unvisited-branch nodes remain on the stack
        while (!stack.isEmpty()) {
            // Pop the most recently added node (go deep along the current path)
            int head = stack.pop();
            // Record this popped node in the traversal output list
            returnList.add(head);
            // Confirm this node as visited when popping it
            visited[head] = true;

            // Guard against out-of-bounds if node ID exceeds outer adjacency array length
            if (head < adj.length) {

                // Get the array of neighbors connected to 'head'
                int[] neighbor = adj[head];
                // Loop right-to-left so earlier neighbors sit on top of the stack and pop first
                for (int i = neighbor.length - 1; i >= 0; i--) {
                    // Get the current neighbor node ID
                    int n = neighbor[i];
                    // Push neighbor only if not yet visited
                    if (!visited[n]) {
                        stack.add(n);
                    } else {
                        // Already visited, so do nothing and move to next neighbor
                        // continue;
                    }
                }
            }
        }

        // Return the complete DFS traversal order from 'source'
        return returnList;
    }
    // ---------- Shared utility ----------

    // highest vertex id, whether it appears as a row or only as a neighbour
    private static int getMaxNode(int[][] adj) {
        int max = adj.length - 1;
        for (int[] neighbors : adj) {
            for (int n : neighbors) {
                max = Math.max(max, n);
            }
        }
        return max;
    }
}