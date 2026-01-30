public class Factorial {
    public  static  void  main(String [] args){
        int n = 6;
        long fact = 1;
        if(n<0){
            System.out.println("factorial is not defined for Negative numbers ");
        }
        for(int i=1; i<=n; i++){
            fact = fact*i;

        }
        System.out.println(fact);
    }

}
