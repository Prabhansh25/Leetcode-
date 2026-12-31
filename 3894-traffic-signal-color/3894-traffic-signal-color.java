class Solution {
    public String trafficSignal(int timer) {
        if(timer == 0){
            return "Green" ;
        }
        else if ( timer < 30){
            return "Invalid" ;
        }
        else if (timer == 30){
            return "Orange" ;
        }
        else if (timer > 90){
            return "Invalid";
        }
        else {
            return "Red" ;
        }
    }
}