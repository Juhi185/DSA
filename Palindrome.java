public class Palindrome {
    public static  void main(String [] args){
        int n = 121;
        int original = n;
        int rev = 0;
        while(n>0){
            int lastdigit = n%10;
            n = n/10;
            rev = (rev*10)+ lastdigit;


        }
        if(original==rev){
            System.out.println(rev + " Palindrome number");
        }
        else {
            System.out.println("Not a palindrome number");
        }

    }
}
