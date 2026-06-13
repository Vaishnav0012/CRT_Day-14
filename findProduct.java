import java.io.BufferedReader;
import java.io.InputStreamReader;

class findProduct {
    public static void main(String args[] ) throws Exception {
        //BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        long product = 1;
        long mod = 1000000007;
        String[] numbers = br.readLine().split(" ");

        for (int i = 0; i < n; i++) {
            int x = Integer.parseInt(numbers[i]);
            product  = (product * x)% mod;
        }
        System.out.println(product);
                       
            
    }
}
