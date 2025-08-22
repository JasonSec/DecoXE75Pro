package org.apache.commons.net.ftp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import io.netty.util.internal.StringUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ftp.parser.e;
import org.apache.commons.net.ftp.parser.h;
import org.apache.commons.net.io.CopyStreamEvent;
import org.apache.commons.net.io.f;
import org.apache.commons.net.io.i;
import org.apache.commons.net.io.k;
import org.apache.commons.net.io.l;

public class c extends b implements a {
    public static final String C0 = "org.apache.commons.net.ftp.systemType";
    public static final String D0 = "org.apache.commons.net.ftp.systemType.default";
    public static final String E0 = "/systemType.properties";
    public static final int F0 = 0;
    public static final int G0 = 1;
    public static final int H0 = 2;
    public static final int I0 = 3;
    private static final Pattern J0 = Pattern.compile("(\\d{1,3},\\d{1,3},\\d{1,3},\\d{1,3}),(\\d{1,3}),(\\d{1,3})");
    private boolean A0 = false;
    private HashMap<String, Set<String>> B0;
    private int W;
    private int X;
    private int Y;
    private String Z;

    /* renamed from: a0  reason: collision with root package name */
    private final Random f94763a0;

    /* renamed from: b0  reason: collision with root package name */
    private int f94764b0;

    /* renamed from: c0  reason: collision with root package name */
    private int f94765c0;

    /* renamed from: d0  reason: collision with root package name */
    private InetAddress f94766d0;

    /* renamed from: e0  reason: collision with root package name */
    private InetAddress f94767e0;

    /* renamed from: f0  reason: collision with root package name */
    private InetAddress f94768f0;

    /* renamed from: g0  reason: collision with root package name */
    private int f94769g0;

    /* renamed from: h0  reason: collision with root package name */
    private int f94770h0;

    /* renamed from: i0  reason: collision with root package name */
    private int f94771i0;

    /* renamed from: j0  reason: collision with root package name */
    private int f94772j0;

    /* renamed from: k0  reason: collision with root package name */
    private boolean f94773k0;

    /* renamed from: l0  reason: collision with root package name */
    private long f94774l0;

    /* renamed from: m0  reason: collision with root package name */
    private e f94775m0;

    /* renamed from: n0  reason: collision with root package name */
    private int f94776n0;

    /* renamed from: o0  reason: collision with root package name */
    private int f94777o0;

    /* renamed from: p0  reason: collision with root package name */
    private int f94778p0;

    /* renamed from: q0  reason: collision with root package name */
    private boolean f94779q0;

    /* renamed from: r0  reason: collision with root package name */
    private boolean f94780r0;

    /* renamed from: s0  reason: collision with root package name */
    private String f94781s0;

    /* renamed from: t0  reason: collision with root package name */
    private f f94782t0;

    /* renamed from: u0  reason: collision with root package name */
    private String f94783u0;

    /* renamed from: v0  reason: collision with root package name */
    private d f94784v0;

    /* renamed from: w0  reason: collision with root package name */
    private org.apache.commons.net.io.c f94785w0;

    /* renamed from: x0  reason: collision with root package name */
    private long f94786x0;

    /* renamed from: y0  reason: collision with root package name */
    private int f94787y0 = 1000;

    /* renamed from: z0  reason: collision with root package name */
    private b f94788z0 = new C0606c(this);

    private static class a implements org.apache.commons.net.io.c {

        /* renamed from: a  reason: collision with root package name */
        private final c f94789a;

        /* renamed from: b  reason: collision with root package name */
        private final long f94790b;

        /* renamed from: c  reason: collision with root package name */
        private final int f94791c;

        /* renamed from: d  reason: collision with root package name */
        private long f94792d = System.currentTimeMillis();

        /* renamed from: e  reason: collision with root package name */
        private int f94793e;

        a(c cVar, long j10, int i10) throws SocketException {
            this.f94790b = j10;
            this.f94789a = cVar;
            this.f94791c = cVar.G();
            cVar.V(i10);
        }

        public void b(long j10, int i10, long j11) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f94792d > this.f94790b) {
                try {
                    this.f94789a.e0();
                } catch (SocketTimeoutException unused) {
                    this.f94793e++;
                } catch (IOException unused2) {
                }
                this.f94792d = currentTimeMillis;
            }
        }

        public void d(CopyStreamEvent copyStreamEvent) {
            b(copyStreamEvent.getTotalBytesTransferred(), copyStreamEvent.getBytesTransferred(), copyStreamEvent.getStreamSize());
        }

        /* access modifiers changed from: package-private */
        public void e() throws IOException {
            while (true) {
                try {
                    int i10 = this.f94793e;
                    this.f94793e = i10 - 1;
                    if (i10 > 0) {
                        this.f94789a.c0();
                    } else {
                        return;
                    }
                } finally {
                    this.f94789a.V(this.f94791c);
                }
            }
        }
    }

    public interface b {
        String resolve(String str) throws UnknownHostException;
    }

    /* renamed from: org.apache.commons.net.ftp.c$c  reason: collision with other inner class name */
    public static class C0606c implements b {

        /* renamed from: a  reason: collision with root package name */
        private c f94794a;

        public C0606c(c cVar) {
            this.f94794a = cVar;
        }

        public String resolve(String str) throws UnknownHostException {
            if (!InetAddress.getByName(str).isSiteLocalAddress()) {
                return str;
            }
            InetAddress B = this.f94794a.B();
            return !B.isSiteLocalAddress() ? B.getHostAddress() : str;
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        static final Properties f94795a;

        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0012 */
        static {
            /*
                java.lang.Class<org.apache.commons.net.ftp.c> r0 = org.apache.commons.net.ftp.c.class
                java.lang.String r1 = "/systemType.properties"
                java.io.InputStream r0 = r0.getResourceAsStream(r1)
                if (r0 == 0) goto L_0x001b
                java.util.Properties r1 = new java.util.Properties
                r1.<init>()
                r1.load(r0)     // Catch:{ IOException -> 0x0012, all -> 0x0016 }
            L_0x0012:
                r0.close()     // Catch:{ IOException -> 0x001c }
                goto L_0x001c
            L_0x0016:
                r1 = move-exception
                r0.close()     // Catch:{ IOException -> 0x001a }
            L_0x001a:
                throw r1
            L_0x001b:
                r1 = 0
            L_0x001c:
                f94795a = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.ftp.c.d.<clinit>():void");
        }

        private d() {
        }
    }

    public c() {
        w1();
        this.X = -1;
        this.f94773k0 = true;
        this.f94775m0 = new org.apache.commons.net.ftp.parser.c();
        this.f94784v0 = null;
        this.f94779q0 = false;
        this.f94780r0 = false;
        this.f94763a0 = new Random();
        this.f94768f0 = null;
    }

    private OutputStream A1(FTPCmd fTPCmd, String str) throws IOException {
        return J1(fTPCmd.getCommand(), str);
    }

    private boolean E2() throws IOException {
        String str;
        String str2;
        if (this.B0 == null) {
            int s02 = s0();
            if (s02 == 530) {
                return false;
            }
            boolean c10 = l.c(s02);
            this.B0 = new HashMap<>();
            if (!c10) {
                return false;
            }
            for (String str3 : x0()) {
                if (str3.startsWith(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
                    int indexOf = str3.indexOf(32, 1);
                    if (indexOf > 0) {
                        str = str3.substring(1, indexOf);
                        str2 = str3.substring(indexOf + 1);
                    } else {
                        str = str3.substring(1);
                        str2 = "";
                    }
                    String upperCase = str.toUpperCase(Locale.ENGLISH);
                    Set set = this.B0.get(upperCase);
                    if (set == null) {
                        set = new HashSet();
                        this.B0.put(upperCase, set);
                    }
                    set.add(str2);
                }
            }
        }
        return true;
    }

    /* JADX INFO: finally extract failed */
    private k I2(f fVar, String str) throws IOException {
        Socket D1 = D1(FTPCmd.LIST, n2(str));
        k kVar = new k(fVar, this.f94784v0);
        if (D1 == null) {
            return kVar;
        }
        try {
            kVar.h(D1.getInputStream(), t0());
            l.b(D1);
            R1();
            return kVar;
        } catch (Throwable th2) {
            l.b(D1);
            throw th2;
        }
    }

    private k J2(String str) throws IOException {
        Socket D1 = D1(FTPCmd.MLSD, str);
        k kVar = new k(h.f(), this.f94784v0);
        if (D1 == null) {
            return kVar;
        }
        try {
            kVar.h(D1.getInputStream(), t0());
            return kVar;
        } finally {
            l.b(D1);
            R1();
        }
    }

    private int c2() {
        int i10;
        int i11 = this.f94764b0;
        if (i11 <= 0 || (i10 = this.f94765c0) < i11) {
            return 0;
        }
        return i10 == i11 ? i10 : this.f94763a0.nextInt((i10 - i11) + 1) + this.f94764b0;
    }

    private InputStream f2(InputStream inputStream) {
        return this.f94776n0 > 0 ? new BufferedInputStream(inputStream, this.f94776n0) : new BufferedInputStream(inputStream);
    }

    private OutputStream g2(OutputStream outputStream) {
        return this.f94776n0 > 0 ? new BufferedOutputStream(outputStream, this.f94776n0) : new BufferedOutputStream(outputStream);
    }

    private InetAddress m2() {
        InetAddress inetAddress = this.f94766d0;
        return inetAddress != null ? inetAddress : x();
    }

    private static Properties q2() {
        return d.f94795a;
    }

    private InetAddress v2() {
        InetAddress inetAddress = this.f94767e0;
        return inetAddress != null ? inetAddress : m2();
    }

    private void w1() {
        this.W = 0;
        this.Z = null;
        this.Y = -1;
        this.f94766d0 = null;
        this.f94767e0 = null;
        this.f94764b0 = 0;
        this.f94765c0 = 0;
        this.f94769g0 = 0;
        this.f94771i0 = 7;
        this.f94770h0 = 4;
        this.f94772j0 = 10;
        this.f94774l0 = 0;
        this.f94781s0 = null;
        this.f94782t0 = null;
        this.f94783u0 = "";
        this.B0 = null;
    }

    private org.apache.commons.net.io.c x1(org.apache.commons.net.io.c cVar) {
        if (cVar == null) {
            return this.f94785w0;
        }
        if (this.f94785w0 == null) {
            return cVar;
        }
        org.apache.commons.net.io.b bVar = new org.apache.commons.net.io.b();
        bVar.e(cVar);
        bVar.e(this.f94785w0);
        return bVar;
    }

    static String y1(String str) {
        String substring = str.substring(4);
        if (!substring.startsWith("\"")) {
            return substring;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        for (int i10 = 1; i10 < substring.length(); i10++) {
            char charAt = substring.charAt(i10);
            if (charAt == '\"') {
                if (z10) {
                    sb2.append(charAt);
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else if (z10) {
                return sb2.toString();
            } else {
                sb2.append(charAt);
            }
        }
        return z10 ? sb2.toString() : substring;
    }

    private boolean z1(FTPCmd fTPCmd, String str, InputStream inputStream) throws IOException {
        return I1(fTPCmd.getCommand(), str, inputStream);
    }

    @Deprecated
    public String A2() throws IOException {
        if (this.f94781s0 == null && l.c(r1())) {
            ArrayList<String> arrayList = this.f94758v;
            this.f94781s0 = arrayList.get(arrayList.size() - 1).substring(4);
        }
        return this.f94781s0;
    }

    public boolean A3(int i10) throws IOException {
        if (!l.c(q1(i10))) {
            return false;
        }
        this.f94771i0 = i10;
        return true;
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public Socket B1(int i10, String str) throws IOException {
        return C1(e.b(i10), str);
    }

    public String B2() throws IOException {
        String property;
        if (this.f94781s0 == null) {
            if (l.c(r1())) {
                ArrayList<String> arrayList = this.f94758v;
                property = arrayList.get(arrayList.size() - 1).substring(4);
            } else {
                property = System.getProperty(D0);
                if (property == null) {
                    throw new IOException("Unable to determine system type - response: " + w0());
                }
            }
            this.f94781s0 = property;
        }
        return this.f94781s0;
    }

    public boolean B3(int i10) throws IOException {
        if (!l.c(L0(i10))) {
            return false;
        }
        this.f94772j0 = i10;
        return true;
    }

    /* access modifiers changed from: protected */
    public Socket C1(String str, String str2) throws IOException {
        Socket socket;
        int i10 = this.W;
        if (i10 != 0 && i10 != 2) {
            return null;
        }
        boolean z10 = B() instanceof Inet6Address;
        boolean z11 = true;
        if (this.W == 0) {
            ServerSocket createServerSocket = this.f95006k.createServerSocket(c2(), 1, m2());
            if (z10) {
                if (!l.c(q0(v2(), createServerSocket.getLocalPort()))) {
                    createServerSocket.close();
                    return null;
                }
            } else if (!l.c(R0(v2(), createServerSocket.getLocalPort()))) {
                createServerSocket.close();
                return null;
            }
            try {
                long j10 = this.f94774l0;
                if (j10 > 0 && !n3(j10)) {
                    return null;
                }
                if (!l.e(d1(str, str2))) {
                    createServerSocket.close();
                    return null;
                }
                int i11 = this.X;
                if (i11 >= 0) {
                    createServerSocket.setSoTimeout(i11);
                }
                socket = createServerSocket.accept();
                int i12 = this.X;
                if (i12 >= 0) {
                    socket.setSoTimeout(i12);
                }
                int i13 = this.f94778p0;
                if (i13 > 0) {
                    socket.setReceiveBufferSize(i13);
                }
                int i14 = this.f94777o0;
                if (i14 > 0) {
                    socket.setSendBufferSize(i14);
                }
                createServerSocket.close();
            } finally {
                createServerSocket.close();
            }
        } else {
            if (!L2() && !z10) {
                z11 = false;
            }
            if (z11 && r0() == 229) {
                E1(this.f94758v.get(0));
            } else if (z10 || Q0() != 227) {
                return null;
            } else {
                F1(this.f94758v.get(0));
            }
            Socket createSocket = this.f95005j.createSocket();
            int i15 = this.f94778p0;
            if (i15 > 0) {
                createSocket.setReceiveBufferSize(i15);
            }
            int i16 = this.f94777o0;
            if (i16 > 0) {
                createSocket.setSendBufferSize(i16);
            }
            if (this.f94768f0 != null) {
                createSocket.bind(new InetSocketAddress(this.f94768f0, 0));
            }
            int i17 = this.X;
            if (i17 >= 0) {
                createSocket.setSoTimeout(i17);
            }
            createSocket.connect(new InetSocketAddress(this.Z, this.Y), this.f95007l);
            long j11 = this.f94774l0;
            if (j11 > 0 && !n3(j11)) {
                createSocket.close();
                return null;
            } else if (!l.e(d1(str, str2))) {
                createSocket.close();
                return null;
            } else {
                socket = createSocket;
            }
        }
        if (!this.f94773k0 || Y(socket)) {
            return socket;
        }
        socket.close();
        throw new IOException("Host attempting data connection " + socket.getInetAddress().getHostAddress() + " is not same as server " + B().getHostAddress());
    }

    public boolean C2(String str) throws IOException {
        if (!E2()) {
            return false;
        }
        return this.B0.containsKey(str.toUpperCase(Locale.ENGLISH));
    }

    public boolean C3(int i10) throws IOException {
        if (!l.c(s1(i10))) {
            return false;
        }
        this.f94769g0 = i10;
        this.f94770h0 = 4;
        return true;
    }

    /* access modifiers changed from: protected */
    public Socket D1(FTPCmd fTPCmd, String str) throws IOException {
        return C1(fTPCmd.getCommand(), str);
    }

    public boolean D2(String str, String str2) throws IOException {
        Set set;
        if (E2() && (set = this.B0.get(str.toUpperCase(Locale.ENGLISH))) != null) {
            return set.contains(str2);
        }
        return false;
    }

    public boolean D3(int i10, int i11) throws IOException {
        if (!l.c(t1(i10, i11))) {
            return false;
        }
        this.f94769g0 = i10;
        this.f94770h0 = i11;
        return true;
    }

    /* access modifiers changed from: protected */
    public void E1(String str) throws MalformedServerReplyException {
        String trim = str.substring(str.indexOf(40) + 1, str.indexOf(41)).trim();
        char charAt = trim.charAt(0);
        char charAt2 = trim.charAt(1);
        char charAt3 = trim.charAt(2);
        char charAt4 = trim.charAt(trim.length() - 1);
        if (charAt == charAt2 && charAt2 == charAt3 && charAt3 == charAt4) {
            try {
                int parseInt = Integer.parseInt(trim.substring(3, trim.length() - 1));
                this.Z = B().getHostAddress();
                this.Y = parseInt;
            } catch (NumberFormatException unused) {
                throw new MalformedServerReplyException("Could not parse extended passive host information.\nServer Reply: " + trim);
            }
        } else {
            throw new MalformedServerReplyException("Could not parse extended passive host information.\nServer Reply: " + trim);
        }
    }

    public void E3(boolean z10) {
        this.f94779q0 = z10;
    }

    /* access modifiers changed from: protected */
    public void F1(String str) throws MalformedServerReplyException {
        Matcher matcher = J0.matcher(str);
        if (matcher.find()) {
            this.Z = matcher.group(1).replace(StringUtil.COMMA, '.');
            try {
                this.Y = Integer.parseInt(matcher.group(3)) | (Integer.parseInt(matcher.group(2)) << 8);
                b bVar = this.f94788z0;
                if (bVar != null) {
                    try {
                        String resolve = bVar.resolve(this.Z);
                        if (!this.Z.equals(resolve)) {
                            p(0, "[Replacing PASV mode reply address " + this.Z + " with " + resolve + "]\n");
                            this.Z = resolve;
                        }
                    } catch (UnknownHostException unused) {
                        throw new MalformedServerReplyException("Could not parse passive host information.\nServer Reply: " + str);
                    }
                }
            } catch (NumberFormatException unused2) {
                throw new MalformedServerReplyException("Could not parse passive port information.\nServer Reply: " + str);
            }
        } else {
            throw new MalformedServerReplyException("Could not parse passive host information.\nServer Reply: " + str);
        }
    }

    public k F2() throws IOException {
        return G2((String) null);
    }

    public boolean F3(String str, String str2) throws IOException {
        return l.c(F0(str, str2));
    }

    /* access modifiers changed from: protected */
    public boolean G1(String str, String str2, OutputStream outputStream) throws IOException {
        Socket C1 = C1(str, str2);
        if (C1 == null) {
            return false;
        }
        InputStream fVar = this.f94769g0 == 0 ? new f(f2(C1.getInputStream())) : f2(C1.getInputStream());
        long j10 = this.f94786x0;
        a aVar = j10 > 0 ? new a(this, j10, this.f94787y0) : null;
        try {
            l.i(fVar, outputStream, e2(), -1, x1(aVar), false);
            return R1();
        } finally {
            l.a(fVar);
            l.b(C1);
            if (aVar != null) {
                aVar.e();
            }
        }
    }

    public k G2(String str) throws IOException {
        return H2((String) null, str);
    }

    public void G3(e eVar) {
        this.f94775m0 = eVar;
    }

    /* access modifiers changed from: protected */
    public InputStream H1(String str, String str2) throws IOException {
        Socket C1 = C1(str, str2);
        if (C1 == null) {
            return null;
        }
        return new org.apache.commons.net.io.h(C1, this.f94769g0 == 0 ? new f(f2(C1.getInputStream())) : C1.getInputStream());
    }

    public k H2(String str, String str2) throws IOException {
        v1(str);
        return I2(this.f94782t0, str2);
    }

    public void H3(String str) throws UnknownHostException {
        this.f94768f0 = InetAddress.getByName(str);
    }

    /* access modifiers changed from: protected */
    public boolean I1(String str, String str2, InputStream inputStream) throws IOException {
        Socket C1 = C1(str, str2);
        if (C1 == null) {
            return false;
        }
        OutputStream kVar = this.f94769g0 == 0 ? new k(g2(C1.getOutputStream())) : g2(C1.getOutputStream());
        long j10 = this.f94786x0;
        a aVar = j10 > 0 ? new a(this, j10, this.f94787y0) : null;
        try {
            l.i(inputStream, kVar, e2(), -1, x1(aVar), false);
            kVar.close();
            C1.close();
            if (aVar != null) {
                aVar.e();
            }
            return R1();
        } catch (IOException e10) {
            l.b(C1);
            if (aVar != null) {
                aVar.e();
            }
            throw e10;
        }
    }

    public void I3(InetAddress inetAddress) {
        this.f94768f0 = inetAddress;
    }

    /* access modifiers changed from: protected */
    public OutputStream J1(String str, String str2) throws IOException {
        Socket C1 = C1(str, str2);
        if (C1 == null) {
            return null;
        }
        return new i(C1, this.f94769g0 == 0 ? new k(g2(C1.getOutputStream())) : C1.getOutputStream());
    }

    @Deprecated
    public void J3(boolean z10) {
        this.f94788z0 = z10 ? new C0606c(this) : null;
    }

    public boolean K1() throws IOException {
        return l.c(i0());
    }

    public boolean K2() {
        return this.f94773k0;
    }

    public void K3(b bVar) {
        this.f94788z0 = bVar;
    }

    public boolean L1(int i10) throws IOException {
        return l.c(k0(i10));
    }

    public boolean L2() {
        return this.f94780r0;
    }

    public void L3(int i10) {
        this.f94778p0 = i10;
    }

    public boolean M1(int i10, int i11) throws IOException {
        return l.c(l0(i10, i11));
    }

    public FTPFile[] M2() throws IOException {
        return N2((String) null);
    }

    public void M3(boolean z10) {
        this.f94773k0 = z10;
    }

    public boolean N1(String str, InputStream inputStream) throws IOException {
        return z1(FTPCmd.APPE, str, inputStream);
    }

    public FTPFile[] N2(String str) throws IOException {
        return Q2(str, i.f94868c);
    }

    public void N3(String str) throws UnknownHostException {
        this.f94767e0 = InetAddress.getByName(str);
    }

    public OutputStream O1(String str) throws IOException {
        return A1(FTPCmd.APPE, str);
    }

    public FTPFile[] O2() throws IOException {
        return P2((String) null);
    }

    public void O3(long j10) {
        if (j10 >= 0) {
            this.f94774l0 = j10;
        }
    }

    public boolean P1() throws IOException {
        return l.c(n0());
    }

    public FTPFile[] P2(String str) throws IOException {
        return H2((String) null, str).a();
    }

    public void P3(int i10) {
        this.f94777o0 = i10;
    }

    public boolean Q1(String str) throws IOException {
        return l.c(o0(str));
    }

    public FTPFile[] Q2(String str, h hVar) throws IOException {
        return H2((String) null, str).b(hVar);
    }

    public void Q3(boolean z10) {
        this.f94780r0 = z10;
    }

    public boolean R1() throws IOException {
        return l.c(u0());
    }

    public String R2() throws IOException {
        if (l.c(y0())) {
            return w0();
        }
        return null;
    }

    public boolean R3(String str, InputStream inputStream) throws IOException {
        return z1(FTPCmd.STOR, str, inputStream);
    }

    public boolean S1(String str) throws IOException {
        return l.c(p0(str));
    }

    public String S2(String str) throws IOException {
        if (l.c(z0(str))) {
            return w0();
        }
        return null;
    }

    public OutputStream S3(String str) throws IOException {
        return A1(FTPCmd.STOR, str);
    }

    public boolean T1(String str, String str2) throws IOException {
        return l.c(d1(str, str2));
    }

    public String[] T2() throws IOException {
        return U2((String) null);
    }

    public boolean T3(InputStream inputStream) throws IOException {
        return z1(FTPCmd.STOU, (String) null, inputStream);
    }

    public String[] U1(String str, String str2) throws IOException {
        if (l.c(d1(str, str2))) {
            return x0();
        }
        return null;
    }

    public String[] U2(String str) throws IOException {
        Socket D1 = D1(FTPCmd.NLST, n2(str));
        if (D1 == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(D1.getInputStream(), t0()));
        ArrayList arrayList = new ArrayList();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            arrayList.add(readLine);
        }
        bufferedReader.close();
        D1.close();
        if (R1()) {
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        return null;
    }

    public boolean U3(String str, InputStream inputStream) throws IOException {
        return z1(FTPCmd.STOU, str, inputStream);
    }

    public void V1() {
        this.W = 0;
        this.Z = null;
        this.Y = -1;
    }

    public boolean V2(String str, String str2) throws IOException {
        u1(str);
        if (l.c(this.f94757u)) {
            return true;
        }
        if (!l.d(this.f94757u)) {
            return false;
        }
        return l.c(P0(str2));
    }

    public OutputStream V3() throws IOException {
        return A1(FTPCmd.STOU, (String) null);
    }

    public void W1() {
        this.W = 2;
        this.Z = null;
        this.Y = -1;
    }

    public boolean W2(String str, String str2, String str3) throws IOException {
        u1(str);
        if (l.c(this.f94757u)) {
            return true;
        }
        if (!l.d(this.f94757u)) {
            return false;
        }
        P0(str2);
        if (l.c(this.f94757u)) {
            return true;
        }
        if (!l.d(this.f94757u)) {
            return false;
        }
        return l.c(j0(str3));
    }

    public OutputStream W3(String str) throws IOException {
        return A1(FTPCmd.STOU, str);
    }

    public boolean X1(InetAddress inetAddress, int i10) throws IOException {
        if (!l.c(R0(inetAddress, i10))) {
            return false;
        }
        this.W = 1;
        this.Z = null;
        this.Y = -1;
        return true;
    }

    public boolean X2() throws IOException {
        return l.c(T0());
    }

    public boolean X3(String str) throws IOException {
        return l.c(k1(str));
    }

    public boolean Y1() throws IOException {
        if (Q0() != 227) {
            return false;
        }
        this.W = 3;
        F1(this.f94758v.get(0));
        return true;
    }

    public boolean Y2(String str) throws IOException {
        return l.c(G0(str));
    }

    public String Z1(String str) throws IOException {
        String[] a22 = a2(str);
        if (a22 != null) {
            return a22[0];
        }
        return null;
    }

    public FTPFile Z2(String str) throws IOException {
        if (!l.c(E0(str))) {
            return null;
        }
        String substring = x0()[0].substring(4);
        FTPFile fTPFile = new FTPFile();
        fTPFile.setName(str);
        fTPFile.setRawListing(substring);
        fTPFile.setTimestamp(h.h(substring));
        return fTPFile;
    }

    public String[] a2(String str) throws IOException {
        Set set;
        if (E2() && (set = this.B0.get(str.toUpperCase(Locale.ENGLISH))) != null) {
            return (String[]) set.toArray(new String[set.size()]);
        }
        return null;
    }

    public FTPFile[] a3() throws IOException {
        return b3((String) null);
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        h0((Reader) null);
    }

    public boolean b2() throws IOException {
        return l.c(s0());
    }

    public FTPFile[] b3(String str) throws IOException {
        return J2(str).a();
    }

    public FTPFile[] c3(String str, h hVar) throws IOException {
        return J2(str).b(hVar);
    }

    public void d(d dVar) {
        this.f94784v0 = dVar;
    }

    public boolean d2() {
        return this.A0;
    }

    public FTPFile d3(String str) throws IOException {
        if (!l.c(f1(FTPCmd.MLST, str))) {
            return null;
        }
        String str2 = x0()[1];
        if (str2.length() >= 3 && str2.charAt(0) == ' ') {
            return h.g(str2.substring(1));
        }
        throw new MalformedServerReplyException("Invalid server reply (MLST): '" + str2 + "'");
    }

    public int e2() {
        return this.f94776n0;
    }

    public String e3() throws IOException {
        if (S0() != 257) {
            return null;
        }
        ArrayList<String> arrayList = this.f94758v;
        return y1(arrayList.get(arrayList.size() - 1));
    }

    public boolean f3() throws IOException {
        U0();
        if (!l.c(this.f94757u) && (!l.e(this.f94757u) || !l.c(u0()))) {
            return false;
        }
        w1();
        return true;
    }

    public boolean g3(String str) throws IOException {
        int i10 = this.W;
        if (i10 == 1 || i10 == 3) {
            return l.e(m0(str));
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void h0(Reader reader) throws IOException {
        super.h0(reader);
        w1();
        if (this.A0) {
            ArrayList arrayList = new ArrayList(this.f94758v);
            int i10 = this.f94757u;
            if (C2("UTF8") || C2("UTF-8")) {
                g1("UTF-8");
                this.C = new org.apache.commons.net.io.a(new InputStreamReader(this.f95003h, t0()));
                this.D = new BufferedWriter(new OutputStreamWriter(this.f95004i, t0()));
            }
            this.f94758v.clear();
            this.f94758v.addAll(arrayList);
            this.f94757u = i10;
            this.f94759w = true;
        }
    }

    public int h2() {
        return this.f94787y0;
    }

    public boolean h3(String str) throws IOException {
        int i10 = this.W;
        if (i10 == 1 || i10 == 3) {
            return l.e(W0(str));
        }
        return false;
    }

    public long i2() {
        return this.f94786x0 / 1000;
    }

    public boolean i3(String str) throws IOException {
        int i10 = this.W;
        if (i10 == 1 || i10 == 3) {
            return l.e(n1(str));
        }
        return false;
    }

    public org.apache.commons.net.io.c j2() {
        return this.f94785w0;
    }

    public boolean j3() throws IOException {
        int i10 = this.W;
        if (i10 == 1 || i10 == 3) {
            return l.e(o1());
        }
        return false;
    }

    public int k2() {
        return this.W;
    }

    public boolean k3(String str) throws IOException {
        int i10 = this.W;
        if (i10 == 1 || i10 == 3) {
            return l.e(p1(str));
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public f l2() {
        return this.f94782t0;
    }

    public boolean l3(String str) throws IOException {
        return l.c(X0(str));
    }

    public boolean m3(String str, String str2) throws IOException {
        if (!l.d(Y0(str))) {
            return false;
        }
        return l.c(Z0(str2));
    }

    public void n() throws IOException {
        super.n();
        w1();
    }

    /* access modifiers changed from: protected */
    public String n2(String str) {
        if (!o2()) {
            return str;
        }
        if (str == null) {
            return "-a";
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 3);
        sb2.append("-a ");
        sb2.append(str);
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public boolean n3(long j10) throws IOException {
        this.f94774l0 = 0;
        return l.d(V0(Long.toString(j10)));
    }

    public boolean o2() {
        return this.f94779q0;
    }

    public boolean o3(String str, OutputStream outputStream) throws IOException {
        return G1(FTPCmd.RETR.getCommand(), str, outputStream);
    }

    public String p2(String str) throws IOException {
        if (l.c(E0(str))) {
            return x0()[0].substring(4);
        }
        return null;
    }

    public InputStream p3(String str) throws IOException {
        return H1(FTPCmd.RETR.getCommand(), str);
    }

    public boolean q3() throws IOException {
        return l.c(O0());
    }

    public String r2() {
        return this.Z;
    }

    public boolean r3(String str) throws IOException {
        return l.c(j1(str));
    }

    public InetAddress s2() {
        return this.f94768f0;
    }

    public void s3(String str) throws UnknownHostException {
        this.f94766d0 = InetAddress.getByName(str);
    }

    public int t2() {
        return this.Y;
    }

    public void t3(int i10, int i11) {
        this.f94764b0 = i10;
        this.f94765c0 = i11;
    }

    public int u2() {
        return this.f94778p0;
    }

    public void u3(boolean z10) {
        this.A0 = z10;
    }

    /* access modifiers changed from: package-private */
    public void v1(String str) throws IOException {
        f a10;
        String property;
        if (this.f94782t0 == null || (str != null && !this.f94783u0.equals(str))) {
            if (str != null) {
                a10 = this.f94775m0.b(str);
            } else {
                d dVar = this.f94784v0;
                if (dVar == null || dVar.e().length() <= 0) {
                    str = System.getProperty(C0);
                    if (str == null) {
                        str = B2();
                        Properties q22 = q2();
                        if (!(q22 == null || (property = q22.getProperty(str)) == null)) {
                            str = property;
                        }
                    }
                    a10 = this.f94784v0 != null ? this.f94775m0.a(new d(str, this.f94784v0)) : this.f94775m0.b(str);
                } else {
                    this.f94782t0 = this.f94775m0.a(this.f94784v0);
                    str = this.f94784v0.e();
                    this.f94783u0 = str;
                }
            }
            this.f94782t0 = a10;
            this.f94783u0 = str;
        }
    }

    public void v3(int i10) {
        this.f94776n0 = i10;
    }

    public long w2() {
        return this.f94774l0;
    }

    public void w3(int i10) {
        this.f94787y0 = i10;
    }

    public int x2() {
        return this.f94777o0;
    }

    public void x3(long j10) {
        this.f94786x0 = j10 * 1000;
    }

    public String y2() throws IOException {
        if (l.c(l1())) {
            return w0();
        }
        return null;
    }

    public void y3(org.apache.commons.net.io.c cVar) {
        this.f94785w0 = cVar;
    }

    public String z2(String str) throws IOException {
        if (l.c(m1(str))) {
            return w0();
        }
        return null;
    }

    public void z3(int i10) {
        this.X = i10;
    }
}
