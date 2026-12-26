class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=  new ArrayList<>();
         boolean[] arr = new boolean[101];

        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            arr[num] = !arr[num];
        }
        for(int i=1;i<=100;i++){
            if(arr[i]){
                list.add(i);
            }
        }
        return list;
    }
}