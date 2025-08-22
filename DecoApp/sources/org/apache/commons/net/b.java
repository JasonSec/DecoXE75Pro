package org.apache.commons.net;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public interface b {
    DatagramSocket a(int i10, InetAddress inetAddress) throws SocketException;

    DatagramSocket b(int i10) throws SocketException;

    DatagramSocket c() throws SocketException;
}
