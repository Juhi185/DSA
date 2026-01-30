public class Range {
    public  static  void main(String [] rags){ //brute force
        int r = 1;   int l =8;
        int k = 2;
        int count = 0;
        for(int i=1; i<=8; i++){
            if(i%k==0){
                count++;
            }

        }
        System.out.println(count);

    }
}
