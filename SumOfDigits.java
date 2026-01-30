public class SumOfDigits {
    //brute force  TC&SC-O(d)
    public static void main(String [] args ){
        int n = 467424;
        int sum = 0;
        String s = String.valueOf(n);
        for(int i=0; i<s.length(); i++){
            sum = sum + (s.charAt(i)-'0');
        }
        System.out.println(sum);
    }
}
