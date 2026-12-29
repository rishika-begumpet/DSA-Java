public class Palindrome {
    public boolean isPalindrome(int x) {
        int origin = x;
        boolean isPalindrome = false;
        int reverse = 0;
        while (x > 0) {
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x = x / 10;
            if (origin == reverse) {
                return true;
            }
        }
        return origin == reverse;
    }

       public static void main (String args[]){
            Palindrome sol = new Palindrome();
            int x = 1221;
            boolean result = sol.isPalindrome(x);
            System.out.println(result);
           System.out.println(x);
        }
    }


