class Solution {
    void dfs(Map<Integer,List<Integer>> keyIsParentAndValuesAreChilds,boolean[] visited,int currentIndex) {
        visited[currentIndex] = true;
        if(keyIsParentAndValuesAreChilds.containsKey(currentIndex)) {
            List<Integer> childs = keyIsParentAndValuesAreChilds.get(currentIndex);
            for (Integer child : childs) {
                if (!visited[child]) {
                    dfs(keyIsParentAndValuesAreChilds, visited, child);
                }
            }
        }
    }

    public int countComponents(int n, int[][] edges) {
             Map<Integer,List<Integer>> keyIsParentAndValuesAreChilds =new HashMap<>();
        for (int[] edge : edges) {
            int firstNode = edge[0];
            int secondNode = edge[1];
            keyIsParentAndValuesAreChilds.computeIfAbsent(firstNode, list -> new ArrayList<>()).add(secondNode);
            keyIsParentAndValuesAreChilds.computeIfAbsent(secondNode, list -> new ArrayList<>()).add(firstNode);
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                count++;
                dfs(keyIsParentAndValuesAreChilds,visited,i);
            }
        }

        return count;
    }
}
