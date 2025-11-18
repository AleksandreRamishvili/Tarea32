import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try{
            DatagramSocket socket = new DatagramSocket(9000);
            byte[] receiveBuffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(receiveBuffer, receiveBuffer.length);

            List<String> data = new ArrayList<>();

            while (true){
                socket.receive(packet);
                String msg = new String(packet.getData(), 0, packet.getLength());

                if (msg.equals("quit")){
                    break;
                }

                data.add(msg);
            }

            int clientPort = packet.getPort();
            InetAddress clientAddress = packet.getAddress();

            String longest = "";
            for (String text : data){
                if (text.length() > longest.length()){
                    longest = text;
                }
            }

            String responseText = longest + " " + longest.length();

            byte[] buffer = responseText.getBytes();
            DatagramPacket response = new DatagramPacket(buffer, buffer.length, clientAddress, clientPort);
            socket.send(response);

            socket.close();

        } catch (IOException e){
            e.getStackTrace();
        }
    }
}