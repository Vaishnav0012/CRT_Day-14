public class palindromeNumber {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int x1 = x;
        int rev = 0;
        while(x!=0){
            int a = x%10;
            rev = 10*rev + a;
            x=x/10;
        }
        return x1 == rev;
    }

    public static void main(String[] args) {
        palindromeNumber pn = new palindromeNumber();
        int x = 121;
        System.out.println(pn.isPalindrome(x));
    }
}
