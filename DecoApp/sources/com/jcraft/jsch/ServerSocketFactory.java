package com.jcraft.jsch;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;

public interface ServerSocketFactory {
    ServerSocket createServerSocket(int i10, int i11, InetAddress inetAddress) throws IOException;
}
