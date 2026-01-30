public class SumOfDigits2 {
    // better approach Tc - O(d) & SC - O(1)
    public static void main(String[] args){
        int n = 9803;
        int sum = 0;
        int lastdigit = 0;
        while(n>0){
            lastdigit = n%10;
            sum = sum + lastdigit;
            n = n/10;
        }
        System.out.println(sum);



    }
}
