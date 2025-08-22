package org.apache.commons.net.bsd;

import java.io.IOException;
import java.io.InputStream;
import java.net.BindException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import org.apache.commons.net.io.h;

public class a extends b {
    public static final int A = 1023;

    /* renamed from: y  reason: collision with root package name */
    public static final int f94743y = 514;

    /* renamed from: z  reason: collision with root package name */
    public static final int f94744z = 512;

    public a() {
        N(514);
    }

    /* access modifiers changed from: package-private */
    public InputStream Z() throws IOException {
        ServerSocket serverSocket;
        int i10 = A;
        while (true) {
            if (i10 < 512) {
                serverSocket = null;
                break;
            }
            try {
                serverSocket = this.f95006k.createServerSocket(i10, 1, x());
                break;
            } catch (SocketException unused) {
                i10--;
            }
        }
        if (serverSocket != null) {
            this.f95004i.write(Integer.toString(serverSocket.getLocalPort()).getBytes("UTF-8"));
            this.f95004i.write(0);
            this.f95004i.flush();
            Socket accept = serverSocket.accept();
            serverSocket.close();
            if (!d0() || Y(accept)) {
                return new h(accept, accept.getInputStream());
            }
            accept.close();
            throw new IOException("Security violation: unexpected connection attempt by " + accept.getInetAddress().getHostAddress());
        }
        throw new BindException("All ports in use.");
    }

    public void h(String str, int i10) throws SocketException, IOException, UnknownHostException {
        i0(InetAddress.getByName(str), i10, InetAddress.getLocalHost());
    }

    public void h0(String str, int i10, InetAddress inetAddress) throws SocketException, IOException {
        i0(InetAddress.getByName(str), i10, inetAddress);
    }

    public void i(String str, int i10, InetAddress inetAddress, int i11) throws SocketException, IOException, IllegalArgumentException, UnknownHostException {
        if (i11 < 512 || i11 > 1023) {
            throw new IllegalArgumentException("Invalid port number " + i11);
        }
        super.i(str, i10, inetAddress, i11);
    }

    public void i0(InetAddress inetAddress, int i10, InetAddress inetAddress2) throws SocketException, BindException, IOException {
        int i11 = A;
        while (i11 >= 512) {
            try {
                this.f95000e = this.f95005j.createSocket(inetAddress, i10, inetAddress2, i11);
                break;
            } catch (BindException | SocketException unused) {
                i11--;
            }
        }
        if (i11 >= 512) {
            b();
            return;
        }
        throw new BindException("All ports in use or insufficient permssion.");
    }

    public void j0(String str, String str2, String str3) throws IOException {
        k0(str, str2, str3, false);
    }

    public void k(InetAddress inetAddress, int i10) throws SocketException, IOException {
        i0(inetAddress, i10, InetAddress.getLocalHost());
    }

    public void k0(String str, String str2, String str3, boolean z10) throws IOException {
        f0(str, str2, str3, z10);
    }

    public void l(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws SocketException, IOException, IllegalArgumentException {
        if (i11 < 512 || i11 > 1023) {
            throw new IllegalArgumentException("Invalid port number " + i11);
        }
        super.l(inetAddress, i10, inetAddress2, i11);
    }
}
