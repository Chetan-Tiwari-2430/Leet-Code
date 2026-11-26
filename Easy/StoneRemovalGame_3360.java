class Solution {
    public boolean canAliceWin(int n) {
        int takes = 10;
        int step = 0;
        while(n >= takes){
            n -= takes;
            takes -= 1;
            step++;
        }
        return !(step % 2 == 0);
    }
}