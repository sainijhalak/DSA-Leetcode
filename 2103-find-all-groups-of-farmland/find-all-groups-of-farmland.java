class Solution {
    static Integer a;
    static Integer b;
    void check(int i,int j,int[][] land){
        if(i<0 || j<0 || i>land.length-1 || j>land[0].length-1 || land[i][j]==0){
            return;
        }
        if(land[i][j]==1){
            a = Math.max(a, i);
       b = Math.max(b, j);
       land[i][j]=0;
        }
       
         check(i+1,j,land);
          check(i,j+1,land);
           check(i-1,j,land);
            check(i,j-1,land);
    }
    public int[][] findFarmland(int[][] land) {
    
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1) {
                    a=i;
                     b=j;
                    check(i,j,land);
                    List<Integer>l=new ArrayList<>();
                    l.add(i);
                    l.add(j);
                    l.add(a);
                    l.add(b);
                    list.add(l);
                    }
            }
        }
       int[][]ans=new int[list.size()][4];
       for(int i=0;i<list.size();i++){
        for(int j=0;j<list.get(i).size();j++){
            ans[i][j]=list.get(i).get(j);
        }
       }
       return ans;
    }
}