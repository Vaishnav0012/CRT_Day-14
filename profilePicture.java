import java.io.BufferedReader;
import java.io.InputStreamReader;

class profilePicture {

    public static void main(String args[]) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int L = Integer.parseInt(br.readLine());
        int N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {

            String[] input = br.readLine().split(" ");
            int W = Integer.parseInt(input[0]);
            int H = Integer.parseInt(input[1]);

            if (W < L || H < L) {
                System.out.println("UPLOAD ANOTHER");
            } 
            else if (W == H) {
                System.out.println("ACCEPTED");
            } 
            else {
                System.out.println("CROP IT");
            }
        }
    }
}