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

        List<Integer> returnList = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[getMaxNode(adj) + 1];

        visited[source] = true;
        stack.add(source);

        while (!stack.isEmpty()) {
            int head = stack.pop();
            returnList.add(head);
            visited[head] = true;
            
            if (head < adj.length) {

                int[] neighbor = adj[head];
                for (int i = neighbor.length - 1; i >= 0; i--) {
                    int n = neighbor[i];
                    if (!visited[n]) {
                        stack.add(n);
                    } else {
                        continue;
                    }
                }
            }
        }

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