class Solution {
    public boolean isBipartite(int[][] graph) {
        Queue<BiPartitePair> q = new LinkedList<>();
        HashMap<Integer, Integer> visited = new HashMap<>();
        for(int i=0;i<graph.length;i++){
            if(visited.containsKey(i)){
                continue;
            }
            q.add(new BiPartitePair(i,0));
            while(!q.isEmpty()){
                // 1. remove
                BiPartitePair rp = q.poll();
                // 2. Ignore if already visited
                if(visited.containsKey(rp.vtx)){
                    if(visited.get(rp.vtx) != rp.dis){
                        return false;
                    }
                    continue;
                }
                // 3. Marked visited
                visited.put(rp.vtx,rp.dis);
                // 4. self work

                // 5. add unvisited nrbs
                for(int nrbs:graph [rp.vtx]){
                    if(!visited.containsKey(nrbs)){
                        q.add(new BiPartitePair(nrbs,rp.dis + 1));
                    }
                }
            }
        }
        return true;
    }
    class BiPartitePair{
        int vtx;
        int dis;
        public BiPartitePair(int vtx,int dis){
            this.vtx = vtx;
            this.dis = dis;
        }
    }
}