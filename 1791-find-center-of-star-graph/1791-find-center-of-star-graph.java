class Solution {
    public int findCenter(int[][] edges) {
        int first = edges[0][0];
        int[] secondEdge = edges[1];
        return first == secondEdge[0] || first == secondEdge[1]
                ? first : edges[0][1];
    }
}