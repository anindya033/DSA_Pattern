package com.crafter.patterns.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GraphDFS {

    public static void main(String [] args){
         // adjacency list representation of the graph
        // each index is a vertex, and its array holds that vertex's neighbours
        //
        // vertex 0 -> neighbours: 1, 2
        // vertex 1 -> neighbours: 0, 2
        // vertex 2 -> neighbours: 0, 1, 3, 4
        // vertex 3 -> neighbour:  2
        // vertex 4 -> neighbour:  2
        /* int[][] adj = {
            {1, 2},
            {0, 2},
            {0, 1, 3, 4},
            {2},
            {2}
        }; */
         int[][] adj = {
            {1,2},
            {3,4},
            {5,6},
            {7},
            {8,9},
            {10}
         };

        // the vertex we start BFS from
        int source = 0;

        // run BFS and store the order in which vertices get visited
        List<Integer> dfsList = dfsRecursion(adj, source);

        // print each visited vertex in order
        dfsList.forEach(data -> System.out.println(data));
    }

    private static List<Integer> dfsRecursion(int[][] adj, int source) {
        
        List<Integer> returnList = new ArrayList<>();
        int maxNode = getMaxNode(adj);
        int[] visitedArray = new int[maxNode + 1];
        returnList = traverseGraph(adj, source, visitedArray, returnList, maxNode);


        return returnList;
    }

    private static List<Integer> traverseGraph(int[][] adj, int source, int[] visitedArray, List<Integer> returnList, int maxNode) {
        
        try{

            visitedArray[source]=1;
            returnList.add(source);
            // 1. Guard: if source has no row in adj (leaf nodes 6..10), stop here
            if (source >= adj.length) {
                return returnList;
            }

            // 2. Loop ONLY through source's actual neighbors (adj[source].length)
            for (int i = 0; i < adj[source].length; i++) {
                int neighbour = adj[source][i];
                if(visitedArray[neighbour] != 1){
                // returnList.add(neighbour);
                    traverseGraph(adj, neighbour, visitedArray, returnList,maxNode);
                }else{
                    //do something
                }
            }

        }catch(Exception ex){
            System.err.println(ex.getStackTrace());
        }
        return returnList;
    }

    private static int getMaxNode(int[][] adj) {
        int max = adj.length - 1; // In case the highest node is a row with no neighbors
        for (int[] neighbors : adj) {
            for (int node : neighbors) {
                if (node > max) {
                    max = node;
                }
            }
        }
        return max;
    }


}
