class Solution {
    public boolean canAliceWin(int n) {
        if (n<10) return false;
        int num = 10;
        while(n > 0){
            n -= (num--);
            if(n < num) return num % 2 != 0;
        }
        return true;
    }
}
