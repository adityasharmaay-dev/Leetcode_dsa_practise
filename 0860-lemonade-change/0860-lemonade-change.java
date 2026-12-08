class Solution {
    public boolean lemonadeChange(int[] bills) {
        int fi = 0;
        int te = 0;
        int twe = 0;
        for(int i=0; i<bills.length; i++){
            if(bills[i] == 5){
                fi++;
            }
            else if(bills[i] == 10){
                if(fi>=1){
                    fi--;
                    te++;
                }
                else return false;
            }
            else{
                if(te>=1 && fi>=1){
                    te--;
                    fi--;
                }
                else if(fi>=3){
                    fi = fi - 3;
                }
                else{
                    return false;
                }
            }
        }
        return true;
    }
}