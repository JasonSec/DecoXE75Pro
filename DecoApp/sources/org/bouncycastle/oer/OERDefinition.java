package org.bouncycastle.oer;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.t;

public class OERDefinition {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final BigInteger[] f100512a = {new BigInteger("256"), new BigInteger("65536"), new BigInteger("4294967296"), new BigInteger("18446744073709551616")};
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final BigInteger[][] f100513b = {new BigInteger[]{new BigInteger("-128"), new BigInteger("127")}, new BigInteger[]{new BigInteger("-32768"), new BigInteger("32767")}, new BigInteger[]{new BigInteger("-2147483648"), new BigInteger("2147483647")}, new BigInteger[]{new BigInteger("-9223372036854775808"), new BigInteger("9223372036854775807")}};

    public enum BaseType {
        SEQ,
        SEQ_OF,
        CHOICE,
        ENUM,
        INT,
        OCTET_STRING,
        UTF8_STRING,
        BIT_STRING,
        NULL,
        EXTENSION,
        ENUM_ITEM,
        BOOLEAN,
        IS0646String,
        PrintableString,
        NumericString,
        BMPString,
        UniversalString,
        IA5String,
        VisibleString
    }

    private static class OptionalList extends ArrayList<Object> {
        public OptionalList(List<Object> list) {
            addAll(list);
        }
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        protected final BaseType f100514a;

        /* renamed from: b  reason: collision with root package name */
        protected ArrayList<a> f100515b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        protected boolean f100516c = false;

        /* renamed from: d  reason: collision with root package name */
        protected String f100517d;

        /* renamed from: e  reason: collision with root package name */
        protected BigInteger f100518e;

        /* renamed from: f  reason: collision with root package name */
        protected BigInteger f100519f;

        /* renamed from: g  reason: collision with root package name */
        protected BigInteger f100520g;

        /* renamed from: h  reason: collision with root package name */
        protected h f100521h;

        /* renamed from: i  reason: collision with root package name */
        protected a f100522i;

        public a(BaseType baseType) {
            this.f100514a = baseType;
        }

        private a o(boolean z10, Object obj) {
            if (obj instanceof a) {
                return ((a) obj).e(z10);
            }
            if (obj instanceof BaseType) {
                return new a((BaseType) obj).e(z10);
            }
            throw new IllegalStateException("Unable to wrap item in builder");
        }

        public b a() {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            if (this.f100514a == BaseType.ENUM) {
                HashSet hashSet = new HashSet();
                int i10 = 0;
                int i11 = 0;
                while (i10 < this.f100515b.size()) {
                    a aVar = this.f100515b.get(i10);
                    if (aVar.f100520g == null) {
                        aVar.f100520g = BigInteger.valueOf((long) i11);
                        i11++;
                    }
                    if (!hashSet.contains(aVar.f100520g)) {
                        hashSet.add(aVar.f100520g);
                        i10++;
                    } else {
                        throw new IllegalStateException("duplicate enum value at index " + i10);
                    }
                }
            }
            Iterator<a> it2 = this.f100515b.iterator();
            boolean z11 = false;
            while (it2.hasNext()) {
                a next = it2.next();
                if (!z11 && next.f100514a == BaseType.EXTENSION) {
                    if (!next.f100515b.isEmpty() || this.f100514a == BaseType.CHOICE) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                }
                arrayList.add(next.a());
            }
            BaseType baseType = this.f100514a;
            h hVar = this.f100521h;
            if (hVar == null && this.f100516c) {
                z10 = true;
            }
            return new b(baseType, arrayList, z10, this.f100517d, this.f100519f, this.f100518e, z11, this.f100520g, hVar);
        }

        public a b() {
            a aVar = new a(this.f100514a);
            Iterator<a> it2 = this.f100515b.iterator();
            while (it2.hasNext()) {
                aVar.f100515b.add(it2.next().b());
            }
            aVar.f100516c = this.f100516c;
            aVar.f100517d = this.f100517d;
            aVar.f100518e = this.f100518e;
            aVar.f100519f = this.f100519f;
            aVar.f100521h = this.f100521h;
            aVar.f100520g = this.f100520g;
            return aVar;
        }

        public a c(h hVar) {
            a b10 = b();
            b10.f100521h = hVar;
            return b10;
        }

        public a d(BigInteger bigInteger) {
            a b10 = b();
            this.f100520g = bigInteger;
            return b10;
        }

        public a e(boolean z10) {
            a b10 = b();
            b10.f100516c = z10;
            return b10;
        }

        public a f(long j10) {
            a b10 = b();
            b10.f100518e = BigInteger.valueOf(j10);
            b10.f100519f = BigInteger.valueOf(j10);
            return b10;
        }

        public a g(Object... objArr) {
            a b10 = b();
            for (int i10 = 0; i10 != objArr.length; i10++) {
                List<Object> list = objArr[i10];
                if (list instanceof OptionalList) {
                    for (Object o10 : list) {
                        b10.f100515b.add(o(false, o10));
                    }
                } else if (list.getClass().isArray()) {
                    g((Object[]) list);
                } else {
                    b10.f100515b.add(o(true, list));
                }
            }
            return b10;
        }

        public a h(String str) {
            a b10 = b();
            if (str != null) {
                b10.f100517d = str;
            }
            b10.f100516c = this.f100516c;
            return b10;
        }

        public a i(String str) {
            a b10 = b();
            b10.f100517d = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f100517d;
            return b10;
        }

        public a j(long j10, long j11, h hVar) {
            a b10 = b();
            b10.f100519f = BigInteger.valueOf(j10);
            b10.f100518e = BigInteger.valueOf(j11);
            b10.f100521h = hVar;
            return b10;
        }

        public a k(BigInteger bigInteger, BigInteger bigInteger2) {
            a b10 = b();
            b10.f100519f = bigInteger;
            b10.f100518e = bigInteger2;
            return b10;
        }

        public a l(long j10) {
            a b10 = b();
            b10.f100519f = BigInteger.valueOf(j10);
            b10.f100518e = null;
            return b10;
        }

        public a m(long j10) {
            a b10 = b();
            b10.f100518e = BigInteger.valueOf(j10);
            b10.f100519f = BigInteger.ZERO;
            return b10;
        }

        public a n() {
            a b10 = b();
            b10.f100519f = null;
            b10.f100518e = null;
            return b10;
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final BaseType f100523a;

        /* renamed from: b  reason: collision with root package name */
        public final List<b> f100524b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f100525c;

        /* renamed from: d  reason: collision with root package name */
        public final String f100526d;

        /* renamed from: e  reason: collision with root package name */
        private List<b> f100527e;

        /* renamed from: f  reason: collision with root package name */
        public final BigInteger f100528f;

        /* renamed from: g  reason: collision with root package name */
        public final BigInteger f100529g;

        /* renamed from: h  reason: collision with root package name */
        public final boolean f100530h;

        /* renamed from: i  reason: collision with root package name */
        public final BigInteger f100531i;

        /* renamed from: j  reason: collision with root package name */
        public final h f100532j;

        public b(BaseType baseType, List<b> list, boolean z10, String str, BigInteger bigInteger, BigInteger bigInteger2, boolean z11, BigInteger bigInteger3, h hVar) {
            this.f100523a = baseType;
            this.f100524b = list;
            this.f100525c = z10;
            this.f100526d = str;
            this.f100528f = bigInteger;
            this.f100529g = bigInteger2;
            this.f100530h = z11;
            this.f100531i = bigInteger3;
            this.f100532j = hVar;
        }

        public String a(String str) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            String str2 = this.f100526d;
            String str3 = "";
            if (str2 == null) {
                str2 = str3;
            }
            sb2.append(str2);
            if (this.f100525c) {
                str3 = " (E)";
            }
            sb2.append(str3);
            sb2.append("] ");
            sb2.append(str);
            return sb2.toString();
        }

        public boolean b() {
            BigInteger bigInteger = this.f100528f;
            return bigInteger != null && BigInteger.ZERO.compareTo(bigInteger) > 0;
        }

        public h c() {
            return this.f100532j;
        }

        public b d() {
            return this.f100524b.get(0);
        }

        public boolean e() {
            for (b bVar : this.f100524b) {
                if (bVar.f100532j != null) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            for (b bVar : this.f100524b) {
                if (bVar.f100523a == BaseType.EXTENSION) {
                    return true;
                }
            }
            return false;
        }

        public int g() {
            BigInteger bigInteger = this.f100528f;
            if (!(bigInteger == null || this.f100529g == null)) {
                int i10 = 1;
                if (BigInteger.ZERO.equals(bigInteger)) {
                    int i11 = 0;
                    while (i11 < OERDefinition.f100512a.length) {
                        if (this.f100529g.compareTo(OERDefinition.f100512a[i11]) < 0) {
                            return i10;
                        }
                        i11++;
                        i10 *= 2;
                    }
                } else {
                    int i12 = 0;
                    int i13 = 1;
                    while (i12 < OERDefinition.f100513b.length) {
                        if (this.f100528f.compareTo(OERDefinition.f100513b[i12][0]) >= 0 && this.f100529g.compareTo(OERDefinition.f100513b[i12][1]) < 0) {
                            return -i13;
                        }
                        i12++;
                        i13 *= 2;
                    }
                }
            }
            return 0;
        }

        public boolean h() {
            BigInteger bigInteger = this.f100528f;
            return bigInteger != null && bigInteger.equals(this.f100529g);
        }

        public boolean i() {
            return BigInteger.ZERO.equals(this.f100528f);
        }

        public boolean j() {
            return this.f100529g == null && this.f100528f == null;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
            r0 = r2.f100529g;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean k() {
            /*
                r2 = this;
                boolean r0 = r2.i()
                if (r0 == 0) goto L_0x0014
                java.math.BigInteger r0 = r2.f100529g
                if (r0 == 0) goto L_0x0014
                java.math.BigInteger r1 = java.math.BigInteger.ZERO
                int r0 = r1.compareTo(r0)
                if (r0 >= 0) goto L_0x0014
                r0 = 1
                goto L_0x0015
            L_0x0014:
                r0 = 0
            L_0x0015:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.oer.OERDefinition.b.k():boolean");
        }

        public List<b> l() {
            List<b> list;
            synchronized (this) {
                if (this.f100527e == null) {
                    ArrayList arrayList = new ArrayList();
                    for (b next : this.f100524b) {
                        if (!next.f100525c || next.c() != null) {
                            arrayList.add(next);
                        }
                    }
                    this.f100527e = Collections.unmodifiableList(arrayList);
                }
                list = this.f100527e;
            }
            return list;
        }

        public String m() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(");
            BigInteger bigInteger = this.f100528f;
            sb2.append(bigInteger != null ? bigInteger.toString() : "MIN");
            sb2.append(" ... ");
            BigInteger bigInteger2 = this.f100529g;
            sb2.append(bigInteger2 != null ? bigInteger2.toString() : "MAX");
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static class c extends a {

        /* renamed from: j  reason: collision with root package name */
        private boolean f100533j = false;

        public c(BaseType baseType) {
            super(baseType);
        }

        public void p(a... aVarArr) {
            if (!this.f100533j) {
                for (int i10 = 0; i10 != aVarArr.length; i10++) {
                    this.f100515b.add(aVarArr[i10]);
                }
                this.f100533j = true;
                return;
            }
            throw new IllegalStateException("build cannot be modified and must be copied only");
        }
    }

    public static a c(long j10) {
        return new a(BaseType.BIT_STRING).f(j10);
    }

    public static a d(Object... objArr) {
        return new a(BaseType.CHOICE).g(objArr);
    }

    public static a e(String str) {
        return new a(BaseType.ENUM_ITEM).h(str);
    }

    public static a f(String str, BigInteger bigInteger) {
        return new a(BaseType.ENUM_ITEM).d(bigInteger).h(str);
    }

    public static a g(Object... objArr) {
        return new a(BaseType.ENUM).g(objArr);
    }

    public static a h() {
        return new a(BaseType.EXTENSION).h("extension");
    }

    public static a i() {
        return new a(BaseType.INT);
    }

    public static a j(long j10) {
        return new a(BaseType.INT).c(new t(j10));
    }

    public static a k(long j10, long j11) {
        return new a(BaseType.INT).k(BigInteger.valueOf(j10), BigInteger.valueOf(j11));
    }

    public static a l(long j10, long j11, h hVar) {
        return new a(BaseType.INT).j(j10, j11, hVar);
    }

    public static a m(BigInteger bigInteger, BigInteger bigInteger2) {
        return new a(BaseType.INT).k(bigInteger, bigInteger2);
    }

    public static a n() {
        return new a(BaseType.NULL);
    }

    public static a o() {
        return new a(BaseType.OCTET_STRING).n();
    }

    public static a p(int i10) {
        return new a(BaseType.OCTET_STRING).f((long) i10);
    }

    public static a q(int i10, int i11) {
        return new a(BaseType.OCTET_STRING).k(BigInteger.valueOf((long) i10), BigInteger.valueOf((long) i11));
    }

    public static a r() {
        return new a(BaseType.OCTET_STRING).n();
    }

    public static List<Object> s(Object... objArr) {
        return new OptionalList(Arrays.asList(objArr));
    }

    public static a t() {
        return new a((BaseType) null);
    }

    public static a u() {
        return new a(BaseType.SEQ);
    }

    public static a v(Object... objArr) {
        return new a(BaseType.SEQ).g(objArr);
    }

    public static a w(Object... objArr) {
        return new a(BaseType.SEQ_OF).g(objArr);
    }

    public static a x() {
        return new a(BaseType.UTF8_STRING);
    }

    public static a y(int i10) {
        return new a(BaseType.UTF8_STRING).l((long) i10);
    }

    public static a z(int i10, int i11) {
        return new a(BaseType.UTF8_STRING).k(BigInteger.valueOf((long) i10), BigInteger.valueOf((long) i11));
    }
}
