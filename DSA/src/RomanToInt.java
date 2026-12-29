
    class Solution {
        public int romanToInt(String s) {
            int  I = 1;
            int  V = 5;
            int X = 10;
            int L= 50;
            int C = 100;
            int D =  500;
            int M = 1000;
            int number = 0;
            int previous = 0 ;
            for (int i = s.length() -1 ; i >= 0;i--){
                char ch = s.charAt(i);
                int current = 0;
                if (ch == 'I') {
                    current += 1;
                }
                else if (ch == 'V') {
                    current+= 5;
                }
                else if (ch == 'X') {
                    current += 10;
                }
                else if (ch == 'L') {
                    current += 50;
                }
                else if (ch == 'C') {
                    current += 100;
                }
                else if (ch == 'D') {
                    current += 500;
                }
                else if (ch == 'M') {
                    current += 1000;
                }
                if(current < previous){
                    number -= current;
                }
                else{
                    number += current;
                }
                previous = current;
            }    return number;

        }
    }

