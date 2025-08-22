package org.apache.commons.net.util;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xbill.DNS.TTL;

public class f {

    /* renamed from: f  reason: collision with root package name */
    private static final String f95458f = "(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})";

    /* renamed from: g  reason: collision with root package name */
    private static final String f95459g = "(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})/(\\d{1,3})";

    /* renamed from: h  reason: collision with root package name */
    private static final Pattern f95460h = Pattern.compile(f95458f);

    /* renamed from: i  reason: collision with root package name */
    private static final Pattern f95461i = Pattern.compile(f95459g);

    /* renamed from: j  reason: collision with root package name */
    private static final int f95462j = 32;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public int f95463a = 0;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f95464b = 0;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f95465c = 0;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f95466d = 0;

    /* renamed from: e  reason: collision with root package name */
    private boolean f95467e = false;

    public final class b {

        /* renamed from: b  reason: collision with root package name */
        private static final long f95468b = 4294967295L;

        private b() {
        }

        private int a() {
            return f.this.f95464b;
        }

        private int c() {
            return f.this.f95466d;
        }

        private long d() {
            return ((long) f.this.f95466d) & 4294967295L;
        }

        private int o() {
            if (f.this.l()) {
                return c();
            }
            if (d() - u() > 1) {
                return c() - 1;
            }
            return 0;
        }

        private int r() {
            if (f.this.l()) {
                return t();
            }
            if (d() - u() > 1) {
                return t() + 1;
            }
            return 0;
        }

        private int s() {
            return f.this.f95463a;
        }

        private int t() {
            return f.this.f95465c;
        }

        private long u() {
            return ((long) f.this.f95465c) & 4294967295L;
        }

        public int b(String str) {
            return f.this.s(str);
        }

        public String e() {
            f fVar = f.this;
            return fVar.j(fVar.q(a()));
        }

        @Deprecated
        public int f() {
            long g10 = g();
            if (g10 <= TTL.MAX_VALUE) {
                return (int) g10;
            }
            throw new RuntimeException("Count is larger than an integer: " + g10);
        }

        public long g() {
            long d10 = (d() - u()) + ((long) (f.this.l() ? 1 : -1));
            if (d10 < 0) {
                return 0;
            }
            return d10;
        }

        public String[] h() {
            int f10 = f();
            String[] strArr = new String[f10];
            if (f10 == 0) {
                return strArr;
            }
            int r10 = r();
            int i10 = 0;
            while (r10 <= o()) {
                f fVar = f.this;
                strArr[i10] = fVar.j(fVar.q(r10));
                r10++;
                i10++;
            }
            return strArr;
        }

        public String i() {
            f fVar = f.this;
            return fVar.j(fVar.q(c()));
        }

        public String j() {
            f fVar = f.this;
            String g10 = fVar.j(fVar.q(a()));
            f fVar2 = f.this;
            return fVar.r(g10, fVar2.j(fVar2.q(s())));
        }

        public String k() {
            f fVar = f.this;
            return fVar.j(fVar.q(o()));
        }

        public String l() {
            f fVar = f.this;
            return fVar.j(fVar.q(r()));
        }

        public String m() {
            f fVar = f.this;
            return fVar.j(fVar.q(s()));
        }

        public String n() {
            f fVar = f.this;
            return fVar.j(fVar.q(t()));
        }

        public boolean p(int i10) {
            long j10 = ((long) i10) & 4294967295L;
            return j10 >= (((long) r()) & 4294967295L) && j10 <= (4294967295L & ((long) o()));
        }

        public boolean q(String str) {
            return p(f.this.s(str));
        }

        public String toString() {
            return "CIDR Signature:\t[" + j() + "]" + " Netmask: [" + m() + "]\n" + "Network:\t[" + n() + "]\n" + "Broadcast:\t[" + i() + "]\n" + "First Address:\t[" + l() + "]\n" + "Last Address:\t[" + k() + "]\n" + "# Addresses:\t[" + f() + "]\n";
        }
    }

    public f(String str) {
        i(str);
    }

    public f(String str, String str2) {
        i(r(str, str2));
    }

    private void i(String str) {
        Matcher matcher = f95461i.matcher(str);
        if (matcher.matches()) {
            this.f95464b = m(matcher);
            int o10 = o(Integer.parseInt(matcher.group(5)), 0, 32);
            for (int i10 = 0; i10 < o10; i10++) {
                this.f95463a |= 1 << (31 - i10);
            }
            int i11 = this.f95464b;
            int i12 = this.f95463a;
            int i13 = i11 & i12;
            this.f95465c = i13;
            this.f95466d = i13 | (~i12);
            return;
        }
        throw new IllegalArgumentException("Could not parse [" + str + "]");
    }

    /* access modifiers changed from: private */
    public String j(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < iArr.length; i10++) {
            sb2.append(iArr[i10]);
            if (i10 != iArr.length - 1) {
                sb2.append(com.alibaba.android.arouter.utils.b.f17338h);
            }
        }
        return sb2.toString();
    }

    private int m(Matcher matcher) {
        int i10 = 0;
        for (int i11 = 1; i11 <= 4; i11++) {
            i10 |= (o(Integer.parseInt(matcher.group(i11)), 0, 255) & 255) << ((4 - i11) * 8);
        }
        return i10;
    }

    private int o(int i10, int i11, int i12) {
        if (i10 >= i11 && i10 <= i12) {
            return i10;
        }
        throw new IllegalArgumentException("Value [" + i10 + "] not in range [" + i11 + AppInfo.f17638o + i12 + "]");
    }

    /* access modifiers changed from: private */
    public int[] q(int i10) {
        int[] iArr = new int[4];
        for (int i11 = 3; i11 >= 0; i11--) {
            iArr[i11] = iArr[i11] | ((i10 >>> ((3 - i11) * 8)) & 255);
        }
        return iArr;
    }

    /* access modifiers changed from: private */
    public String r(String str, String str2) {
        return str + com.tplink.tpm5.component.more.wan.b.K + n(s(str2));
    }

    /* access modifiers changed from: private */
    public int s(String str) {
        Matcher matcher = f95460h.matcher(str);
        if (matcher.matches()) {
            return m(matcher);
        }
        throw new IllegalArgumentException("Could not parse [" + str + "]");
    }

    public final b k() {
        return new b();
    }

    public boolean l() {
        return this.f95467e;
    }

    /* access modifiers changed from: package-private */
    public int n(int i10) {
        int i11 = i10 - ((i10 >>> 1) & 1431655765);
        int i12 = (i11 & 858993459) + ((i11 >>> 2) & 858993459);
        int i13 = 252645135 & (i12 + (i12 >>> 4));
        int i14 = i13 + (i13 >>> 8);
        return (i14 + (i14 >>> 16)) & 63;
    }

    public void p(boolean z10) {
        this.f95467e = z10;
    }
}
