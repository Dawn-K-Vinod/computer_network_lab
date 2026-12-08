import java.io.*;
import java.net.*;

import java.util.Scanner;

class FactorialTCPClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        out.println(n);

        System.out.println("Factorial = " + in.readLine());

        s.close();
        sc.close();
    }
}
