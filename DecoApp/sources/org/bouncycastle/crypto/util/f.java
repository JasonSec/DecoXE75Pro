package org.bouncycastle.crypto.util;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.crypto.digests.c0;
import org.bouncycastle.crypto.digests.d0;
import org.bouncycastle.crypto.digests.e0;
import org.bouncycastle.crypto.digests.f0;
import org.bouncycastle.crypto.digests.g0;
import org.bouncycastle.crypto.digests.h0;
import org.bouncycastle.crypto.digests.i0;
import org.bouncycastle.crypto.digests.j0;
import org.bouncycastle.crypto.digests.u;
import org.bouncycastle.crypto.s;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f67712a;

    static class a implements m {
        a() {
        }

        public s a(s sVar) {
            return new g0((g0) sVar);
        }
    }

    static class b implements m {
        b() {
        }

        public s a(s sVar) {
            return new j0((j0) sVar);
        }
    }

    static class c implements m {
        c() {
        }

        public s a(s sVar) {
            return new j0((j0) sVar);
        }
    }

    static class d implements m {
        d() {
        }

        public s a(s sVar) {
            return new u((u) sVar);
        }
    }

    static class e implements m {
        e() {
        }

        public s a(s sVar) {
            return new u((u) sVar);
        }
    }

    /* renamed from: org.bouncycastle.crypto.util.f$f  reason: collision with other inner class name */
    static class C0501f implements m {
        C0501f() {
        }

        public s a(s sVar) {
            return new d0((d0) sVar);
        }
    }

    static class g implements m {
        g() {
        }

        public s a(s sVar) {
            return new e0((e0) sVar);
        }
    }

    static class h implements m {
        h() {
        }

        public s a(s sVar) {
            return new f0((f0) sVar);
        }
    }

    static class i implements m {
        i() {
        }

        public s a(s sVar) {
            return new h0((h0) sVar);
        }
    }

    static class j implements m {
        j() {
        }

        public s a(s sVar) {
            return new g0((g0) sVar);
        }
    }

    static class k implements m {
        k() {
        }

        public s a(s sVar) {
            return new g0((g0) sVar);
        }
    }

    static class l implements m {
        l() {
        }

        public s a(s sVar) {
            return new g0((g0) sVar);
        }
    }

    private interface m {
        s a(s sVar);
    }

    static {
        HashMap hashMap = new HashMap();
        f67712a = hashMap;
        hashMap.put(b().b(), new d());
        hashMap.put(c().b(), new e());
        hashMap.put(d().b(), new C0501f());
        hashMap.put(e().b(), new g());
        hashMap.put(f().b(), new h());
        hashMap.put(k().b(), new i());
        hashMap.put(g().b(), new j());
        hashMap.put(h().b(), new k());
        hashMap.put(i().b(), new l());
        hashMap.put(j().b(), new a());
        hashMap.put(n().b(), new b());
        hashMap.put(o().b(), new c());
    }

    public static s a(s sVar) {
        return ((m) f67712a.get(sVar.b())).a(sVar);
    }

    public static s b() {
        return new u();
    }

    public static s c() {
        return new c0();
    }

    public static s d() {
        return new d0();
    }

    public static s e() {
        return new e0();
    }

    public static s f() {
        return new f0();
    }

    public static s g() {
        return new g0((int) p1.f96724s4);
    }

    public static s h() {
        return new g0(256);
    }

    public static s i() {
        return new g0(384);
    }

    public static s j() {
        return new g0(512);
    }

    public static s k() {
        return new h0();
    }

    public static s l() {
        return new i0((int) p1.f96724s4);
    }

    public static s m() {
        return new i0(256);
    }

    public static s n() {
        return new j0(128);
    }

    public static s o() {
        return new j0(256);
    }
}
