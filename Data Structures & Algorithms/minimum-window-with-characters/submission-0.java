class Solution {
    public String minWindow(String s, String t) {

        if(s.isEmpty() || t.isEmpty()){
            return "";
        }

        Map<Character, Integer> countsT = new HashMap<>();
        Map<Character, Integer> countsWindow = new HashMap<>();

        for(char c: t.toCharArray()){
            countsT.put(c, countsT.getOrDefault(c, 0)+1);
        } 

        int l = 0, r = 0;
        int[] res = {-1, -1};
        int resLen = Integer.MAX_VALUE;
        int have = 0;
        int need = countsT.size();

        while(r<s.length()){
            char rightChar = s.charAt(r);
            countsWindow.put(rightChar, countsWindow.getOrDefault(rightChar, 0)+1);

            if(countsT.containsKey(rightChar) && countsT.get(rightChar).equals(countsWindow.get(rightChar))){
                have++;
            }

            while(have == need){

                if((r-l+1)<resLen){
                    resLen = r-l+1;
                    res[0] = l;
                    res[1] = r;
                }

                char leftChar = s.charAt(l);
                countsWindow.put(leftChar, countsWindow.getOrDefault(leftChar, 0)-1);

                if(countsT.containsKey(leftChar) && (countsT.get(leftChar) > countsWindow.get(leftChar))){
                    have--;
                }

                l++;
            }

            r++;
        }

        return (resLen == Integer.MAX_VALUE) ? "" : s.substring(res[0], res[1]+1); 
    }
}