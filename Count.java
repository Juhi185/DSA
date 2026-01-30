public class Count {
    public  static void  main(String [] args){
        int n = 5454635;
        int lastdigit = 0;
        int count = 0;
        if(n==0){
            System.out.println(1);
        }
        while(n>0){
            lastdigit = n%10;
            n = n/10;
            count++;

        }
        System.out.println(count);
    }
}
