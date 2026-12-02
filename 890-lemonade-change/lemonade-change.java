class Solution {
    public boolean lemonadeChange(int[] bills) {
       int cntFive=0;
       int cntTen=0;
       for(int i=0;i<bills.length;i++){
        if(bills[i]==5){
            cntFive++;
        }
        else if(bills[i]==10){
            if(cntFive==0)return false;
            else cntFive--;
            cntTen++;
        }
        else{
            if(cntFive==0)return false;
            else if(cntTen==0){
                    if(cntFive<3)return false;
                    cntFive=cntFive-3;
            }
            else{
            cntFive--;
            cntTen--;
            }
        }
       } return true;
    }
}