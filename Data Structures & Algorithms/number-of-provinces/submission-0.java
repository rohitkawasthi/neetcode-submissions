class Solution {

    private class DisjointSetUnion {

        private int[] par, rank;

        private DisjointSetUnion(int size) {
            this.par = new int[size];
            this.rank = new int[size];
            for(int i=0; i<size; i++) {
                this.par[i] = i;
            }
        }

        private int find(int x) {
            if(this.par[x] == x) {
                return x;
            }
            return this.par[x] = find(this.par[x]);
        }

        private int union(int a, int b) {
            int parA = find(a);
            int parB = find(b);

            if(parA == parB) {
                return parA;
            }

            if(this.rank[parA] == this.rank[parB]) {
                this.par[parB] = parA;
                this.rank[parA]++;
            } else
                if(this.rank[parA] > this.rank[parB]) {
                    this.par[parB] = parA;               
                } else {
                    this.par[parA] = parB;
                    return parB;
                }

            return parA;
        }

    }

    public int findCircleNum(int[][] isConnected) {
        //return findCircleNum1(isConnected);
        return findCircleNum2(isConnected);
    }

    public int findCircleNum2(int[][] isConnected) {
        boolean[] visited = new boolean[isConnected.length];
        int provinces = 0;

        for(int i=0; i<isConnected.length; i++) {
            if(!visited[i]) {
                bfs(i, isConnected, visited);
                provinces++;
            }
        }

        return provinces;
    }

    private void bfs(int i, int[][] isConnected, boolean[] visited) {
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(i);

        while(!queue.isEmpty()) {
            int city = queue.poll();
            visited[city] = true;
            for(int j=0; j<isConnected.length; j++) {
                if(!visited[j] && isConnected[city][j]==1) {
                    queue.add(j);
                }
            }
        }
    }

    public int findCircleNum1(int[][] isConnected) {

        DisjointSetUnion dsj = new DisjointSetUnion(isConnected.length);
        Set<Integer> provinces = new HashSet<>();
        
        for(int i=0; i<isConnected.length; i++) {
            for(int j=i; j<isConnected.length; j++) {
                if(isConnected[i][j]==1) {
                    dsj.union(i, j);
                }
            }
        }

        for(int i=0; i<isConnected.length; i++) {
            provinces.add(dsj.find(i));
        }

        return provinces.size();
    }
}