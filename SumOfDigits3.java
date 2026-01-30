public class SumOfDigits3 {
    // optimal approach TC -O(log n) & SC -O(1)
    public static void main(String[] args){
        int n = 5675;
        int sum = 0;
        if(n==0){
            System.out.println(0);
            return;
        }
        while(n!=0){
            sum = sum + (n%10);
            n = n/10;
        }
        System.out.println(sum);
    }
}
