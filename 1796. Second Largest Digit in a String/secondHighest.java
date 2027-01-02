class Solution {
    public int secondHighest(String s) {
        boolean arr[] = new boolean[10];

        for(int i = 0; i < s.length(); i++){
            if((int)s.charAt(i) >= 48 && (int) s.charAt(i) <= 58){
                arr[s.charAt(i) - '0'] = true;
            }
        }

        boolean f = false;

        for(int i = 9; i >= 0; i--){
            if(arr[i] == true && f == false){
                f = true;
            }else if(arr[i] == true && f == true){
                return i;
            }
        }
        return -1;

    }
}
