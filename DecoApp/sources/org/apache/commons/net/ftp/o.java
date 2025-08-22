package org.apache.commons.net.ftp;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocket;

public class o extends ServerSocketFactory {

    /* renamed from: a  reason: collision with root package name */
    private final SSLContext f94926a;

    public o(SSLContext sSLContext) {
        this.f94926a = sSLContext;
    }

    public ServerSocket a(ServerSocket serverSocket) {
        ((SSLServerSocket) serverSocket).setUseClientMode(true);
        return serverSocket;
    }

    public ServerSocket createServerSocket() throws IOException {
        return a(this.f94926a.getServerSocketFactory().createServerSocket());
    }

    public ServerSocket createServerSocket(int i10) throws IOException {
        return a(this.f94926a.getServerSocketFactory().createServerSocket(i10));
    }

    public ServerSocket createServerSocket(int i10, int i11) throws IOException {
        return a(this.f94926a.getServerSocketFactory().createServerSocket(i10, i11));
    }

    public ServerSocket createServerSocket(int i10, int i11, InetAddress inetAddress) throws IOException {
        return a(this.f94926a.getServerSocketFactory().createServerSocket(i10, i11, inetAddress));
    }
}
