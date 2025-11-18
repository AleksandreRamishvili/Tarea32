import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try{
            DatagramSocket socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");

            byte[] buffer = new byte[1024];

            while (true){
                String text = sc.next();



                byte[] sendBuffer = text.getBytes();
                DatagramPacket packet = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, 9000);
                socket.send(packet);

                if (text.equals("quit")) {
                    break;
                }
            }

            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);
            String msg = new String(response.getData(), 0, response.getLength());
            System.out.println(msg);

            socket.close();

        } catch (IOException e) {
            e.getStackTrace();
        }
    }
}