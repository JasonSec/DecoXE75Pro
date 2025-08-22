package org.apache.commons.net.smtp;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.io.a;
import org.apache.commons.net.util.d;
import org.apache.commons.net.util.e;

public class f extends c {
    private static final String N = "TLS";
    private final boolean E;
    private final String F;
    private SSLContext G;
    private String[] H;
    private String[] I;
    private TrustManager J;
    private KeyManager K;
    private HostnameVerifier L;
    private boolean M;

    public f() {
        this("TLS", false);
    }

    public f(String str) {
        this(str, false);
    }

    public f(String str, boolean z10) {
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.F = str;
        this.E = z10;
    }

    public f(String str, boolean z10, String str2) {
        super(str2);
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.F = str;
        this.E = z10;
    }

    public f(SSLContext sSLContext) {
        this(false, sSLContext);
    }

    public f(boolean z10) {
        this("TLS", z10);
    }

    public f(boolean z10, SSLContext sSLContext) {
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.E = z10;
        this.G = sSLContext;
        this.F = "TLS";
    }

    private void X0() throws IOException {
        if (this.G == null) {
            this.G = d.a(this.F, V0(), W0());
        }
    }

    private void Z0() throws IOException {
        X0();
        SSLSocketFactory socketFactory = this.G.getSocketFactory();
        String str = this.f95001f;
        if (str == null) {
            str = B().getHostAddress();
        }
        SSLSocket sSLSocket = (SSLSocket) socketFactory.createSocket(this.f95000e, str, C(), true);
        sSLSocket.setEnableSessionCreation(true);
        sSLSocket.setUseClientMode(true);
        if (this.M) {
            e.a(sSLSocket);
        }
        String[] strArr = this.I;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = this.H;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
        sSLSocket.startHandshake();
        this.f95000e = sSLSocket;
        this.f95003h = sSLSocket.getInputStream();
        this.f95004i = sSLSocket.getOutputStream();
        this.f95221w = new a(new InputStreamReader(this.f95003h, this.f95219u));
        this.f95222x = new BufferedWriter(new OutputStreamWriter(this.f95004i, this.f95219u));
        HostnameVerifier hostnameVerifier = this.L;
        if (hostnameVerifier != null && !hostnameVerifier.verify(str, sSLSocket.getSession())) {
            throw new SSLHandshakeException("Hostname doesn't match certificate");
        }
    }

    public boolean R0() throws IOException {
        if (!e.c(v0("STARTTLS"))) {
            return false;
        }
        Z0();
        return true;
    }

    public String[] S0() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getEnabledCipherSuites();
        }
        return null;
    }

    public String[] T0() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getEnabledProtocols();
        }
        return null;
    }

    public HostnameVerifier U0() {
        return this.L;
    }

    public KeyManager V0() {
        return this.K;
    }

    public TrustManager W0() {
        return this.J;
    }

    public boolean Y0() {
        return this.M;
    }

    public void a1(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        this.H = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        if (this.E) {
            Z0();
        }
        super.b();
    }

    public void b1(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        this.I = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
    }

    public void c1(boolean z10) {
        this.M = z10;
    }

    public void d1(HostnameVerifier hostnameVerifier) {
        this.L = hostnameVerifier;
    }

    public void e1(KeyManager keyManager) {
        this.K = keyManager;
    }

    public void f1(TrustManager trustManager) {
        this.J = trustManager;
    }
}
