public class Count2 {
    public  static  void  main(String [] args) {
        int n = 686887;

        if (n == 0) { // Guard Clause
            System.out.println(1);
            return;
        }
        n = Math.abs(n);
        int digit = (int) Math.log10(n)+1;
        System.out.println(digit);
    }
}