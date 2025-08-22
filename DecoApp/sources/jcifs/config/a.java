package jcifs.config;

import androidx.lifecycle.CoroutineLiveDataKt;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TimeZone;
import jcifs.CIFSException;
import jcifs.DialectVersion;
import jcifs.ResolverType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import tl.v;

public class a implements g {
    private static final Logger C0 = LoggerFactory.getLogger((Class<?>) c.class);
    private static final Map<String, Integer> D0;
    protected int A;
    private boolean A0;
    protected int B;
    private byte[] B0;
    protected boolean C;
    protected int D;
    protected int E;
    protected int F;
    protected int G;
    protected boolean H;
    protected InetAddress I;
    protected int J;
    protected int K;
    protected int L;
    protected int M;
    protected int N;
    protected String O;
    protected String P;
    protected int Q;
    protected boolean R;
    protected long S;
    protected boolean T;
    protected boolean U;
    protected String V;
    protected String W;
    protected String X;
    protected String Y;
    protected String Z;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Integer> f90607a;

    /* renamed from: a0  reason: collision with root package name */
    protected int f90608a0;

    /* renamed from: b  reason: collision with root package name */
    protected int f90609b;

    /* renamed from: b0  reason: collision with root package name */
    protected int f90610b0;

    /* renamed from: c  reason: collision with root package name */
    protected TimeZone f90611c;

    /* renamed from: c0  reason: collision with root package name */
    protected int f90612c0;

    /* renamed from: d  reason: collision with root package name */
    protected SecureRandom f90613d;

    /* renamed from: d0  reason: collision with root package name */
    protected int f90614d0;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f90615e;

    /* renamed from: e0  reason: collision with root package name */
    protected int f90616e0;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f90617f;

    /* renamed from: f0  reason: collision with root package name */
    protected int f90618f0;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f90619g;

    /* renamed from: g0  reason: collision with root package name */
    protected String f90620g0;

    /* renamed from: h  reason: collision with root package name */
    protected boolean f90621h;

    /* renamed from: h0  reason: collision with root package name */
    protected int f90622h0;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f90623i;

    /* renamed from: i0  reason: collision with root package name */
    protected InetAddress f90624i0;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f90625j;

    /* renamed from: j0  reason: collision with root package name */
    protected String f90626j0;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f90627k;

    /* renamed from: k0  reason: collision with root package name */
    protected InetAddress[] f90628k0;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f90629l;

    /* renamed from: l0  reason: collision with root package name */
    protected InetAddress f90630l0;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f90631m;

    /* renamed from: m0  reason: collision with root package name */
    protected List<ResolverType> f90632m0;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f90633n;

    /* renamed from: n0  reason: collision with root package name */
    protected int f90634n0;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f90635o;

    /* renamed from: o0  reason: collision with root package name */
    protected int f90636o0;

    /* renamed from: p  reason: collision with root package name */
    protected boolean f90637p;

    /* renamed from: p0  reason: collision with root package name */
    protected int f90638p0;

    /* renamed from: q  reason: collision with root package name */
    protected boolean f90639q;

    /* renamed from: q0  reason: collision with root package name */
    protected int f90640q0;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f90641r;

    /* renamed from: r0  reason: collision with root package name */
    protected int f90642r0;

    /* renamed from: s  reason: collision with root package name */
    protected int f90643s;

    /* renamed from: s0  reason: collision with root package name */
    protected long f90644s0;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f90645t;

    /* renamed from: t0  reason: collision with root package name */
    protected boolean f90646t0;

    /* renamed from: u  reason: collision with root package name */
    protected boolean f90647u;

    /* renamed from: u0  reason: collision with root package name */
    protected int f90648u0;

    /* renamed from: v  reason: collision with root package name */
    protected boolean f90649v;

    /* renamed from: v0  reason: collision with root package name */
    protected boolean f90650v0;

    /* renamed from: w  reason: collision with root package name */
    protected boolean f90651w;

    /* renamed from: w0  reason: collision with root package name */
    protected boolean f90652w0;

    /* renamed from: x  reason: collision with root package name */
    protected boolean f90653x;

    /* renamed from: x0  reason: collision with root package name */
    protected Set<String> f90654x0;

    /* renamed from: y  reason: collision with root package name */
    protected String f90655y;

    /* renamed from: y0  reason: collision with root package name */
    protected DialectVersion f90656y0;

    /* renamed from: z  reason: collision with root package name */
    protected int f90657z;

    /* renamed from: z0  reason: collision with root package name */
    protected DialectVersion f90658z0;

    static {
        HashMap hashMap = new HashMap();
        D0 = hashMap;
        hashMap.put("TreeConnectAndX.QueryInformation", 0);
    }

    protected a() throws CIFSException {
        this(false);
    }

    public a(boolean z10) throws CIFSException {
        this.f90607a = new HashMap();
        this.f90609b = -1;
        this.f90615e = true;
        this.f90617f = true;
        this.f90619g = false;
        this.f90621h = false;
        this.f90623i = false;
        this.f90625j = true;
        this.f90627k = false;
        this.f90629l = true;
        this.f90631m = true;
        this.f90633n = false;
        this.f90635o = false;
        this.f90637p = false;
        this.f90639q = true;
        this.f90641r = true;
        this.f90643s = 3;
        this.f90645t = true;
        this.f90647u = false;
        this.f90649v = false;
        this.f90651w = true;
        this.f90653x = true;
        this.f90655y = v.Bc;
        this.f90657z = 0;
        this.A = 0;
        this.B = 250;
        this.C = false;
        this.D = 30000;
        this.E = 35000;
        this.F = 35000;
        this.G = 35000;
        this.H = false;
        this.J = 0;
        this.K = 10;
        this.L = 65535;
        this.M = 65535;
        this.N = 1024;
        this.P = "jCIFS";
        this.Q = 1;
        this.R = false;
        this.S = 300;
        this.T = false;
        this.f90608a0 = 36000;
        this.f90610b0 = 5000;
        this.f90612c0 = 576;
        this.f90614d0 = 576;
        this.f90616e0 = 2;
        this.f90618f0 = 3000;
        this.f90622h0 = 0;
        this.f90628k0 = new InetAddress[0];
        this.f90634n0 = 65536;
        this.f90636o0 = 65023;
        this.f90638p0 = 16;
        this.f90640q0 = 65535;
        this.f90642r0 = 200;
        this.f90644s0 = CoroutineLiveDataKt.f11872a;
        this.f90646t0 = false;
        this.f90648u0 = 2;
        this.A0 = true;
        if (z10) {
            c();
        }
    }

    public byte[] A() {
        return this.B0;
    }

    public String A0() {
        return this.P;
    }

    public boolean B() {
        return this.T;
    }

    public int B0() {
        return this.f90616e0;
    }

    public boolean C() {
        return this.f90633n;
    }

    public String D() {
        return this.f90655y;
    }

    public boolean E() {
        return this.f90652w0;
    }

    public String F() {
        return this.f90626j0;
    }

    public boolean G() {
        return this.f90619g;
    }

    public String H() {
        return this.Z;
    }

    public int I() {
        return this.f90622h0;
    }

    public boolean J() {
        return this.f90615e;
    }

    public long K() {
        return this.S;
    }

    public long L() {
        return this.f90644s0;
    }

    public String M() {
        return this.O;
    }

    public InetAddress N() {
        return this.f90624i0;
    }

    public InetAddress O() {
        return this.f90630l0;
    }

    public boolean P() {
        return this.A0;
    }

    public String Q() {
        return this.f90620g0;
    }

    public String R() {
        return this.Y;
    }

    public boolean S(String str) {
        Set<String> set = this.f90654x0;
        if (set == null) {
            return true;
        }
        return !set.contains(str);
    }

    public int T() {
        return this.f90614d0;
    }

    public boolean U() {
        return this.f90646t0;
    }

    public List<ResolverType> V() {
        return this.f90632m0;
    }

    public boolean W() {
        return this.f90635o;
    }

    @Deprecated
    public int X() {
        return this.M;
    }

    public int Y() {
        return this.f90642r0;
    }

    public int Z() {
        return this.f90608a0;
    }

    public int a() {
        return this.f90609b;
    }

    public int a0() {
        return this.f90638p0;
    }

    /* access modifiers changed from: protected */
    public Integer b(String str) {
        return null;
    }

    public InetAddress[] b0() {
        return this.f90628k0;
    }

    /* access modifiers changed from: protected */
    public void c() throws CIFSException {
        try {
            "".getBytes(v.Bc);
            this.f90609b = (int) (Math.random() * 65536.0d);
            this.f90611c = TimeZone.getDefault();
            SecureRandom secureRandom = new SecureRandom();
            this.f90613d = secureRandom;
            if (this.B0 == null) {
                byte[] bArr = new byte[32];
                secureRandom.nextBytes(bArr);
                this.B0 = bArr;
            }
            if (this.O == null) {
                this.O = System.getProperty("os.name");
            }
            int i10 = 32768;
            int i11 = 16384;
            int i12 = 4;
            if (this.f90657z == 0) {
                this.f90657z = (this.f90631m ? 2048 : 0) | 3 | (this.f90621h ? 4 : 0) | (this.f90629l ? 16384 : 0) | ((this.f90617f || this.f90619g) ? 32768 : 0);
            }
            if (this.A == 0) {
                int i13 = (this.f90639q ? 16 : 0) | (this.f90629l ? 64 : 0) | (this.f90631m ? Integer.MIN_VALUE : 0);
                boolean z10 = this.f90641r;
                if (!z10) {
                    i11 = 0;
                }
                int i14 = i13 | i11;
                if (!z10) {
                    i10 = 0;
                }
                int i15 = i14 | i10;
                if (!this.f90617f) {
                    i12 = 0;
                }
                this.A = i15 | i12;
            }
            if (this.f90630l0 == null) {
                try {
                    this.f90630l0 = InetAddress.getByName("255.255.255.255");
                } catch (UnknownHostException e10) {
                    C0.debug("Failed to get broadcast address", (Throwable) e10);
                }
            }
            if (this.f90632m0 == null) {
                g((String) null);
            }
            if (this.f90656y0 == null || this.f90658z0 == null) {
                f((DialectVersion) null, (DialectVersion) null);
            }
            if (this.f90654x0 == null) {
                this.f90654x0 = new HashSet(Arrays.asList(new String[]{"Smb2SessionSetupRequest", "Smb2TreeConnectRequest"}));
            }
        } catch (UnsupportedEncodingException unused) {
            throw new CIFSException("The default OEM encoding Cp850 does not appear to be supported by this JRE.");
        }
    }

    public int c0() {
        return this.f90610b0;
    }

    /* access modifiers changed from: protected */
    public void d(String str) {
        if (str != null) {
            HashSet hashSet = new HashSet();
            StringTokenizer stringTokenizer = new StringTokenizer(str, AppInfo.f17638o);
            while (stringTokenizer.hasMoreTokens()) {
                hashSet.add(stringTokenizer.nextToken().trim());
            }
            this.f90654x0 = hashSet;
        }
    }

    public int d0() {
        return this.D;
    }

    /* access modifiers changed from: protected */
    public void e(String str, String str2) {
        DialectVersion dialectVersion = null;
        DialectVersion valueOf = (str == null || str.isEmpty()) ? null : DialectVersion.valueOf(str);
        if (str2 != null && !str2.isEmpty()) {
            dialectVersion = DialectVersion.valueOf(str2);
        }
        f(valueOf, dialectVersion);
    }

    public int e0() {
        return this.f90618f0;
    }

    /* access modifiers changed from: protected */
    public void f(DialectVersion dialectVersion, DialectVersion dialectVersion2) {
        if (dialectVersion == null) {
            dialectVersion = DialectVersion.SMB1;
        }
        this.f90656y0 = dialectVersion;
        if (dialectVersion2 == null) {
            dialectVersion2 = DialectVersion.SMB210;
        }
        this.f90658z0 = dialectVersion2;
    }

    public int f0() {
        return this.K;
    }

    /* access modifiers changed from: protected */
    public void g(String str) {
        List<ResolverType> list;
        ResolverType resolverType;
        List<ResolverType> list2;
        ResolverType resolverType2;
        this.f90632m0 = new ArrayList();
        if (str == null || str.length() == 0) {
            if (this.f90628k0.length == 0) {
                this.f90632m0.add(ResolverType.RESOLVER_LMHOSTS);
                list = this.f90632m0;
                resolverType = ResolverType.RESOLVER_DNS;
            } else {
                this.f90632m0.add(ResolverType.RESOLVER_LMHOSTS);
                this.f90632m0.add(ResolverType.RESOLVER_DNS);
                list = this.f90632m0;
                resolverType = ResolverType.RESOLVER_WINS;
            }
            list.add(resolverType);
            this.f90632m0.add(ResolverType.RESOLVER_BCAST);
            return;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, AppInfo.f17638o);
        while (stringTokenizer.hasMoreTokens()) {
            String trim = stringTokenizer.nextToken().trim();
            if (trim.equalsIgnoreCase("LMHOSTS")) {
                list2 = this.f90632m0;
                resolverType2 = ResolverType.RESOLVER_LMHOSTS;
            } else if (trim.equalsIgnoreCase("WINS")) {
                if (this.f90628k0.length == 0) {
                    C0.error("UniAddress resolveOrder specifies WINS however  WINS server has not been configured");
                } else {
                    list2 = this.f90632m0;
                    resolverType2 = ResolverType.RESOLVER_WINS;
                }
            } else if (trim.equalsIgnoreCase("BCAST")) {
                list2 = this.f90632m0;
                resolverType2 = ResolverType.RESOLVER_BCAST;
            } else if (trim.equalsIgnoreCase("DNS")) {
                list2 = this.f90632m0;
                resolverType2 = ResolverType.RESOLVER_DNS;
            } else {
                Logger logger = C0;
                logger.error("unknown resolver method: " + trim);
            }
            list2.add(resolverType2);
        }
    }

    public int g0() {
        return this.F;
    }

    public int getReceiveBufferSize() {
        return this.M;
    }

    public int getSendBufferSize() {
        return this.L;
    }

    public int getSessionTimeout() {
        return this.G;
    }

    public int getSoTimeout() {
        return this.E;
    }

    public boolean h0() {
        return this.f90651w;
    }

    public boolean i() {
        return this.f90623i;
    }

    public boolean i0() {
        return this.f90649v;
    }

    public boolean j0() {
        return this.f90637p;
    }

    public int k() {
        return this.A;
    }

    public boolean k0() {
        return this.f90645t;
    }

    public boolean l() {
        return this.f90621h;
    }

    public String l0() {
        return this.W;
    }

    public boolean m0() {
        return this.U;
    }

    public int n() {
        return this.f90636o0;
    }

    public String n0() {
        return this.X;
    }

    public boolean o() {
        return this.f90653x;
    }

    public boolean o0() {
        return this.f90617f;
    }

    public DialectVersion p() {
        return this.f90656y0;
    }

    public DialectVersion p0() {
        return this.f90658z0;
    }

    public int q() {
        return this.B;
    }

    public int q0() {
        return this.f90657z;
    }

    public int r() {
        return this.N;
    }

    public boolean r0() {
        return this.R;
    }

    public int s() {
        return this.J;
    }

    public boolean s0() {
        return this.f90625j;
    }

    public boolean t() {
        return this.f90650v0;
    }

    public SecureRandom t0() {
        return this.f90613d;
    }

    public int u() {
        return this.f90634n0;
    }

    public int u0() {
        return this.f90643s;
    }

    public boolean v() {
        return this.f90627k;
    }

    public int v0() {
        return this.f90640q0;
    }

    public InetAddress w() {
        return this.I;
    }

    public int w0(String str) {
        Integer num = this.f90607a.get(str);
        if (num != null) {
            return num.intValue();
        }
        Integer b10 = b(str);
        if (b10 != null) {
            this.f90607a.put(str, b10);
            return b10.intValue();
        }
        Integer num2 = D0.get(str);
        if (num2 != null) {
            return num2.intValue();
        }
        return 1;
    }

    public boolean x() {
        return this.f90647u;
    }

    public String x0() {
        return this.V;
    }

    public TimeZone y() {
        return this.f90611c;
    }

    public int y0() {
        return this.f90612c0;
    }

    public int z() {
        return this.f90648u0;
    }

    public int z0() {
        return this.Q;
    }
}
