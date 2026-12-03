
import java.util.*;

class Solution {

    // Topological Sort using BFS
    public List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();

        List<Integer> result = new ArrayList<>();

        // Add nodes having indegree 0
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        // BFS
        while (!q.isEmpty()) {

            int node = q.poll();

            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        // Check for cycle
        if (result.size() != indegree.length) {
            return new ArrayList<>();
        }

        return result;
    }


    public int[] sortItems(
        int n, int m, int[] group,
        List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to -1 items

        int groupCount = m;

        for (int i = 0; i < n; i++) {

            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }


        // Step 2: Create two graphs

        // Item dependency graph
        List<List<Integer>> itemGraph = new ArrayList<>();

        // Group dependency graph
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
        }


        // Step 3: Create indegree arrays

        int[] itemIndegree = new int[n];

        int[] groupIndegree = new int[groupCount];


        // Step 4: Build graph edges

        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                itemGraph.get(prev).add(i);

                itemIndegree[i]++;

                // Group dependency
                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev])
                              .add(group[i]);

                    groupIndegree[group[i]]++;
                }
            }
        }


        // Step 5: Topological sort of items

        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree);

        if (itemOrder.isEmpty()) {
            return new int[0];
        }


        // Step 6: Topological sort of groups

        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree);

        if (groupOrder.isEmpty()) {
            return new int[0];
        }


        // Step 7: Store items according to their groups

        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {

            int g = group[item];

            groupItems.get(g).add(item);
        }


        // Step 8: Build final answer

        List<Integer> answer = new ArrayList<>();

        for (int g : groupOrder) {

            answer.addAll(groupItems.get(g));
        }


        // Convert List to int[]
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = answer.get(i);
        }

        return result;
    }
}
