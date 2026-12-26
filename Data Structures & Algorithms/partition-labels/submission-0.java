class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> lastDuplicate = new HashMap<>();

        for(int i = 0; i<s.length(); i++){
            lastDuplicate.put(s.charAt(i), i);
        }

        List<Integer> res = new ArrayList<>();

        int end = 0;
        int size = 0;
        
        for(int i = 0; i<s.length(); i++){
            end = Math.max(end, lastDuplicate.get(s.charAt(i)));
            size ++;

            if(i == end){
                res.add(size);
                end = 0;
                size = 0;
            }
        }

        return res;
    }
}