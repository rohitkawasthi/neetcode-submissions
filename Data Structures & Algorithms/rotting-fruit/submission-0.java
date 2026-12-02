class Solution {

    private record Point(int x, int y){

        public int hashCode() {
            return 31*this.x*this.x + 13*this.y*this.y + 41;
        }

        public boolean equals(Object other) {
            if((other == null) || !(other instanceof Point)) {
                return false;
            }
            Point p = (Point)other;
            return this.x == p.x &&  this.y == p.y;
        }
    }

    public int orangesRotting(int[][] grid) {

        Set<Point> freshFruits = new HashSet<>();
        Set<Point> rottenFruits = new HashSet<>();
      
        for(int i=0; i<grid.length; i++) {
            for(int j=0; j<grid[i].length; j++) {
                if(grid[i][j]==1) {
                    freshFruits.add(new Point(i,j));
                }
                if(grid[i][j]==2) {
                    rottenFruits.add(new Point(i,j));
                }
            }
        }

        int k=0;
        Set<Point> currRottenFruits = new HashSet<>(rottenFruits);
        while(!freshFruits.isEmpty()) {
            Set<Point> newRottenFruits = new HashSet<>();
            for(Point rottenFruit : currRottenFruits) {
                rotNeighbours(rottenFruit, rottenFruits, newRottenFruits, freshFruits, grid);
            }
            if(newRottenFruits.isEmpty()) {
                break;
            }
            k++;
            currRottenFruits = newRottenFruits;
        }
        return freshFruits.isEmpty() ? k : -1;
    }

    private void rotNeighbours(Point rottenFruit, Set<Point> rottenFruits, Set<Point> newRottenFruits, Set<Point> freshFruits, int[][] grid) {
        int x = rottenFruit.x;
        int y = rottenFruit.y;
        Set<Point> neighbours = new HashSet<>();
        //up
        if(x-1 >= 0 && grid[x-1][y]==1) {
            neighbours.add(new Point(x-1, y));
        }
        //down
        if(x+1 < grid.length && grid[x+1][y]==1) {
            neighbours.add(new Point(x+1, y));
        }
        //left
        if(y-1 >= 0 && grid[x][y-1]==1) {
            neighbours.add(new Point(x, y-1));
        }
        //right
        if(y+1 < grid[x].length && grid[x][y+1]==1) {
            neighbours.add(new Point(x, y+1));
        }
        for(Point neighbour : neighbours) {
            freshFruits.remove(neighbour);
            if(!rottenFruits.contains(neighbour)) {
                newRottenFruits.add(neighbour);
                rottenFruits.add(neighbour);
            }
        }
    }
}
