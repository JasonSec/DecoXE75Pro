package okhttp3;

import androidx.webkit.ProxyConfig;
import com.alibaba.android.arouter.utils.b;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import kotlin.text.y;
import okhttp3.internal.c;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.slf4j.Marker;

public final class v {

    /* renamed from: j  reason: collision with root package name */
    private static final char[] f94150j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: k  reason: collision with root package name */
    static final String f94151k = " \"':;<=>@[]^`{}|/\\?#";

    /* renamed from: l  reason: collision with root package name */
    static final String f94152l = " \"':;<=>@[]^`{}|/\\?#";

    /* renamed from: m  reason: collision with root package name */
    static final String f94153m = " \"<>^`{}|/\\?#";

    /* renamed from: n  reason: collision with root package name */
    static final String f94154n = "[]";

    /* renamed from: o  reason: collision with root package name */
    static final String f94155o = " \"'<>#";

    /* renamed from: p  reason: collision with root package name */
    static final String f94156p = " \"'<>#&=";

    /* renamed from: q  reason: collision with root package name */
    static final String f94157q = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    /* renamed from: r  reason: collision with root package name */
    static final String f94158r = "\\^`{|}";

    /* renamed from: s  reason: collision with root package name */
    static final String f94159s = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    /* renamed from: t  reason: collision with root package name */
    static final String f94160t = "";

    /* renamed from: u  reason: collision with root package name */
    static final String f94161u = " \"#<>\\^`{|}";

    /* renamed from: a  reason: collision with root package name */
    final String f94162a;

    /* renamed from: b  reason: collision with root package name */
    private final String f94163b;

    /* renamed from: c  reason: collision with root package name */
    private final String f94164c;

    /* renamed from: d  reason: collision with root package name */
    final String f94165d;

    /* renamed from: e  reason: collision with root package name */
    final int f94166e;

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f94167f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f94168g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final String f94169h;

    /* renamed from: i  reason: collision with root package name */
    private final String f94170i;

    public static final class a {

        /* renamed from: i  reason: collision with root package name */
        static final String f94171i = "Invalid URL host";
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        String f94172a;

        /* renamed from: b  reason: collision with root package name */
        String f94173b = "";

        /* renamed from: c  reason: collision with root package name */
        String f94174c = "";
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        String f94175d;

        /* renamed from: e  reason: collision with root package name */
        int f94176e = -1;

        /* renamed from: f  reason: collision with root package name */
        final List<String> f94177f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        List<String> f94178g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        String f94179h;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f94177f = arrayList;
            arrayList.add("");
        }

        private void C(String str) {
            for (int size = this.f94178g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.f94178g.get(size))) {
                    this.f94178g.remove(size + 1);
                    this.f94178g.remove(size);
                    if (this.f94178g.isEmpty()) {
                        this.f94178g = null;
                        return;
                    }
                }
            }
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0044 A[SYNTHETIC] */
        private void G(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L_0x0003
                return
            L_0x0003:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L_0x001e
                r1 = 92
                if (r0 != r1) goto L_0x0013
                goto L_0x001e
            L_0x0013:
                java.util.List<java.lang.String> r0 = r10.f94177f
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
                goto L_0x0029
            L_0x001e:
                java.util.List<java.lang.String> r0 = r10.f94177f
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.f94177f
                r0.add(r2)
                goto L_0x0041
            L_0x0029:
                r6 = r12
                if (r6 >= r13) goto L_0x0044
                java.lang.String r12 = "/\\"
                int r12 = okhttp3.internal.c.p(r11, r6, r13, r12)
                if (r12 >= r13) goto L_0x0036
                r0 = r3
                goto L_0x0037
            L_0x0036:
                r0 = 0
            L_0x0037:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.z(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L_0x0029
            L_0x0041:
                int r12 = r12 + 1
                goto L_0x0029
            L_0x0044:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.v.a.G(java.lang.String, int, int):void");
        }

        private static int I(String str, int i10, int i11) {
            if (i11 - i10 < 2) {
                return -1;
            }
            char charAt = str.charAt(i10);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i10++;
                    if (i10 >= i11) {
                        break;
                    }
                    char charAt2 = str.charAt(i10);
                    if ((charAt2 < 'a' || charAt2 > 'z') && ((charAt2 < 'A' || charAt2 > 'Z') && !((charAt2 >= '0' && charAt2 <= '9') || charAt2 == '+' || charAt2 == '-' || charAt2 == '.'))) {
                        if (charAt2 == ':') {
                            return i10;
                        }
                    }
                }
            }
            return -1;
        }

        private static int N(String str, int i10, int i11) {
            int i12 = 0;
            while (i10 < i11) {
                char charAt = str.charAt(i10);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i12++;
                i10++;
            }
            return i12;
        }

        private a f(String str, boolean z10) {
            int i10 = 0;
            do {
                int p10 = c.p(str, i10, str.length(), "/\\");
                z(str, i10, p10, p10 < str.length(), z10);
                i10 = p10 + 1;
            } while (i10 <= str.length());
            return this;
        }

        private static String i(String str, int i10, int i11) {
            return c.d(v.z(str, i10, i11, false));
        }

        private boolean r(String str) {
            return str.equals(b.f17338h) || str.equalsIgnoreCase("%2e");
        }

        private boolean s(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private static int u(String str, int i10, int i11) {
            try {
                int parseInt = Integer.parseInt(v.a(str, i10, i11, "", false, false, false, true, (Charset) null));
                if (parseInt <= 0 || parseInt > 65535) {
                    return -1;
                }
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }

        private void w() {
            List<String> list = this.f94177f;
            if (!list.remove(list.size() - 1).isEmpty() || this.f94177f.isEmpty()) {
                this.f94177f.add("");
                return;
            }
            List<String> list2 = this.f94177f;
            list2.set(list2.size() - 1, "");
        }

        private static int y(String str, int i10, int i11) {
            while (i10 < i11) {
                char charAt = str.charAt(i10);
                if (charAt == ':') {
                    return i10;
                }
                if (charAt == '[') {
                    do {
                        i10++;
                        if (i10 >= i11) {
                            break;
                        }
                    } while (str.charAt(i10) == ']');
                }
                i10++;
            }
            return i11;
        }

        private void z(String str, int i10, int i11, boolean z10, boolean z11) {
            String a10 = v.a(str, i10, i11, v.f94153m, z11, false, false, true, (Charset) null);
            if (!r(a10)) {
                if (s(a10)) {
                    w();
                    return;
                }
                List<String> list = this.f94177f;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.f94177f;
                    list2.set(list2.size() - 1, a10);
                } else {
                    this.f94177f.add(a10);
                }
                if (z10) {
                    this.f94177f.add("");
                }
            }
        }

        public a A(@Nullable String str) {
            this.f94178g = str != null ? v.M(v.b(str, v.f94155o, false, false, true, true)) : null;
            return this;
        }

        /* access modifiers changed from: package-private */
        public a B() {
            int size = this.f94177f.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f94177f.set(i10, v.b(this.f94177f.get(i10), v.f94154n, true, true, false, true));
            }
            List<String> list = this.f94178g;
            if (list != null) {
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str = this.f94178g.get(i11);
                    if (str != null) {
                        this.f94178g.set(i11, v.b(str, v.f94158r, true, true, true, true));
                    }
                }
            }
            String str2 = this.f94179h;
            if (str2 != null) {
                this.f94179h = v.b(str2, v.f94161u, true, true, false, false);
            }
            return this;
        }

        public a D(String str) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            } else if (this.f94178g == null) {
                return this;
            } else {
                C(v.b(str, v.f94156p, true, false, true, true));
                return this;
            }
        }

        public a E(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (this.f94178g == null) {
                return this;
            } else {
                C(v.b(str, v.f94157q, false, false, true, true));
                return this;
            }
        }

        public a F(int i10) {
            this.f94177f.remove(i10);
            if (this.f94177f.isEmpty()) {
                this.f94177f.add("");
            }
            return this;
        }

        public a H(String str) {
            if (str != null) {
                String str2 = ProxyConfig.f15134c;
                if (!str.equalsIgnoreCase(str2)) {
                    str2 = "https";
                    if (!str.equalsIgnoreCase(str2)) {
                        throw new IllegalArgumentException("unexpected scheme: " + str);
                    }
                }
                this.f94172a = str2;
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        public a J(int i10, String str) {
            if (str != null) {
                String a10 = v.a(str, 0, str.length(), v.f94153m, true, false, false, true, (Charset) null);
                this.f94177f.set(i10, a10);
                if (!r(a10) && !s(a10)) {
                    return this;
                }
                throw new IllegalArgumentException("unexpected path segment: " + str);
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        public a K(String str, @Nullable String str2) {
            D(str);
            c(str, str2);
            return this;
        }

        public a L(int i10, String str) {
            if (str != null) {
                String a10 = v.a(str, 0, str.length(), v.f94153m, false, false, false, true, (Charset) null);
                if (r(a10) || s(a10)) {
                    throw new IllegalArgumentException("unexpected path segment: " + str);
                }
                this.f94177f.set(i10, a10);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        public a M(String str, @Nullable String str2) {
            E(str);
            g(str, str2);
            return this;
        }

        public a O(String str) {
            if (str != null) {
                this.f94173b = v.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("username == null");
        }

        public a a(String str) {
            if (str != null) {
                z(str, 0, str.length(), false, true);
                return this;
            }
            throw new NullPointerException("encodedPathSegment == null");
        }

        public a b(String str) {
            if (str != null) {
                return f(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public a c(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f94178g == null) {
                    this.f94178g = new ArrayList();
                }
                this.f94178g.add(v.b(str, v.f94156p, true, false, true, true));
                this.f94178g.add(str2 != null ? v.b(str2, v.f94156p, true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public a d(String str) {
            if (str != null) {
                z(str, 0, str.length(), false, false);
                return this;
            }
            throw new NullPointerException("pathSegment == null");
        }

        public a e(String str) {
            if (str != null) {
                return f(str, false);
            }
            throw new NullPointerException("pathSegments == null");
        }

        public a g(String str, @Nullable String str2) {
            if (str != null) {
                if (this.f94178g == null) {
                    this.f94178g = new ArrayList();
                }
                this.f94178g.add(v.b(str, v.f94157q, false, false, true, true));
                this.f94178g.add(str2 != null ? v.b(str2, v.f94157q, false, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("name == null");
        }

        public v h() {
            if (this.f94172a == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f94175d != null) {
                return new v(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        /* access modifiers changed from: package-private */
        public int j() {
            int i10 = this.f94176e;
            return i10 != -1 ? i10 : v.e(this.f94172a);
        }

        public a k(@Nullable String str) {
            this.f94179h = str != null ? v.b(str, "", true, false, false, false) : null;
            return this;
        }

        public a l(String str) {
            if (str != null) {
                this.f94174c = v.b(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedPassword == null");
        }

        public a m(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPath == null");
            } else if (str.startsWith(com.tplink.tpm5.component.more.wan.b.K)) {
                G(str, 0, str.length());
                return this;
            } else {
                throw new IllegalArgumentException("unexpected encodedPath: " + str);
            }
        }

        public a n(@Nullable String str) {
            this.f94178g = str != null ? v.M(v.b(str, v.f94155o, true, false, true, true)) : null;
            return this;
        }

        public a o(String str) {
            if (str != null) {
                this.f94173b = v.b(str, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                return this;
            }
            throw new NullPointerException("encodedUsername == null");
        }

        public a p(@Nullable String str) {
            this.f94179h = str != null ? v.b(str, "", false, false, false, false) : null;
            return this;
        }

        public a q(String str) {
            if (str != null) {
                String i10 = i(str, 0, str.length());
                if (i10 != null) {
                    this.f94175d = i10;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            throw new NullPointerException("host == null");
        }

        /* access modifiers changed from: package-private */
        public a t(@Nullable v vVar, String str) {
            int p10;
            int i10;
            v vVar2 = vVar;
            String str2 = str;
            int F = c.F(str2, 0, str.length());
            int G = c.G(str2, F, str.length());
            int I = I(str2, F, G);
            if (I != -1) {
                if (str.regionMatches(true, F, "https:", 0, 6)) {
                    this.f94172a = "https";
                    F += 6;
                } else if (str.regionMatches(true, F, "http:", 0, 5)) {
                    this.f94172a = ProxyConfig.f15134c;
                    F += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str2.substring(0, I) + "'");
                }
            } else if (vVar2 != null) {
                this.f94172a = vVar2.f94162a;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int N = N(str2, F, G);
            char c10 = '?';
            char c11 = '#';
            if (N >= 2 || vVar2 == null || !vVar2.f94162a.equals(this.f94172a)) {
                boolean z10 = false;
                boolean z11 = false;
                int i11 = F + N;
                while (true) {
                    p10 = c.p(str2, i11, G, "@/\\?#");
                    char charAt = p10 != G ? str2.charAt(p10) : 65535;
                    if (charAt == 65535 || charAt == c11 || charAt == '/' || charAt == '\\' || charAt == c10) {
                        int i12 = p10;
                        int y10 = y(str2, i11, i12);
                        int i13 = y10 + 1;
                    } else {
                        if (charAt == '@') {
                            if (!z10) {
                                int o10 = c.o(str2, i11, p10, ':');
                                int i14 = o10;
                                String str3 = "%40";
                                i10 = p10;
                                String a10 = v.a(str, i11, o10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                                if (z11) {
                                    a10 = this.f94173b + str3 + a10;
                                }
                                this.f94173b = a10;
                                if (i14 != i10) {
                                    this.f94174c = v.a(str, i14 + 1, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                                    z10 = true;
                                }
                                z11 = true;
                            } else {
                                i10 = p10;
                                this.f94174c += "%40" + v.a(str, i11, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                            }
                            i11 = i10 + 1;
                        }
                        c10 = '?';
                        c11 = '#';
                    }
                }
                int i122 = p10;
                int y102 = y(str2, i11, i122);
                int i132 = y102 + 1;
                if (i132 < i122) {
                    this.f94175d = i(str2, i11, y102);
                    int u10 = u(str2, i132, i122);
                    this.f94176e = u10;
                    if (u10 == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str2.substring(i132, i122) + '\"');
                    }
                } else {
                    this.f94175d = i(str2, i11, y102);
                    this.f94176e = v.e(this.f94172a);
                }
                if (this.f94175d != null) {
                    F = i122;
                } else {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str2.substring(i11, y102) + '\"');
                }
            } else {
                this.f94173b = vVar.k();
                this.f94174c = vVar.g();
                this.f94175d = vVar2.f94165d;
                this.f94176e = vVar2.f94166e;
                this.f94177f.clear();
                this.f94177f.addAll(vVar.i());
                if (F == G || str2.charAt(F) == '#') {
                    n(vVar.j());
                }
            }
            int p11 = c.p(str2, F, G, "?#");
            G(str2, F, p11);
            if (p11 < G && str2.charAt(p11) == '?') {
                int o11 = c.o(str2, p11, G, '#');
                this.f94178g = v.M(v.a(str, p11 + 1, o11, v.f94155o, true, false, true, true, (Charset) null));
                p11 = o11;
            }
            if (p11 < G && str2.charAt(p11) == '#') {
                this.f94179h = v.a(str, 1 + p11, G, "", true, false, false, false, (Charset) null);
            }
            return this;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            String str2 = this.f94172a;
            if (str2 != null) {
                sb2.append(str2);
                str = "://";
            } else {
                str = "//";
            }
            sb2.append(str);
            if (!this.f94173b.isEmpty() || !this.f94174c.isEmpty()) {
                sb2.append(this.f94173b);
                if (!this.f94174c.isEmpty()) {
                    sb2.append(':');
                    sb2.append(this.f94174c);
                }
                sb2.append('@');
            }
            String str3 = this.f94175d;
            if (str3 != null) {
                if (str3.indexOf(58) != -1) {
                    sb2.append('[');
                    sb2.append(this.f94175d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f94175d);
                }
            }
            if (!(this.f94176e == -1 && this.f94172a == null)) {
                int j10 = j();
                String str4 = this.f94172a;
                if (str4 == null || j10 != v.e(str4)) {
                    sb2.append(':');
                    sb2.append(j10);
                }
            }
            v.x(sb2, this.f94177f);
            if (this.f94178g != null) {
                sb2.append('?');
                v.r(sb2, this.f94178g);
            }
            if (this.f94179h != null) {
                sb2.append('#');
                sb2.append(this.f94179h);
            }
            return sb2.toString();
        }

        public a v(String str) {
            if (str != null) {
                this.f94174c = v.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
                return this;
            }
            throw new NullPointerException("password == null");
        }

        public a x(int i10) {
            if (i10 <= 0 || i10 > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i10);
            }
            this.f94176e = i10;
            return this;
        }
    }

    v(a aVar) {
        this.f94162a = aVar.f94172a;
        this.f94163b = A(aVar.f94173b, false);
        this.f94164c = A(aVar.f94174c, false);
        this.f94165d = aVar.f94175d;
        this.f94166e = aVar.j();
        this.f94167f = B(aVar.f94177f, false);
        List<String> list = aVar.f94178g;
        String str = null;
        this.f94168g = list != null ? B(list, true) : null;
        String str2 = aVar.f94179h;
        this.f94169h = str2 != null ? A(str2, false) : str;
        this.f94170i = aVar.toString();
    }

    static String A(String str, boolean z10) {
        return z(str, 0, str.length(), z10);
    }

    private List<String> B(List<String> list, boolean z10) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            String str = list.get(i10);
            arrayList.add(str != null ? A(str, z10) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static void C(okio.c cVar, String str, int i10, int i11, boolean z10) {
        int i12;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt == 37 && (i12 = i10 + 2) < i11) {
                int l10 = c.l(str.charAt(i10 + 1));
                int l11 = c.l(str.charAt(i12));
                if (!(l10 == -1 || l11 == -1)) {
                    cVar.writeByte((l10 << 4) + l11);
                    i10 = i12;
                    i10 += Character.charCount(codePointAt);
                }
            } else if (codePointAt == 43 && z10) {
                cVar.writeByte(32);
                i10 += Character.charCount(codePointAt);
            }
            cVar.f0(codePointAt);
            i10 += Character.charCount(codePointAt);
        }
    }

    static boolean D(String str, int i10, int i11) {
        int i12 = i10 + 2;
        return i12 < i11 && str.charAt(i10) == '%' && c.l(str.charAt(i10 + 1)) != -1 && c.l(str.charAt(i12)) != -1;
    }

    static List<String> M(String str) {
        String str2;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 <= str.length()) {
            int indexOf = str.indexOf(38, i10);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i10);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i10, indexOf));
                str2 = null;
            } else {
                arrayList.add(str.substring(i10, indexOf2));
                str2 = str.substring(indexOf2 + 1, indexOf);
            }
            arrayList.add(str2);
            i10 = indexOf + 1;
        }
        return arrayList;
    }

    static String a(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
        String str3 = str;
        int i12 = i11;
        int i13 = i10;
        while (i13 < i12) {
            int codePointAt = str.codePointAt(i13);
            if (codePointAt < 32 || codePointAt == 127 || (codePointAt >= 128 && z13)) {
                String str4 = str2;
            } else {
                String str5 = str2;
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z10 && (!z11 || D(str, i13, i11)))) && (codePointAt != 43 || !z12))) {
                    i13 += Character.charCount(codePointAt);
                }
            }
            okio.c cVar = new okio.c();
            int i14 = i10;
            cVar.T0(str, i10, i13);
            d(cVar, str, i13, i11, str2, z10, z11, z12, z13, charset);
            return cVar.x3();
        }
        int i15 = i10;
        return str.substring(i10, i11);
    }

    static String b(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13) {
        return a(str, 0, str.length(), str2, z10, z11, z12, z13, (Charset) null);
    }

    static String c(String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
        return a(str, 0, str.length(), str2, z10, z11, z12, z13, charset);
    }

    static void d(okio.c cVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) {
        okio.c cVar2 = null;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (!z10 || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z12) {
                    cVar.M0(z10 ? Marker.ANY_NON_NULL_MARKER : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z13) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z10 || (z11 && !D(str, i10, i11)))))) {
                    if (cVar2 == null) {
                        cVar2 = new okio.c();
                    }
                    if (charset == null || charset.equals(c.f93491j)) {
                        cVar2.f0(codePointAt);
                    } else {
                        cVar2.G1(str, i10, Character.charCount(codePointAt) + i10, charset);
                    }
                    while (!cVar2.v2()) {
                        byte readByte = cVar2.readByte() & 255;
                        cVar.writeByte(37);
                        char[] cArr = f94150j;
                        cVar.writeByte(cArr[(readByte >> 4) & 15]);
                        cVar.writeByte(cArr[readByte & BinaryMemcacheOpcodes.PREPEND]);
                    }
                } else {
                    cVar.f0(codePointAt);
                }
            }
            i10 += Character.charCount(codePointAt);
        }
    }

    public static int e(String str) {
        if (str.equals(ProxyConfig.f15134c)) {
            return 80;
        }
        if (str.equals("https")) {
            return jcifs.https.a.f91020h;
        }
        return -1;
    }

    public static v m(String str) {
        return new a().t((v) null, str).h();
    }

    @Nullable
    public static v n(URI uri) {
        return u(uri.toString());
    }

    @Nullable
    public static v o(URL url) {
        return u(url.toString());
    }

    static void r(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            String str = list.get(i10);
            String str2 = list.get(i10 + 1);
            if (i10 > 0) {
                sb2.append(y.f92897d);
            }
            sb2.append(str);
            if (str2 != null) {
                sb2.append('=');
                sb2.append(str2);
            }
        }
    }

    @Nullable
    public static v u(String str) {
        try {
            return m(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    static void x(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(i.c.f16177b);
            sb2.append(list.get(i10));
        }
    }

    static String z(String str, int i10, int i11, boolean z10) {
        for (int i12 = i10; i12 < i11; i12++) {
            char charAt = str.charAt(i12);
            if (charAt == '%' || (charAt == '+' && z10)) {
                okio.c cVar = new okio.c();
                cVar.T0(str, i10, i12);
                C(cVar, str, i12, i11, z10);
                return cVar.x3();
            }
        }
        return str.substring(i10, i11);
    }

    public int E() {
        return this.f94166e;
    }

    @Nullable
    public String F() {
        if (this.f94168g == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        r(sb2, this.f94168g);
        return sb2.toString();
    }

    @Nullable
    public String G(String str) {
        List<String> list = this.f94168g;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            if (str.equals(this.f94168g.get(i10))) {
                return this.f94168g.get(i10 + 1);
            }
        }
        return null;
    }

    public String H(int i10) {
        List<String> list = this.f94168g;
        if (list != null) {
            return list.get(i10 * 2);
        }
        throw new IndexOutOfBoundsException();
    }

    public Set<String> I() {
        if (this.f94168g == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.f94168g.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            linkedHashSet.add(this.f94168g.get(i10));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public String J(int i10) {
        List<String> list = this.f94168g;
        if (list != null) {
            return list.get((i10 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    public List<String> K(String str) {
        if (this.f94168g == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f94168g.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            if (str.equals(this.f94168g.get(i10))) {
                arrayList.add(this.f94168g.get(i10 + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int L() {
        List<String> list = this.f94168g;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public String N() {
        return t("/...").O("").v("").h().toString();
    }

    @Nullable
    public v O(String str) {
        a t10 = t(str);
        if (t10 != null) {
            return t10.h();
        }
        return null;
    }

    public String P() {
        return this.f94162a;
    }

    @Nullable
    public String Q() {
        if (c.K(this.f94165d)) {
            return null;
        }
        return PublicSuffixDatabase.c().d(this.f94165d);
    }

    public URI R() {
        String aVar = s().B().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e10) {
            try {
                return URI.create(aVar.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public URL S() {
        try {
            return new URL(this.f94170i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String T() {
        return this.f94163b;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof v) && ((v) obj).f94170i.equals(this.f94170i);
    }

    @Nullable
    public String f() {
        if (this.f94169h == null) {
            return null;
        }
        return this.f94170i.substring(this.f94170i.indexOf(35) + 1);
    }

    public String g() {
        if (this.f94164c.isEmpty()) {
            return "";
        }
        int indexOf = this.f94170i.indexOf(64);
        return this.f94170i.substring(this.f94170i.indexOf(58, this.f94162a.length() + 3) + 1, indexOf);
    }

    public String h() {
        int indexOf = this.f94170i.indexOf(47, this.f94162a.length() + 3);
        String str = this.f94170i;
        return this.f94170i.substring(indexOf, c.p(str, indexOf, str.length(), "?#"));
    }

    public int hashCode() {
        return this.f94170i.hashCode();
    }

    public List<String> i() {
        int indexOf = this.f94170i.indexOf(47, this.f94162a.length() + 3);
        String str = this.f94170i;
        int p10 = c.p(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < p10) {
            int i10 = indexOf + 1;
            int o10 = c.o(this.f94170i, i10, p10, i.c.f16177b);
            arrayList.add(this.f94170i.substring(i10, o10));
            indexOf = o10;
        }
        return arrayList;
    }

    @Nullable
    public String j() {
        if (this.f94168g == null) {
            return null;
        }
        int indexOf = this.f94170i.indexOf(63) + 1;
        String str = this.f94170i;
        return this.f94170i.substring(indexOf, c.o(str, indexOf, str.length(), '#'));
    }

    public String k() {
        if (this.f94163b.isEmpty()) {
            return "";
        }
        int length = this.f94162a.length() + 3;
        String str = this.f94170i;
        return this.f94170i.substring(length, c.p(str, length, str.length(), ":@"));
    }

    @Nullable
    public String l() {
        return this.f94169h;
    }

    public String p() {
        return this.f94165d;
    }

    public boolean q() {
        return this.f94162a.equals("https");
    }

    public a s() {
        a aVar = new a();
        aVar.f94172a = this.f94162a;
        aVar.f94173b = k();
        aVar.f94174c = g();
        aVar.f94175d = this.f94165d;
        aVar.f94176e = this.f94166e != e(this.f94162a) ? this.f94166e : -1;
        aVar.f94177f.clear();
        aVar.f94177f.addAll(i());
        aVar.n(j());
        aVar.f94179h = f();
        return aVar;
    }

    @Nullable
    public a t(String str) {
        try {
            return new a().t(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public String toString() {
        return this.f94170i;
    }

    public String v() {
        return this.f94164c;
    }

    public List<String> w() {
        return this.f94167f;
    }

    public int y() {
        return this.f94167f.size();
    }
}
