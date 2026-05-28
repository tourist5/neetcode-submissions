class Solution {
     private int findUltimateParent(int ele,int[] parent) {
        if(parent[ele]==ele) {
            return ele;
        }
        return parent[ele]=findUltimateParent(parent[ele],parent);
    }
    
    private void unionBySize(int firstNode,int secondNode,int[] parent,int[] size) {
        int firstNodeUltimateParent = findUltimateParent(firstNode,parent);
        int secondNodeUltimateParent = findUltimateParent(secondNode,parent);
        if(firstNodeUltimateParent!=secondNodeUltimateParent) {
            int sizeFirstNodeUltimateParent = size[firstNodeUltimateParent];
            int sizeSecondNodeUltimateParent = size[secondNodeUltimateParent];
            if(sizeFirstNodeUltimateParent>=sizeSecondNodeUltimateParent) {
                parent[secondNodeUltimateParent] = firstNodeUltimateParent;
                size[firstNodeUltimateParent]=sizeFirstNodeUltimateParent+sizeSecondNodeUltimateParent;
            } else {
                parent[firstNodeUltimateParent] = secondNodeUltimateParent;
                size[sizeSecondNodeUltimateParent] = sizeSecondNodeUltimateParent+sizeFirstNodeUltimateParent;
            }
        }
    }

    public int countComponents(int n, int[][] edges) {
         int[] ultimateParent = new int[n];
        int[] size = new int[n];
        Arrays.fill(size,1);
        for(int i=0;i<n;i++){
            ultimateParent[i]=i;
        }
        for(int i=0;i<edges.length;i++) {
            int firstNode = edges[i][0];
            int secondNode = edges[i][1];
            unionBySize(firstNode,secondNode,ultimateParent,size);
        }

        int count  = 0;
        for(int i=0;i<n;i++) {
            if(ultimateParent[i]==i){
                count++;
            }
        }

        return count;
    }
}
