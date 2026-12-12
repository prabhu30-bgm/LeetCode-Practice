class Solution {
    public int findCircleNum(int[][] isConnected) {
        boolean[] visited = new boolean[isConnected.length];
        int count = 0;

        for(int i = 0; i < isConnected.length; i++)
        {
            if(!visited[i])
            {
                count++;
                dfs(isConnected,visited,i);
            }
        }
        return count;
    }

    public void dfs(int[][] isConnected, boolean[] visited, int j)
    {
        visited[j] = true;

        for(int i = 0; i < isConnected.length; i++)
        {
            if(isConnected[j][i] == 1 && !visited[i])
            {
                dfs(isConnected,visited,i);
            }
        }
    }
}