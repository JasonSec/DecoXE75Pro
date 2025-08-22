package org.apache.commons.net.ftp;

import androidx.exifinterface.media.ExifInterface;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import javax.net.ServerSocketFactory;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.util.a;
import org.apache.commons.net.util.d;
import org.apache.commons.net.util.e;
import org.apache.commons.net.util.g;

public class m extends c {
    public static final int Z0 = 989;

    /* renamed from: a1  reason: collision with root package name */
    public static final int f94899a1 = 990;

    /* renamed from: b1  reason: collision with root package name */
    private static final String[] f94900b1 = {"C", ExifInterface.LONGITUDE_EAST, ExifInterface.LATITUDE_SOUTH, "P"};

    /* renamed from: c1  reason: collision with root package name */
    private static final String f94901c1 = "C";

    /* renamed from: d1  reason: collision with root package name */
    private static final String f94902d1 = "TLS";

    /* renamed from: e1  reason: collision with root package name */
    private static final String f94903e1 = "AUTH";

    /* renamed from: f1  reason: collision with root package name */
    private static final String f94904f1 = "ADAT";

    /* renamed from: g1  reason: collision with root package name */
    private static final String f94905g1 = "PROT";

    /* renamed from: h1  reason: collision with root package name */
    private static final String f94906h1 = "PBSZ";

    /* renamed from: i1  reason: collision with root package name */
    private static final String f94907i1 = "MIC";

    /* renamed from: j1  reason: collision with root package name */
    private static final String f94908j1 = "CONF";

    /* renamed from: k1  reason: collision with root package name */
    private static final String f94909k1 = "ENC";

    /* renamed from: l1  reason: collision with root package name */
    private static final String f94910l1 = "CCC";
    @Deprecated

    /* renamed from: m1  reason: collision with root package name */
    public static String f94911m1;
    @Deprecated

    /* renamed from: n1  reason: collision with root package name */
    public static String f94912n1;
    @Deprecated

    /* renamed from: o1  reason: collision with root package name */
    public static String f94913o1;
    @Deprecated

    /* renamed from: p1  reason: collision with root package name */
    public static String f94914p1;
    private final boolean K0;
    private final String L0;
    private String M0;
    private SSLContext N0;
    private Socket O0;
    private boolean P0;
    private boolean Q0;
    private boolean R0;
    private boolean S0;
    private String[] T0;
    private String[] U0;
    private TrustManager V0;
    private KeyManager W0;
    private HostnameVerifier X0;
    private boolean Y0;

    public m() {
        this("TLS", false);
    }

    public m(String str) {
        this(str, false);
    }

    public m(String str, boolean z10) {
        this.M0 = "TLS";
        this.P0 = true;
        this.Q0 = true;
        this.R0 = false;
        this.S0 = false;
        this.T0 = null;
        this.U0 = null;
        this.V0 = g.d();
        this.W0 = null;
        this.X0 = null;
        this.L0 = str;
        this.K0 = z10;
        if (z10) {
            N(f94899a1);
        }
    }

    public m(SSLContext sSLContext) {
        this(false, sSLContext);
    }

    public m(boolean z10) {
        this("TLS", z10);
    }

    public m(boolean z10, SSLContext sSLContext) {
        this("TLS", z10);
        this.N0 = sSLContext;
    }

    private boolean Z3(String str) {
        for (String equals : f94900b1) {
            if (equals.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private String j4(String str, String str2) {
        int indexOf = str2.indexOf(str);
        if (indexOf == -1) {
            return null;
        }
        return str2.substring(indexOf + str.length()).trim();
    }

    private KeyManager p4() {
        return this.W0;
    }

    private void u4() throws IOException {
        if (this.N0 == null) {
            this.N0 = d.a(this.L0, p4(), r4());
        }
    }

    public void A4(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        this.U0 = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public Socket B1(int i10, String str) throws IOException {
        return C1(e.b(i10), str);
    }

    public void B4(boolean z10) {
        this.P0 = z10;
    }

    /* access modifiers changed from: protected */
    public Socket C1(String str, String str2) throws IOException {
        Socket C1 = super.C1(str, str2);
        Y3(C1);
        if (C1 instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) C1;
            sSLSocket.setUseClientMode(this.Q0);
            sSLSocket.setEnableSessionCreation(this.P0);
            if (!this.Q0) {
                sSLSocket.setNeedClientAuth(this.R0);
                sSLSocket.setWantClientAuth(this.S0);
            }
            String[] strArr = this.T0;
            if (strArr != null) {
                sSLSocket.setEnabledCipherSuites(strArr);
            }
            String[] strArr2 = this.U0;
            if (strArr2 != null) {
                sSLSocket.setEnabledProtocols(strArr2);
            }
            sSLSocket.startHandshake();
        }
        return C1;
    }

    public void C4(boolean z10) {
        this.Y0 = z10;
    }

    public void D4(HostnameVerifier hostnameVerifier) {
        this.X0 = hostnameVerifier;
    }

    public void E4(KeyManager keyManager) {
        this.W0 = keyManager;
    }

    public void F4(boolean z10) {
        this.R0 = z10;
    }

    public void G4(TrustManager trustManager) {
        this.V0 = trustManager;
    }

    public void H4(boolean z10) {
        this.Q0 = z10;
    }

    public void I4(boolean z10) {
        this.S0 = z10;
    }

    /* access modifiers changed from: protected */
    public void J4() throws IOException {
        HostnameVerifier hostnameVerifier;
        this.O0 = this.f95000e;
        u4();
        SSLSocketFactory socketFactory = this.N0.getSocketFactory();
        String str = this.f95001f;
        if (str == null) {
            str = B().getHostAddress();
        }
        SSLSocket sSLSocket = (SSLSocket) socketFactory.createSocket(this.f95000e, str, this.f95000e.getPort(), false);
        sSLSocket.setEnableSessionCreation(this.P0);
        sSLSocket.setUseClientMode(this.Q0);
        if (!this.Q0) {
            sSLSocket.setNeedClientAuth(this.R0);
            sSLSocket.setWantClientAuth(this.S0);
        } else if (this.Y0) {
            e.a(sSLSocket);
        }
        String[] strArr = this.U0;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = this.T0;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
        sSLSocket.startHandshake();
        this.f95000e = sSLSocket;
        this.C = new BufferedReader(new InputStreamReader(sSLSocket.getInputStream(), t0()));
        this.D = new BufferedWriter(new OutputStreamWriter(sSLSocket.getOutputStream(), t0()));
        if (this.Q0 && (hostnameVerifier = this.X0) != null && !hostnameVerifier.verify(str, sSLSocket.getSession())) {
            throw new SSLHandshakeException("Hostname doesn't match certificate");
        }
    }

    /* access modifiers changed from: protected */
    public void Y3(Socket socket) throws IOException {
    }

    public int a4(byte[] bArr) throws IOException {
        return bArr != null ? d1(f94904f1, a.r(bArr)) : c1(f94904f1);
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        if (this.K0) {
            J4();
        }
        super.b();
        if (!this.K0) {
            c4();
            J4();
        }
    }

    public int b4(String str) throws IOException {
        return d1(f94903e1, str);
    }

    /* access modifiers changed from: protected */
    public void c4() throws SSLException, IOException {
        int d12 = d1(f94903e1, this.M0);
        if (334 != d12 && 234 != d12) {
            throw new SSLException(w0());
        }
    }

    public int d1(String str, String str2) throws IOException {
        int d12 = super.d1(str, str2);
        if (f94910l1.equals(str)) {
            if (200 == d12) {
                this.f95000e.close();
                this.f95000e = this.O0;
                this.C = new BufferedReader(new InputStreamReader(this.f95000e.getInputStream(), t0()));
                this.D = new BufferedWriter(new OutputStreamWriter(this.f95000e.getOutputStream(), t0()));
            } else {
                throw new SSLException(w0());
            }
        }
        return d12;
    }

    public int d4() throws IOException {
        return c1(f94910l1);
    }

    public int e4(byte[] bArr) throws IOException {
        return d1(f94908j1, bArr != null ? a.r(bArr) : "");
    }

    public int f4(byte[] bArr) throws IOException {
        return d1(f94909k1, bArr != null ? a.r(bArr) : "");
    }

    public int g4(byte[] bArr) throws IOException {
        return d1(f94907i1, bArr != null ? a.r(bArr) : "");
    }

    public void h4(long j10) throws SSLException, IOException {
        if (j10 < 0 || 4294967295L < j10) {
            throw new IllegalArgumentException();
        } else if (200 != d1(f94906h1, String.valueOf(j10))) {
            throw new SSLException(w0());
        }
    }

    public void i4(String str) throws SSLException, IOException {
        if (str == null) {
            str = "C";
        }
        if (!Z3(str)) {
            throw new IllegalArgumentException();
        } else if (200 != d1(f94905g1, str)) {
            throw new SSLException(w0());
        } else if ("C".equals(str)) {
            W((SocketFactory) null);
            T((ServerSocketFactory) null);
        } else {
            W(new p(this.N0));
            T(new o(this.N0));
            u4();
        }
    }

    public String k4() {
        return this.M0;
    }

    public boolean l4() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getEnableSessionCreation();
        }
        return false;
    }

    public String[] m4() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getEnabledCipherSuites();
        }
        return null;
    }

    public void n() throws IOException {
        super.n();
        Socket socket = this.O0;
        if (socket != null) {
            socket.close();
        }
        W((SocketFactory) null);
        T((ServerSocketFactory) null);
    }

    public String[] n4() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getEnabledProtocols();
        }
        return null;
    }

    public HostnameVerifier o4() {
        return this.X0;
    }

    public boolean q4() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getNeedClientAuth();
        }
        return false;
    }

    public TrustManager r4() {
        return this.V0;
    }

    public boolean s4() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getUseClientMode();
        }
        return false;
    }

    public boolean t4() {
        Socket socket = this.f95000e;
        if (socket instanceof SSLSocket) {
            return ((SSLSocket) socket).getWantClientAuth();
        }
        return false;
    }

    public boolean v4() {
        return this.Y0;
    }

    public byte[] w4(String str) {
        if (str == null) {
            return null;
        }
        return a.f(j4("ADAT=", str));
    }

    public long x4(long j10) throws SSLException, IOException {
        h4(j10);
        String j42 = j4("PBSZ=", w0());
        if (j42 == null) {
            return j10;
        }
        long parseLong = Long.parseLong(j42);
        return parseLong < j10 ? parseLong : j10;
    }

    public void y4(String str) {
        this.M0 = str;
    }

    public void z4(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        this.T0 = strArr2;
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
    }
}
