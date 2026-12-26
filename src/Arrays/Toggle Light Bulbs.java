class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();
        boolean[] on = new boolean[101];
        for(int x : bulbs){
            on[x] = !on[x];
        }
        for(int i = 0; i< 101; i++){
            if(on[i]){
                result.add(i);
            }
        }
        return result;
    }
}