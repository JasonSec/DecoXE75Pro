package org.apache.commons.net.ftp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import io.netty.util.internal.StringUtil;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ProtocolCommandSupport;
import org.apache.commons.net.g;
import org.apache.commons.net.io.a;

public class b extends g {
    public static final int E = 20;
    public static final int F = 21;
    public static final int G = 0;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 3;
    public static final int K = 4;
    public static final int L = 5;
    public static final int M = 6;
    public static final int N = 7;
    public static final int O = 8;
    public static final int P = 9;
    public static final int Q = 10;
    public static final int R = 11;
    public static final int S = 12;
    public static final String T = "ISO-8859-1";
    public static final int U = 3;
    private static final String V = "AEILNTCFRPSBC";
    protected boolean A = false;
    private boolean B = true;
    protected BufferedReader C;
    protected BufferedWriter D;

    /* renamed from: u  reason: collision with root package name */
    protected int f94757u;

    /* renamed from: v  reason: collision with root package name */
    protected ArrayList<String> f94758v;

    /* renamed from: w  reason: collision with root package name */
    protected boolean f94759w;

    /* renamed from: x  reason: collision with root package name */
    protected String f94760x;

    /* renamed from: y  reason: collision with root package name */
    protected String f94761y;

    /* renamed from: z  reason: collision with root package name */
    protected ProtocolCommandSupport f94762z;

    public b() {
        N(21);
        this.f94758v = new ArrayList<>();
        this.f94759w = false;
        this.f94760x = null;
        this.f94761y = "ISO-8859-1";
        this.f94762z = new ProtocolCommandSupport(this);
    }

    private String Z(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (str2 != null) {
            sb2.append(' ');
            sb2.append(str2);
        }
        sb2.append("\r\n");
        return sb2.toString();
    }

    private void a0() throws IOException {
        b0(true);
    }

    private void b0(boolean z10) throws IOException {
        this.f94759w = true;
        this.f94758v.clear();
        String readLine = this.C.readLine();
        if (readLine != null) {
            int length = readLine.length();
            if (length >= 3) {
                try {
                    String substring = readLine.substring(0, 3);
                    this.f94757u = Integer.parseInt(substring);
                    this.f94758v.add(readLine);
                    if (length > 3) {
                        char charAt = readLine.charAt(3);
                        if (charAt == '-') {
                            while (true) {
                                String readLine2 = this.C.readLine();
                                if (readLine2 != null) {
                                    this.f94758v.add(readLine2);
                                    if (A0()) {
                                        if (!g0(readLine2, substring)) {
                                            break;
                                        }
                                    } else if (!d0(readLine2)) {
                                        break;
                                    }
                                } else {
                                    throw new FTPConnectionClosedException("Connection closed without indication.");
                                }
                            }
                        } else if (B0()) {
                            if (length == 4) {
                                throw new MalformedServerReplyException("Truncated server reply: '" + readLine + "'");
                            } else if (charAt != ' ') {
                                throw new MalformedServerReplyException("Invalid server reply: '" + readLine + "'");
                            }
                        }
                    } else if (B0()) {
                        throw new MalformedServerReplyException("Truncated server reply: '" + readLine + "'");
                    }
                    if (z10) {
                        p(this.f94757u, w0());
                    }
                    if (this.f94757u == 421) {
                        throw new FTPConnectionClosedException("FTP response 421 received.  Server closed connection.");
                    }
                } catch (NumberFormatException unused) {
                    throw new MalformedServerReplyException("Could not parse response code.\nServer Reply: " + readLine);
                }
            } else {
                throw new MalformedServerReplyException("Truncated server reply: " + readLine);
            }
        } else {
            throw new FTPConnectionClosedException("Connection closed without indication.");
        }
    }

    private boolean d0(String str) {
        return str.length() <= 3 || str.charAt(3) == '-' || !Character.isDigit(str.charAt(0));
    }

    private void f0(String str) throws IOException, FTPConnectionClosedException, SocketException {
        try {
            this.D.write(str);
            this.D.flush();
        } catch (SocketException e10) {
            if (!J()) {
                throw new FTPConnectionClosedException("Connection unexpectedly closed.");
            }
            throw e10;
        }
    }

    private boolean g0(String str, String str2) {
        return !str.startsWith(str2) || str.charAt(3) != ' ';
    }

    public boolean A0() {
        return this.A;
    }

    public boolean B0() {
        return this.B;
    }

    public int C0() throws IOException {
        return e1(FTPCmd.LIST);
    }

    public int D0(String str) throws IOException {
        return f1(FTPCmd.LIST, str);
    }

    public int E0(String str) throws IOException {
        return f1(FTPCmd.MDTM, str);
    }

    public int F0(String str, String str2) throws IOException {
        FTPCmd fTPCmd = FTPCmd.MFMT;
        return f1(fTPCmd, str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
    }

    public int G0(String str) throws IOException {
        return f1(FTPCmd.MKD, str);
    }

    public int H0() throws IOException {
        return e1(FTPCmd.MLSD);
    }

    public int I0(String str) throws IOException {
        return f1(FTPCmd.MLSD, str);
    }

    public int J0() throws IOException {
        return e1(FTPCmd.MLST);
    }

    public int K0(String str) throws IOException {
        return f1(FTPCmd.MLST, str);
    }

    public int L0(int i10) throws IOException {
        return f1(FTPCmd.MODE, V.substring(i10, i10 + 1));
    }

    public int M0() throws IOException {
        return e1(FTPCmd.NLST);
    }

    public int N0(String str) throws IOException {
        return f1(FTPCmd.NLST, str);
    }

    public int O0() throws IOException {
        return e1(FTPCmd.NOOP);
    }

    public int P0(String str) throws IOException {
        return f1(FTPCmd.PASS, str);
    }

    public int Q0() throws IOException {
        return e1(FTPCmd.PASV);
    }

    public int R0(InetAddress inetAddress, int i10) throws IOException {
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append(inetAddress.getHostAddress().replace('.', StringUtil.COMMA));
        sb2.append(StringUtil.COMMA);
        sb2.append(i10 >>> 8);
        sb2.append(StringUtil.COMMA);
        sb2.append(i10 & 255);
        return f1(FTPCmd.PORT, sb2.toString());
    }

    public int S0() throws IOException {
        return e1(FTPCmd.PWD);
    }

    public int T0() throws IOException {
        return e1(FTPCmd.QUIT);
    }

    public int U0() throws IOException {
        return e1(FTPCmd.REIN);
    }

    public int V0(String str) throws IOException {
        return f1(FTPCmd.REST, str);
    }

    public int W0(String str) throws IOException {
        return f1(FTPCmd.RETR, str);
    }

    public int X0(String str) throws IOException {
        return f1(FTPCmd.RMD, str);
    }

    public int Y0(String str) throws IOException {
        return f1(FTPCmd.RNFR, str);
    }

    public int Z0(String str) throws IOException {
        return f1(FTPCmd.RNTO, str);
    }

    public int a1(int i10) throws IOException {
        return b1(i10, (String) null);
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        h0((Reader) null);
    }

    @Deprecated
    public int b1(int i10, String str) throws IOException {
        return d1(e.b(i10), str);
    }

    /* access modifiers changed from: protected */
    public void c0() throws IOException {
        b0(false);
    }

    public int c1(String str) throws IOException {
        return d1(str, (String) null);
    }

    public int d1(String str, String str2) throws IOException {
        if (this.D != null) {
            String Z = Z(str, str2);
            f0(Z);
            o(str, Z);
            a0();
            return this.f94757u;
        }
        throw new IOException("Connection is not open");
    }

    /* access modifiers changed from: protected */
    public void e0() throws IOException {
        f0(Z(FTPCmd.NOOP.getCommand(), (String) null));
        c0();
    }

    public int e1(FTPCmd fTPCmd) throws IOException {
        return f1(fTPCmd, (String) null);
    }

    public int f1(FTPCmd fTPCmd, String str) throws IOException {
        return d1(fTPCmd.getCommand(), str);
    }

    public void g1(String str) {
        this.f94761y = str;
    }

    /* access modifiers changed from: protected */
    public void h0(Reader reader) throws IOException {
        super.b();
        if (reader == null) {
            this.C = new a(new InputStreamReader(this.f95003h, t0()));
        } else {
            this.C = new a(reader);
        }
        this.D = new BufferedWriter(new OutputStreamWriter(this.f95004i, t0()));
        if (this.f95007l > 0) {
            int soTimeout = this.f95000e.getSoTimeout();
            this.f95000e.setSoTimeout(this.f95007l);
            try {
                a0();
                if (l.e(this.f94757u)) {
                    a0();
                }
                this.f95000e.setSoTimeout(soTimeout);
            } catch (SocketTimeoutException e10) {
                IOException iOException = new IOException("Timed out waiting for initial connect reply");
                iOException.initCause(e10);
                throw iOException;
            } catch (Throwable th2) {
                this.f95000e.setSoTimeout(soTimeout);
                throw th2;
            }
        } else {
            a0();
            if (l.e(this.f94757u)) {
                a0();
            }
        }
    }

    public void h1(boolean z10) {
        this.A = z10;
    }

    public int i0() throws IOException {
        return e1(FTPCmd.ABOR);
    }

    public void i1(boolean z10) {
        this.B = z10;
    }

    public int j0(String str) throws IOException {
        return f1(FTPCmd.ACCT, str);
    }

    public int j1(String str) throws IOException {
        return f1(FTPCmd.SITE, str);
    }

    public int k0(int i10) throws IOException {
        return f1(FTPCmd.ALLO, Integer.toString(i10));
    }

    public int k1(String str) throws IOException {
        return f1(FTPCmd.SMNT, str);
    }

    public int l0(int i10, int i11) throws IOException {
        FTPCmd fTPCmd = FTPCmd.ALLO;
        return f1(fTPCmd, Integer.toString(i10) + " R " + Integer.toString(i11));
    }

    public int l1() throws IOException {
        return e1(FTPCmd.STAT);
    }

    public int m0(String str) throws IOException {
        return f1(FTPCmd.APPE, str);
    }

    public int m1(String str) throws IOException {
        return f1(FTPCmd.STAT, str);
    }

    public void n() throws IOException {
        super.n();
        this.C = null;
        this.D = null;
        this.f94759w = false;
        this.f94760x = null;
    }

    public int n0() throws IOException {
        return e1(FTPCmd.CDUP);
    }

    public int n1(String str) throws IOException {
        return f1(FTPCmd.STOR, str);
    }

    public int o0(String str) throws IOException {
        return f1(FTPCmd.CWD, str);
    }

    public int o1() throws IOException {
        return e1(FTPCmd.STOU);
    }

    public int p0(String str) throws IOException {
        return f1(FTPCmd.DELE, str);
    }

    public int p1(String str) throws IOException {
        return f1(FTPCmd.STOU, str);
    }

    public int q0(InetAddress inetAddress, int i10) throws IOException {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String hostAddress = inetAddress.getHostAddress();
        int indexOf = hostAddress.indexOf("%");
        if (indexOf > 0) {
            hostAddress = hostAddress.substring(0, indexOf);
        }
        sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
        if (inetAddress instanceof Inet4Address) {
            str = TerminalMeta.ANDROID;
        } else {
            if (inetAddress instanceof Inet6Address) {
                str = "2";
            }
            sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
            sb2.append(hostAddress);
            sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
            sb2.append(i10);
            sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
            return f1(FTPCmd.EPRT, sb2.toString());
        }
        sb2.append(str);
        sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
        sb2.append(hostAddress);
        sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
        sb2.append(i10);
        sb2.append(com.amazon.identity.auth.device.datastore.a.f17691i);
        return f1(FTPCmd.EPRT, sb2.toString());
    }

    public int q1(int i10) throws IOException {
        return f1(FTPCmd.STRU, V.substring(i10, i10 + 1));
    }

    public int r0() throws IOException {
        return e1(FTPCmd.EPSV);
    }

    public int r1() throws IOException {
        return e1(FTPCmd.SYST);
    }

    /* access modifiers changed from: protected */
    public ProtocolCommandSupport s() {
        return this.f94762z;
    }

    public int s0() throws IOException {
        return e1(FTPCmd.FEAT);
    }

    public int s1(int i10) throws IOException {
        return f1(FTPCmd.TYPE, V.substring(i10, i10 + 1));
    }

    public String t0() {
        return this.f94761y;
    }

    public int t1(int i10, int i11) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(V.charAt(i10));
        sb2.append(' ');
        if (i10 == 3) {
            sb2.append(i11);
        } else {
            sb2.append(V.charAt(i11));
        }
        return f1(FTPCmd.TYPE, sb2.toString());
    }

    public int u0() throws IOException {
        a0();
        return this.f94757u;
    }

    public int u1(String str) throws IOException {
        return f1(FTPCmd.USER, str);
    }

    public int v0() {
        return this.f94757u;
    }

    public String w0() {
        if (!this.f94759w) {
            return this.f94760x;
        }
        StringBuilder sb2 = new StringBuilder(256);
        Iterator<String> it2 = this.f94758v.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            sb2.append("\r\n");
        }
        this.f94759w = false;
        String sb3 = sb2.toString();
        this.f94760x = sb3;
        return sb3;
    }

    public String[] x0() {
        ArrayList<String> arrayList = this.f94758v;
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public int y0() throws IOException {
        return e1(FTPCmd.HELP);
    }

    public int z0(String str) throws IOException {
        return f1(FTPCmd.HELP, str);
    }
}
