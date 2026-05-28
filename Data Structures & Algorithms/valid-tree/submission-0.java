class Solution {
      boolean hasCycle(boolean[] visited,int currentNode, Map<Integer,Set<Integer>> keyIsParentAndValueIsChild , int parent) {
        visited[currentNode] = true;
        if(keyIsParentAndValueIsChild.containsKey(currentNode)) {
            Set<Integer> integerChildConnected = keyIsParentAndValueIsChild.get(currentNode);
            for(Integer currentChildNode : integerChildConnected) {
                if(!visited[currentChildNode]) {
                   boolean isCycle =  hasCycle(visited,currentChildNode,keyIsParentAndValueIsChild,currentNode);
                   if(isCycle) {
                       return true;
                   }
                } else if (currentChildNode!=parent) {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean validTree(int n, int[][] edges) {
             int sizeEdge = edges.length;
        if(sizeEdge!=n-1) {
            return false;
        }
        Map<Integer,Set<Integer>> keyIsParentAndValueIsChild = new HashMap<>();
        for (int[] edge : edges) {
            int firstEle = edge[0];
            int secondEle = edge[1];
            keyIsParentAndValueIsChild.computeIfAbsent(firstEle, set -> new HashSet<>()).add(secondEle);
            keyIsParentAndValueIsChild.computeIfAbsent(secondEle, set -> new HashSet<>()).add(firstEle);
        }
        boolean[] visited = new boolean[n];
        if(hasCycle(visited,0,keyIsParentAndValueIsChild,-1)){
            return false;
        }
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                return false;
            }
        }
        return true;
    }
}
