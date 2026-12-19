class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sum = 0;
        int k = 0;
        int n = s.length();
        for(int i = 0; i< words.length; i++){
            int len = words[i].length();
            sum += len;
            int m = 0;
            while(k < n && m < len){
                if(s.charAt(k) != words[i].charAt(m)){
                    return false;
                }
                k++;
                m++;
            }

            if(m != len){
                return false;
            }

            if(k == n){
                return true;
            }
        }

        if( k != n){
            return false;
        }

        
        return true;
    }
}
