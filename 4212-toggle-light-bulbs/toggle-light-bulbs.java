class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[]arr=new int[101];
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)]==0){
                arr[bulbs.get(i)]=1;
            }
            else{
                arr[bulbs.get(i)]=0;
            }
        }
        List<Integer> list=new ArrayList<>();
      for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs.get(i)]==1 && !list.contains(bulbs.get(i))){
                list.add(bulbs.get(i));
            }
        }
        Collections.sort(list);
        return list;
    }
}