package org.apache.commons.net.ftp;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocket;

public class p extends SocketFactory {

    /* renamed from: a  reason: collision with root package name */
    private final SSLContext f94927a;

    public p(SSLContext sSLContext) {
        this.f94927a = sSLContext;
    }

    @Deprecated
    public ServerSocket a(int i10) throws IOException {
        return d(this.f94927a.getServerSocketFactory().createServerSocket(i10));
    }

    @Deprecated
    public ServerSocket b(int i10, int i11) throws IOException {
        return d(this.f94927a.getServerSocketFactory().createServerSocket(i10, i11));
    }

    @Deprecated
    public ServerSocket c(int i10, int i11, InetAddress inetAddress) throws IOException {
        return d(this.f94927a.getServerSocketFactory().createServerSocket(i10, i11, inetAddress));
    }

    public Socket createSocket() throws IOException {
        return this.f94927a.getSocketFactory().createSocket();
    }

    public Socket createSocket(String str, int i10) throws UnknownHostException, IOException {
        return this.f94927a.getSocketFactory().createSocket(str, i10);
    }

    public Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) throws UnknownHostException, IOException {
        return this.f94927a.getSocketFactory().createSocket(str, i10, inetAddress, i11);
    }

    public Socket createSocket(InetAddress inetAddress, int i10) throws IOException {
        return this.f94927a.getSocketFactory().createSocket(inetAddress, i10);
    }

    public Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws IOException {
        return this.f94927a.getSocketFactory().createSocket(inetAddress, i10, inetAddress2, i11);
    }

    @Deprecated
    public ServerSocket d(ServerSocket serverSocket) throws IOException {
        ((SSLServerSocket) serverSocket).setUseClientMode(true);
        return serverSocket;
    }
}
