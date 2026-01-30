public class ReverseNum {
    public static  void main(String [] args) {
        int n = 12345;
        int rev = 0;

        // Extraction of digits method
        while(n>0) {
            int lastdigit = n % 10;
            n = n / 10;
            rev = (rev * 10) + lastdigit;
        }
        System.out.println(rev);
    }
}
