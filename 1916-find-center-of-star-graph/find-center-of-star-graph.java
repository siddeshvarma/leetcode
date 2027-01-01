class Solution {
    public int findCenter(int[][] edges) {
        HashSet<Integer>mp=new HashSet<>();
        for(int i=0;i<edges.length;i++){
            if(mp.contains(edges[i][0])){
                return edges[i][0];
            }
            if(mp.contains(edges[i][1])){
                return edges[i][1];
            }
            mp.add(edges[i][0]);
            mp.add(edges[i][1]);
        }return 0;
    }
}