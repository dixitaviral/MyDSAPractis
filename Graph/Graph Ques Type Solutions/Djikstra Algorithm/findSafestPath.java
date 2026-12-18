/*
You are given a 0-indexed 2D matrix grid of size n x n, where (r, c) represents:

A cell containing a thief if grid[r][c] = 1
An empty cell if grid[r][c] = 0
You are initially positioned at cell (0, 0). In one move, you can move to any adjacent cell in the grid, including cells containing thieves.

The safeness factor of a path on the grid is defined as the minimum manhattan distance from any cell in the path to any thief in the grid.

Return the maximum safeness factor of all paths leading to cell (n - 1, n - 1).

An adjacent cell of cell (r, c), is one of the cells (r, c + 1), (r, c - 1), (r + 1, c) and (r - 1, c) if it exists.

The Manhattan distance between two cells (a, b) and (x, y) is equal to |a - x| + |b - y|, where |val| denotes the absolute value of val.



Example 1:


Input: grid = [[1,0,0],[0,0,0],[0,0,1]]
Output: 0
Explanation: All paths from (0, 0) to (n - 1, n - 1) go through the thieves in cells (0, 0) and (n - 1, n - 1).
Example 2:


Input: grid = [[0,0,1],[0,0,0],[0,0,0]]
Output: 2
Explanation: The path depicted in the picture above has a safeness factor of 2 since:
- The closest cell of the path to the thief at cell (0, 2) is cell (0, 0). The distance between them is | 0 - 0 | + | 0 - 2 | = 2.
It can be shown that there are no other paths with a higher safeness factor.
Example 3:


Input: grid = [[0,0,0,1],[0,0,0,0],[0,0,0,0],[1,0,0,0]]
Output: 2
Explanation: The path depicted in the picture above has a safeness factor of 2 since:
- The closest cell of the path to the thief at cell (0, 3) is cell (1, 2). The distance between them is | 0 - 1 | + | 3 - 2 | = 2.
- The closest cell of the path to the thief at cell (3, 0) is cell (3, 2). The distance between them is | 3 - 3 | + | 0 - 2 | = 2.
It can be shown that there are no other paths with a higher safeness factor.

Intution:

1. Bhai ye ques hai easy bas click hone ki der hai.
2. Ques smjhte hai pehle:
    a. ques keh ra hai ek grid di hai usme 0 and 1 stored hai. 0 mtlb kuch ni and 1 mtlb ek chor.
    b. Ques keh ra hai vo max dist return karo, ki jab hum from 0,0 to (n-1, n-1) jaege. To aisa
        konsa optimal path hoga and us optimal path ka aisa kon sa cell hoga jo kisi chor vale
        cell se max possible dur hai. To max possible duri return krni hai.
3. Abhi isko krne ka simple way hai aao smjhe:
    a. Sabse pehle to given grid pre-process kar lo, and har cell ki ek chor se distance store kar do
        ek naye grid me.
    b. Abhi ek ques ho skta hai ki bhai ek cell man lo do ya do se zada chor vale cells se ghira hai
        to kiski distance consider krni hai. To bhai badhiya ques hai and jo bhi dist min ho vo consider
        krni hai.
    c. Abhi nayi grid dist bana li, to usme ab djikstra laga do. 0,0 par jo number hai usko PQ me dal do.
        abhi tumko vo cells chahiye jinki distance sabse zada ho kisi chor cell se.
    d. To PQ ko descending order me sort karo. Uske bad ek ek krke poll krte jao and ek bestDist grid
        lelo usko sabse pehle 0 se hi initilize kar do and 0,0 ka cell jo hai usko dist[0][0] se initialize
        kar do.
    e. Bas ab neighbour cells par traverse karo and jo max distance ho usko update krte chalo. And jab
        last vale cell par pohoch jao tab return cost kr do.
*/




class Solution {
    public int maximumSafenessFactor(List<List<Integer>> grid) {
        int rowLen = grid.size();
        int colLen = grid.get(0).size();

        int first = grid.get(0).get(0);
        int last = grid.get(rowLen-1).get(colLen-1);

        if(first == 1 || last == 1) return 0;

        Queue<int[]> queue = new ArrayDeque<>();

        int[][] dist = new int[rowLen][colLen];

        for(int arr[] : dist){
            Arrays.fill(arr, Integer.MAX_VALUE);
        }

        for(int i = 0; i < rowLen; i++){
            for(int j = 0; j < colLen; j++){
                if(grid.get(i).get(j) == 1){
                    queue.add(new int[]{i,j});
                    dist[i][j] = 0;
                }
            }
        }

        int dir[][] = {{0,1}, {1,0}, {0,-1}, {-1,0}};

        // Multi-source BFS
        while(!queue.isEmpty()){
            int pair[] = queue.poll();

            int i = pair[0];
            int j = pair[1];

            for(int arr[] : dir){
                int idx = i+arr[0];
                int jdx = j+arr[1];

                if(idx < 0 || jdx < 0 || idx >= rowLen || jdx >= colLen) continue;

                if(dist[idx][jdx] > 1+dist[i][j]){
                    dist[idx][jdx] = 1+dist[i][j];

                    queue.add(new int[]{idx,jdx});
                }
            }
        }

        // Maximum Safeness Dijkstra
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a,b) -> Integer.compare(b[2], a[2])
        );

        int best[][] = new int[rowLen][colLen];

        for(int arr[] : best){
            Arrays.fill(arr, -1);
        }

        pq.add(new int[]{0,0,dist[0][0]});
        best[0][0] = dist[0][0];

        while(!pq.isEmpty()){
            int pair[] = pq.poll();

            int i = pair[0];
            int j = pair[1];
            int cost = pair[2];

            if(cost < best[i][j]) continue;

            if(i == rowLen-1 && j == colLen-1){
                return cost;
            }

            for(int arr[] : dir){
                int idx = i+arr[0];
                int jdx = j+arr[1];

                if(idx < 0 || jdx < 0 || idx >= rowLen || jdx >= colLen) continue;

                int newCost = Math.min(cost, dist[idx][jdx]);

                if(newCost > best[idx][jdx]){
                    best[idx][jdx] = newCost;
                    pq.add(new int[]{idx,jdx,newCost});
                }
            }
        }

        return -1;
    }
}
