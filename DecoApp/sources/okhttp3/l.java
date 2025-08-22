package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.c;

public final class l {

    /* renamed from: e  reason: collision with root package name */
    private static final i[] f94082e;

    /* renamed from: f  reason: collision with root package name */
    private static final i[] f94083f;

    /* renamed from: g  reason: collision with root package name */
    public static final l f94084g;

    /* renamed from: h  reason: collision with root package name */
    public static final l f94085h;

    /* renamed from: i  reason: collision with root package name */
    public static final l f94086i;

    /* renamed from: j  reason: collision with root package name */
    public static final l f94087j = new a(false).c();

    /* renamed from: a  reason: collision with root package name */
    final boolean f94088a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f94089b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    final String[] f94090c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final String[] f94091d;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f94092a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String[] f94093b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        String[] f94094c;

        /* renamed from: d  reason: collision with root package name */
        boolean f94095d;

        public a(l lVar) {
            this.f94092a = lVar.f94088a;
            this.f94093b = lVar.f94090c;
            this.f94094c = lVar.f94091d;
            this.f94095d = lVar.f94089b;
        }

        a(boolean z10) {
            this.f94092a = z10;
        }

        public a a() {
            if (this.f94092a) {
                this.f94093b = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a b() {
            if (this.f94092a) {
                this.f94094c = null;
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public l c() {
            return new l(this);
        }

        public a d(String... strArr) {
            if (!this.f94092a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f94093b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        public a e(i... iVarArr) {
            if (this.f94092a) {
                String[] strArr = new String[iVarArr.length];
                for (int i10 = 0; i10 < iVarArr.length; i10++) {
                    strArr[i10] = iVarArr[i10].f93479a;
                }
                return d(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a f(boolean z10) {
            if (this.f94092a) {
                this.f94095d = z10;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public a g(String... strArr) {
            if (!this.f94092a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f94094c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        public a h(TlsVersion... tlsVersionArr) {
            if (this.f94092a) {
                String[] strArr = new String[tlsVersionArr.length];
                for (int i10 = 0; i10 < tlsVersionArr.length; i10++) {
                    strArr[i10] = tlsVersionArr[i10].javaName;
                }
                return g(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
    }

    static {
        i iVar = i.f93450n1;
        i iVar2 = i.f93453o1;
        i iVar3 = i.f93456p1;
        i iVar4 = i.f93459q1;
        i iVar5 = i.f93462r1;
        i iVar6 = i.Z0;
        i iVar7 = i.f93420d1;
        i iVar8 = i.f93411a1;
        i iVar9 = i.f93423e1;
        i iVar10 = i.f93441k1;
        i iVar11 = i.f93438j1;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10, iVar11};
        f94082e = iVarArr;
        i[] iVarArr2 = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10, iVar11, i.K0, i.L0, i.f93434i0, i.f93437j0, i.G, i.K, i.f93439k};
        f94083f = iVarArr2;
        a e10 = new a(true).e(iVarArr);
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        f94084g = e10.h(tlsVersion, tlsVersion2).f(true).c();
        a e11 = new a(true).e(iVarArr2);
        TlsVersion tlsVersion3 = TlsVersion.TLS_1_0;
        f94085h = e11.h(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, tlsVersion3).f(true).c();
        f94086i = new a(true).e(iVarArr2).h(tlsVersion3).f(true).c();
    }

    l(a aVar) {
        this.f94088a = aVar.f94092a;
        this.f94090c = aVar.f94093b;
        this.f94091d = aVar.f94094c;
        this.f94089b = aVar.f94095d;
    }

    private l e(SSLSocket sSLSocket, boolean z10) {
        String[] A = this.f94090c != null ? c.A(i.f93412b, sSLSocket.getEnabledCipherSuites(), this.f94090c) : sSLSocket.getEnabledCipherSuites();
        String[] A2 = this.f94091d != null ? c.A(c.f93498q, sSLSocket.getEnabledProtocols(), this.f94091d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int x10 = c.x(i.f93412b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z10 && x10 != -1) {
            A = c.j(A, supportedCipherSuites[x10]);
        }
        return new a(this).d(A).g(A2).c();
    }

    /* access modifiers changed from: package-private */
    public void a(SSLSocket sSLSocket, boolean z10) {
        l e10 = e(sSLSocket, z10);
        String[] strArr = e10.f94091d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = e10.f94090c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    @Nullable
    public List<i> b() {
        String[] strArr = this.f94090c;
        if (strArr != null) {
            return i.b(strArr);
        }
        return null;
    }

    public boolean c(SSLSocket sSLSocket) {
        if (!this.f94088a) {
            return false;
        }
        String[] strArr = this.f94091d;
        if (strArr != null && !c.C(c.f93498q, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f94090c;
        return strArr2 == null || c.C(i.f93412b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean d() {
        return this.f94088a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        l lVar = (l) obj;
        boolean z10 = this.f94088a;
        if (z10 != lVar.f94088a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f94090c, lVar.f94090c) && Arrays.equals(this.f94091d, lVar.f94091d) && this.f94089b == lVar.f94089b);
    }

    public boolean f() {
        return this.f94089b;
    }

    @Nullable
    public List<TlsVersion> g() {
        String[] strArr = this.f94091d;
        if (strArr != null) {
            return TlsVersion.forJavaNames(strArr);
        }
        return null;
    }

    public int hashCode() {
        if (this.f94088a) {
            return ((((527 + Arrays.hashCode(this.f94090c)) * 31) + Arrays.hashCode(this.f94091d)) * 31) + (this.f94089b ^ true ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f94088a) {
            return "ConnectionSpec()";
        }
        String str = "[all enabled]";
        String obj = this.f94090c != null ? b().toString() : str;
        if (this.f94091d != null) {
            str = g().toString();
        }
        return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + str + ", supportsTlsExtensions=" + this.f94089b + ")";
    }
}
