import java.net.*;

class FactorialUDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        System.out.println("Waiting for packet...");

        byte[] receiveData = new byte[1024];
        DatagramPacket request =
            new DatagramPacket(receiveData, receiveData.length);

        ds.receive(request);

        String text = new String(
            request.getData(), 0, request.getLength());
        int n = Integer.parseInt(text.trim());

        long fact = 1;
        for (int i = 1; i <= n; i++)
            fact *= i;

        byte[] sendData = String.valueOf(fact).getBytes();

        DatagramPacket reply = new DatagramPacket(
            sendData, sendData.length,
            request.getAddress(), request.getPort());

        ds.send(reply);
        ds.close();
    }
}
