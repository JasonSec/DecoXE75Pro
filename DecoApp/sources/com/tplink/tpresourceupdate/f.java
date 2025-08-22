package com.tplink.tpresourceupdate;

import io.netty.handler.ssl.SslProtocols;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class f extends SSLSocketFactory {

    /* renamed from: a  reason: collision with root package name */
    private SSLSocketFactory f80012a;

    class a implements X509TrustManager {
        a() {
        }

        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    public f() throws KeyManagementException, NoSuchAlgorithmException {
        SSLContext instance = SSLContext.getInstance("TLS");
        instance.init((KeyManager[]) null, new TrustManager[]{new a()}, (SecureRandom) null);
        this.f80012a = instance.getSocketFactory();
    }

    private Socket a(Socket socket) {
        if (socket != null && (socket instanceof SSLSocket)) {
            ((SSLSocket) socket).setEnabledProtocols(new String[]{SslProtocols.TLS_v1_1, SslProtocols.TLS_v1_2});
        }
        return socket;
    }

    public Socket createSocket() throws IOException {
        return a(this.f80012a.createSocket());
    }

    public Socket createSocket(String str, int i10) throws IOException, UnknownHostException {
        return a(this.f80012a.createSocket(str, i10));
    }

    public Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) throws IOException, UnknownHostException {
        return a(this.f80012a.createSocket(str, i10, inetAddress, i11));
    }

    public Socket createSocket(InetAddress inetAddress, int i10) throws IOException {
        return a(this.f80012a.createSocket(inetAddress, i10));
    }

    public Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) throws IOException {
        return a(this.f80012a.createSocket(inetAddress, i10, inetAddress2, i11));
    }

    public Socket createSocket(Socket socket, String str, int i10, boolean z10) throws IOException {
        return a(this.f80012a.createSocket(socket, str, i10, z10));
    }

    public String[] getDefaultCipherSuites() {
        return this.f80012a.getDefaultCipherSuites();
    }

    public String[] getSupportedCipherSuites() {
        return this.f80012a.getSupportedCipherSuites();
    }
}
