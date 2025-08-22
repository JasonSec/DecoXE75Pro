package com.tplink.ssh2;

import com.jcraft.jsch.SocketFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class l0 implements SocketFactory {

    /* renamed from: a  reason: collision with root package name */
    private final javax.net.SocketFactory f57563a;

    public l0(javax.net.SocketFactory socketFactory) {
        this.f57563a = socketFactory;
    }

    public Socket createSocket(String str, int i10) throws IOException, UnknownHostException {
        return this.f57563a.createSocket(str, i10);
    }

    public InputStream getInputStream(Socket socket) throws IOException {
        return socket.getInputStream();
    }

    public OutputStream getOutputStream(Socket socket) throws IOException {
        return socket.getOutputStream();
    }
}
