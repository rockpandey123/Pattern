class binary{
    public static void main(String args[]){

        // Binary to decimal conversion in java
        // int n = 1111111111;
        // int pow = 1;
        // int sum = 0;
        // while(n > 0){
        //     int ud = n % 10;
        //     sum = sum + (ud*pow);
        //     pow *= 2;
        //     n = n / 10;
        // }
        // System.out.println(sum);


        // decimal to binary conversion
        int n = 9;
        int sum = 0;
        int pow = 1;

        while(n > 0){
            int parity = n % 2;
            sum += parity * pow;
            pow *= 10;

            n /= 2;

        }
        System.out.println(sum);
    }
}