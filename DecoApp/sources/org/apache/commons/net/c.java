package org.apache.commons.net;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class c implements b {
    public DatagramSocket a(int i10, InetAddress inetAddress) throws SocketException {
        return new DatagramSocket(i10, inetAddress);
    }

    public DatagramSocket b(int i10) throws SocketException {
        return new DatagramSocket(i10);
    }

    public DatagramSocket c() throws SocketException {
        return new DatagramSocket();
    }
}
