class Solution {
    public boolean canAliceWin(int n) {
        int p = 10 ;
        int cnt  = 0 ;
        if(n<10) {
            return false ;
        }
        int b = 0 ;
        while(n>=p){
            b = n-p ;
        
        if( b < p-1  && p%2 == 0 ){
            return true ;
        }
        else if ( (b < p-1) && p %2 != 0 ) {
            return false ;
        }
        n = b ;
        p-- ;
        cnt ++ ;
        }
        if(cnt %2 == 0 ){
            return false ;
        }
        else {
            return true ;
        }
    }
}