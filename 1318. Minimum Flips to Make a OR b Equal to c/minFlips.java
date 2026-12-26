class Solution {
    public int minFlips(int a, int b, int c) {
        int r = a | b;
        String cs = String.format("%32s",Integer.toBinaryString(c)).replace(' ','0');
        String rs = String.format("%32s",Integer.toBinaryString(r)).replace(' ','0');
        String as = String.format("%32s",Integer.toBinaryString(a)).replace(' ','0');
        String bs = String.format("%32s",Integer.toBinaryString(b)).replace(' ','0');
        int ans = 0;
        for(int i = 0; i < 32; i++){
            if(cs.charAt(i) != rs.charAt(i)){
                if(cs.charAt(i) == '1'){
                    ans += 1;
                }else{
                    if(as.charAt(i) == bs.charAt(i)){
                        ans = ans + 2;
                    }else{
                        ans++;
                    }
                }
            }
        }
        return ans;
    }
}

//or



class Solution {
    public int minFlips(int a, int b, int c) {

        int ans = 0;

        for(int i = 0; i < 32; i++) {

            int abit = (a >> i) & 1;
            int bbit = (b >> i) & 1;
            int cbit = (c >> i) & 1;

            if((abit | bbit) != cbit) {

                if(cbit == 1) {
                    ans++;
                }
                else {
                    ans += abit + bbit;
                }
            }
        }

        return ans;
    }
}
