package com.tplink.cloud.core.https;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.LinkedList;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class f extends SSLSocketFactory {

    /* renamed from: b  reason: collision with root package name */
    private static String[] f45925b;

    /* renamed from: c  reason: collision with root package name */
    private static String[] f45926c;

    /* renamed from: a  reason: collision with root package name */
    private final SSLSocketFactory f45927a;

    static {
        try {
            SSLSocket sSLSocket = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
            if (sSLSocket != null) {
                LinkedList linkedList = new LinkedList();
                for (String str : sSLSocket.getSupportedProtocols()) {
                    if (!str.toUpperCase().contains("SSL")) {
                        linkedList.add(str);
                    }
                }
                f45925b = (String[]) linkedList.toArray(new String[linkedList.size()]);
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public f(SSLSocketFactory sSLSocketFactory) {
        this.f45927a = sSLSocketFactory;
    }

    public f(X509TrustManager x509TrustManager) {
        try {
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init((KeyManager[]) null, x509TrustManager != null ? new X509TrustManager[]{x509TrustManager} : null, (SecureRandom) null);
            this.f45927a = instance.getSocketFactory();
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }

    private Socket a(Socket socket) {
        String[] strArr;
        if ((socket instanceof SSLSocket) && (strArr = f45925b) != null) {
            ((SSLSocket) socket).setEnabledProtocols(strArr);
        }
        return socket;
    }

    public Socket createSocket() throws IOException {
        return this.f45927a.createSocket();
    }

    public Socket createSocket(String str, int i10) throws IOException {
        return a(this.f45927a.createSocket(str, i10));
    }

    public Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) throws IOException {
        return a(this.f45927a.createSocket(str, i10, inetAddress, i11));
    }

    public Socket createSocket(InetAddress inetAddress, int i10) throws IOException {
        return a(this.f45927a.createSocket(inetAddress, i10));
    }

    public Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws IOException {
        return a(this.f45927a.createSocket(inetAddress, i10, inetAddress2, i11));
    }

    public Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        return a(this.f45927a.createSocket(socket, str, i10, z10));
    }

    public String[] getDefaultCipherSuites() {
        return f45926c;
    }

    public String[] getSupportedCipherSuites() {
        return f45926c;
    }
}
