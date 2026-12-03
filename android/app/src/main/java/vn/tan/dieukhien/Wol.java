package vn.tan.dieukhien;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/** Gửi "magic packet" Wake-on-LAN để bật máy tính trong mạng nội bộ. */
public class Wol {
    public static boolean send(String mac) {
        byte[] m = parse(mac);
        if (m == null) return false;
        try {
            byte[] pkt = new byte[102];
            for (int i = 0; i < 6; i++) pkt[i] = (byte) 0xFF;
            for (int i = 6; i < 102; i += 6) System.arraycopy(m, 0, pkt, i, 6);
            DatagramSocket sock = new DatagramSocket();
            sock.setBroadcast(true);
            String[] targets = {"255.255.255.255", "192.168.1.255", "192.168.0.255", "192.168.2.255"};
            int[] ports = {9, 7};
            for (String ip : targets) {
                try {
                    InetAddress addr = InetAddress.getByName(ip);
                    for (int port : ports)
                        for (int k = 0; k < 3; k++)
                            sock.send(new DatagramPacket(pkt, pkt.length, addr, port));
                } catch (Exception ignore) { }
            }
            sock.close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** Mã xác thực lệnh bật máy = SHA-256 của ("dkm:" + id + ":" + mật khẩu). Không gửi mật khẩu thật qua mạng. */
    public static String token(String id, String pw) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest(("dkm:" + id + ":" + pw).getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : h) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) { return ""; }
    }

    static byte[] parse(String mac) {
        if (mac == null) return null;
        String[] p = mac.trim().split("[:\\-\\s]+");
        if (p.length != 6) return null;
        byte[] b = new byte[6];
        try {
            for (int i = 0; i < 6; i++) b[i] = (byte) Integer.parseInt(p[i], 16);
        } catch (Exception e) { return null; }
        return b;
    }
}
