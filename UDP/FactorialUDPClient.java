import java.net.*;
import java.util.*;

class FactorialUDPClient {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        byte[] sendData = String.valueOf(n).getBytes();
        InetAddress address = InetAddress.getByName("localhost");

        DatagramPacket request = new DatagramPacket(
            sendData, sendData.length, address, 5000);

        ds.send(request);

        byte[] receiveData = new byte[1024];
        DatagramPacket reply =
            new DatagramPacket(receiveData, receiveData.length);

        ds.receive(reply);

        String result = new String(
            reply.getData(), 0, reply.getLength());

        System.out.println("Factorial = " + result);

        ds.close();
        sc.close();
    }
}
