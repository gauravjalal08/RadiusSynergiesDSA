public class SeriesSum {
    public static void main(String[] args) {
        int n=10;
        printSeries(n);
    }
    public static void printSeries(int n) {
        int a=1,b=1;
        int even=8;
        int sum=0;
        for(int i=1;i<=n;i++){
            if(i%2!=0){
                System.out.println(a +" ");
                sum+=a;
                int c= a+b;
                a=b;
                b=c;
            }
            else {
                System.out.println(even + " ");
                sum+=even;
                even++;
            }
        }
        System.out.println("\nSum =" +sum);
    }
}
