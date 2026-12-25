class Solution {
    public int lastStoneWeight(int[] stones) {
        ArrayList<Integer> res = new ArrayList<>();
        for(int num: stones){
            res.add(num);
        }

        while(res.size()>1){
             Collections.sort(res);
            int first = res.remove(res.size()-1);
            int second = res.remove(res.size()-1);
            if(first-second!=0){
                res.add(first-second);
            }
        }
        return res.isEmpty()?0: res.get(0);
    }
}
