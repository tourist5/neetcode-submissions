class Solution {
    int findUltimateParentSecond(int ele,int[] parent) {
        if(parent[ele]==ele) {
            return ele;
        }
        return parent[ele] = findUltimateParentSecond(parent[ele],parent);
    }

    boolean unionBySizeCyclic(int firstNode,int secondNode,int[] parent, int[] size) {
        int parentFirstNode =  findUltimateParentSecond(firstNode,parent);
        int parentSecondNode = findUltimateParentSecond(secondNode,parent);
        if(parentFirstNode==parentSecondNode) {
            return true;
        }
        if(size[parentFirstNode]>=size[parentSecondNode]) {
            parent[parentSecondNode]=parentFirstNode;
            size[parentFirstNode]+=size[parentSecondNode];
        } else {
            parent[parentFirstNode]=parentSecondNode;
            size[parentSecondNode]+=size[parentFirstNode];
        }
        return false;
    }
    public int[] findRedundantConnection(int[][] edges) {
         int len = edges.length;
        int[] ultimateParent = new int[len+1];
        for(int i=1;i<=len;i++) {
            ultimateParent[i]=i;
        }
        int[] size = new int[len+1];
        Arrays.fill(size,1);
        for (int[] edge : edges) {
            boolean b = unionBySizeCyclic(edge[0], edge[1], ultimateParent, size);
            if (b) {
                return edge;
            }
        }
        return null;
    }
}