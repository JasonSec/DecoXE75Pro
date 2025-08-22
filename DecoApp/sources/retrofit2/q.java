package retrofit2;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.s;
import okhttp3.u;
import okhttp3.v;
import okhttp3.x;
import okhttp3.y;
import okio.c;
import okio.d;

final class q {

    /* renamed from: l  reason: collision with root package name */
    private static final char[] f103807l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m  reason: collision with root package name */
    private static final String f103808m = " \"<>^`{}|\\?#";

    /* renamed from: n  reason: collision with root package name */
    private static final Pattern f103809n = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a  reason: collision with root package name */
    private final String f103810a;

    /* renamed from: b  reason: collision with root package name */
    private final v f103811b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f103812c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private v.a f103813d;

    /* renamed from: e  reason: collision with root package name */
    private final b0.a f103814e = new b0.a();

    /* renamed from: f  reason: collision with root package name */
    private final u.a f103815f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private x f103816g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f103817h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private y.a f103818i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private s.a f103819j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private c0 f103820k;

    private static class a extends c0 {

        /* renamed from: a  reason: collision with root package name */
        private final c0 f103821a;

        /* renamed from: b  reason: collision with root package name */
        private final x f103822b;

        a(c0 c0Var, x xVar) {
            this.f103821a = c0Var;
            this.f103822b = xVar;
        }

        public long a() throws IOException {
            return this.f103821a.a();
        }

        public x b() {
            return this.f103822b;
        }

        public void h(d dVar) throws IOException {
            this.f103821a.h(dVar);
        }
    }

    q(String str, v vVar, @Nullable String str2, @Nullable u uVar, @Nullable x xVar, boolean z10, boolean z11, boolean z12) {
        this.f103810a = str;
        this.f103811b = vVar;
        this.f103812c = str2;
        this.f103816g = xVar;
        this.f103817h = z10;
        this.f103815f = uVar != null ? uVar.i() : new u.a();
        if (z11) {
            this.f103819j = new s.a();
        } else if (z12) {
            y.a aVar = new y.a();
            this.f103818i = aVar;
            aVar.g(y.f94192j);
        }
    }

    private static String i(String str, boolean z10) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt < 32 || codePointAt >= 127 || f103808m.indexOf(codePointAt) != -1 || (!z10 && (codePointAt == 47 || codePointAt == 37))) {
                c cVar = new c();
                cVar.T0(str, 0, i10);
                j(cVar, str, i10, length, z10);
                return cVar.x3();
            }
            i10 += Character.charCount(codePointAt);
        }
        return str;
    }

    private static void j(c cVar, String str, int i10, int i11, boolean z10) {
        c cVar2 = null;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (!z10 || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || f103808m.indexOf(codePointAt) != -1 || (!z10 && (codePointAt == 47 || codePointAt == 37))) {
                    if (cVar2 == null) {
                        cVar2 = new c();
                    }
                    cVar2.f0(codePointAt);
                    while (!cVar2.v2()) {
                        byte readByte = cVar2.readByte() & 255;
                        cVar.writeByte(37);
                        char[] cArr = f103807l;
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

    /* access modifiers changed from: package-private */
    public void a(String str, String str2, boolean z10) {
        if (z10) {
            this.f103819j.b(str, str2);
        } else {
            this.f103819j.a(str, str2);
        }
    }

    /* access modifiers changed from: package-private */
    public void b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.f103816g = x.c(str2);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e10);
            }
        } else {
            this.f103815f.b(str, str2);
        }
    }

    /* access modifiers changed from: package-private */
    public void c(u uVar) {
        this.f103815f.d(uVar);
    }

    /* access modifiers changed from: package-private */
    public void d(u uVar, c0 c0Var) {
        this.f103818i.c(uVar, c0Var);
    }

    /* access modifiers changed from: package-private */
    public void e(y.b bVar) {
        this.f103818i.d(bVar);
    }

    /* access modifiers changed from: package-private */
    public void f(String str, String str2, boolean z10) {
        if (this.f103812c != null) {
            String i10 = i(str2, z10);
            String str3 = this.f103812c;
            String replace = str3.replace("{" + str + "}", i10);
            if (!f103809n.matcher(replace).matches()) {
                this.f103812c = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* access modifiers changed from: package-private */
    public void g(String str, @Nullable String str2, boolean z10) {
        String str3 = this.f103812c;
        if (str3 != null) {
            v.a t10 = this.f103811b.t(str3);
            this.f103813d = t10;
            if (t10 != null) {
                this.f103812c = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f103811b + ", Relative: " + this.f103812c);
            }
        }
        if (z10) {
            this.f103813d.c(str, str2);
        } else {
            this.f103813d.g(str, str2);
        }
    }

    /* access modifiers changed from: package-private */
    public <T> void h(Class<T> cls, @Nullable T t10) {
        this.f103814e.o(cls, t10);
    }

    /* access modifiers changed from: package-private */
    public b0.a k() {
        v vVar;
        v.a aVar = this.f103813d;
        if (aVar != null) {
            vVar = aVar.h();
        } else {
            vVar = this.f103811b.O(this.f103812c);
            if (vVar == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f103811b + ", Relative: " + this.f103812c);
            }
        }
        a aVar2 = this.f103820k;
        if (aVar2 == null) {
            s.a aVar3 = this.f103819j;
            if (aVar3 != null) {
                aVar2 = aVar3.c();
            } else {
                y.a aVar4 = this.f103818i;
                if (aVar4 != null) {
                    aVar2 = aVar4.f();
                } else if (this.f103817h) {
                    aVar2 = c0.f((x) null, new byte[0]);
                }
            }
        }
        x xVar = this.f103816g;
        if (xVar != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, xVar);
            } else {
                this.f103815f.b("Content-Type", xVar.toString());
            }
        }
        return this.f103814e.s(vVar).i(this.f103815f.h()).j(this.f103810a, aVar2);
    }

    /* access modifiers changed from: package-private */
    public void l(c0 c0Var) {
        this.f103820k = c0Var;
    }

    /* access modifiers changed from: package-private */
    public void m(Object obj) {
        this.f103812c = obj.toString();
    }
}
