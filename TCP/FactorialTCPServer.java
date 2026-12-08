import java.io.*;
import java.net.*;

class FactorialTCPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        int n = Integer.parseInt(in.readLine());

        long fact = 1;
        for (int i = 1; i <= n; i++)
            fact *= i;

        out.println(fact);

        s.close();
        ss.close();
    }
}
