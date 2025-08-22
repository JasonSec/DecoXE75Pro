package org.bouncycastle.crypto;

import java.math.BigInteger;
import java.security.AccessController;
import java.security.Permission;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.p1;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.crypto.params.c0;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.v;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.util.encoders.h;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    private static final Permission f34657a = new CryptoServicesPermission(CryptoServicesPermission.GLOBAL_CONFIG);

    /* renamed from: b  reason: collision with root package name */
    private static final Permission f34658b = new CryptoServicesPermission(CryptoServicesPermission.THREAD_LOCAL_CONFIG);

    /* renamed from: c  reason: collision with root package name */
    private static final Permission f34659c = new CryptoServicesPermission(CryptoServicesPermission.DEFAULT_RANDOM);

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<Map<String, Object[]>> f34660d = new ThreadLocal<>();

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, Object[]> f34661e = Collections.synchronizedMap(new HashMap());

    /* renamed from: f  reason: collision with root package name */
    private static final Object f34662f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private static SecureRandom f34663g;

    static class a implements PrivilegedAction<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SecurityManager f34664a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Permission f34665b;

        a(SecurityManager securityManager, Permission permission) {
            this.f34664a = securityManager;
            this.f34665b = permission;
        }

        public Object run() {
            this.f34664a.checkPermission(this.f34665b);
            return null;
        }
    }

    public static final class b {

        /* renamed from: c  reason: collision with root package name */
        public static final b f34666c = new b("ecImplicitlyCA", l.class);

        /* renamed from: d  reason: collision with root package name */
        public static final b f34667d = new b("dhDefaultParams", q.class);

        /* renamed from: e  reason: collision with root package name */
        public static final b f34668e = new b("dsaDefaultParams", z.class);
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f34669a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final Class f34670b;

        private b(String str, Class cls) {
            this.f34669a = str;
            this.f34670b = cls;
        }
    }

    static {
        z zVar = new z(new BigInteger("fca682ce8e12caba26efccf7110e526db078b05edecbcd1eb4a208f3ae1617ae01f35b91a47e6df63413c5e12ed0899bcd132acd50d99151bdc43ee737592e17", 16), new BigInteger("962eddcc369cba8ebb260ee6b6a126d9346e38c5", 16), new BigInteger("678471b27a9cf44ee91a49c5147db1a9aaf244f05a434d6486931d2d14271b9e35030b71fd73da179069b32e2935630e1c2062354d0da20a6c416e50be794ca4", 16), new c0(h.d("b869c82b35d70e1b1ff91b28e37a62ecdc34409b"), 123));
        z zVar2 = new z(new BigInteger("e9e642599d355f37c97ffd3567120b8e25c9cd43e927b3a9670fbec5d890141922d2c3b3ad2480093799869d1e846aab49fab0ad26d2ce6a22219d470bce7d777d4a21fbe9c270b57f607002f3cef8393694cf45ee3688c11a8c56ab127a3daf", 16), new BigInteger("9cdbd84c9f1ac2f38d0f80f42ab952e7338bf511", 16), new BigInteger("30470ad5a005fb14ce2d9dcd87e38bc7d1b1c5facbaecbe95f190aa7a31d23c4dbbcbe06174544401a5b2c020965d8c2bd2171d3668445771f74ba084d2029d83c1c158547f3a9f1a2715be23d51ae4d3e5a1f6a7064f316933a346d3f529252", 16), new c0(h.d("77d0f8c4dad15eb8c4f2f8d6726cefd96d5bb399"), 263));
        z zVar3 = new z(new BigInteger("fd7f53811d75122952df4a9c2eece4e7f611b7523cef4400c31e3f80b6512669455d402251fb593d8d58fabfc5f5ba30f6cb9b556cd7813b801d346ff26660b76b9950a5a49f9fe8047b1022c24fbba9d7feb7c61bf83b57e7c6a8a6150f04fb83f6d3c51ec3023554135a169132f675f3ae2b61d72aeff22203199dd14801c7", 16), new BigInteger("9760508f15230bccb292b982a2eb840bf0581cf5", 16), new BigInteger("f7e1a085d69b3ddecbbcab5c36b857b97994afbbfa3aea82f9574c0b3d0782675159578ebad4594fe67107108180b449167123e84c281613b7cf09328cc8a6e13c167a8b547c8d28e0a3ae1e2bb3a675916ea37f0bfa213562f1fb627a01243bcca4f1bea8519089a883dfe15ae59f06928b665e807b552564014c3bfecf492a", 16), new c0(h.d("8d5155894229d5e689ee01e6018a237e2cae64cd"), 92));
        z zVar4 = new z(new BigInteger("95475cf5d93e596c3fcd1d902add02f427f5f3c7210313bb45fb4d5bb2e5fe1cbd678cd4bbdd84c9836be1f31c0777725aeb6c2fc38b85f48076fa76bcd8146cc89a6fb2f706dd719898c2083dc8d896f84062e2c9c94d137b054a8d8096adb8d51952398eeca852a0af12df83e475aa65d4ec0c38a9560d5661186ff98b9fc9eb60eee8b030376b236bc73be3acdbd74fd61c1d2475fa3077b8f080467881ff7e1ca56fee066d79506ade51edbb5443a563927dbc4ba520086746175c8885925ebc64c6147906773496990cb714ec667304e261faee33b3cbdf008e0c3fa90650d97d3909c9275bf4ac86ffcb3d03e6dfc8ada5934242dd6d3bcca2a406cb0b", 16), new BigInteger("f8183668ba5fc5bb06b5981e6d8b795d30b8978d43ca0ec572e37e09939a9773", 16), new BigInteger("42debb9da5b3d88cc956e08787ec3f3a09bba5f48b889a74aaf53174aa0fbe7e3c5b8fcd7a53bef563b0e98560328960a9517f4014d3325fc7962bf1e049370d76d1314a76137e792f3f0db859d095e4a5b932024f079ecf2ef09c797452b0770e1350782ed57ddf794979dcef23cb96f183061965c4ebc93c9c71c56b925955a75f94cccf1449ac43d586d0beee43251b0b2287349d68de0d144403f13e802f4146d882e057af19b6f6275c6676c8fa0e3ca2713a3257fd1b27d0639f695e347d8d1cf9ac819a26ca9b04cb0eb9b7b035988d15bbac65212a55239cfc7e58fae38d7250ab9991ffbc97134025fe8ce04c4399ad96569be91a546f4978693c7a", 16), new c0(h.d("b0b4417601b59cbc9d8ac8f935cadaec4f5fbb2f23785609ae466748d9b5a536"), 497));
        k(b.f34668e, zVar, zVar2, zVar3, zVar4);
        k(b.f34667d, q(zVar), q(zVar2), q(zVar3), q(zVar4));
    }

    private n() {
    }

    private static void a(Permission permission) {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            AccessController.doPrivileged(new a(securityManager, permission));
        }
    }

    private static int b(int i10) {
        if (i10 <= 1024) {
            return 160;
        }
        if (i10 <= 2048) {
            return p1.f96724s4;
        }
        if (i10 <= 3072) {
            return 256;
        }
        return i10 <= 7680 ? 384 : 512;
    }

    public static <T> T[] c(b bVar) {
        a(f34657a);
        j(bVar);
        return (Object[]) f34661e.remove(bVar.f34669a);
    }

    public static <T> T[] d(b bVar) {
        a(f34658b);
        return j(bVar);
    }

    public static <T> T e(b bVar) {
        T[] m10 = m(bVar);
        if (m10 != null) {
            return m10[0];
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0012, code lost:
        if (f34663g != null) goto L_0x0016;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0014, code lost:
        f34663g = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0016, code lost:
        r1 = f34663g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0018, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0019, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000a, code lost:
        r1 = new java.security.SecureRandom();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000f, code lost:
        monitor-enter(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.security.SecureRandom f() {
        /*
            java.lang.Object r0 = f34662f
            monitor-enter(r0)
            java.security.SecureRandom r1 = f34663g     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return r1
        L_0x0009:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            java.security.SecureRandom r1 = new java.security.SecureRandom
            r1.<init>()
            monitor-enter(r0)
            java.security.SecureRandom r2 = f34663g     // Catch:{ all -> 0x001a }
            if (r2 != 0) goto L_0x0016
            f34663g = r1     // Catch:{ all -> 0x001a }
        L_0x0016:
            java.security.SecureRandom r1 = f34663g     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return r1
        L_0x001a:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1
        L_0x001d:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.n.f():java.security.SecureRandom");
    }

    public static SecureRandom g(SecureRandom secureRandom) {
        return secureRandom == null ? f() : secureRandom;
    }

    public static <T> T h(b bVar, int i10) {
        T[] m10 = m(bVar);
        if (m10 == null) {
            return null;
        }
        int i11 = 0;
        if (bVar.f34670b.isAssignableFrom(q.class)) {
            while (i11 != m10.length) {
                T t10 = (q) m10[i11];
                if (t10.f().bitLength() == i10) {
                    return t10;
                }
                i11++;
            }
        } else if (bVar.f34670b.isAssignableFrom(z.class)) {
            while (i11 != m10.length) {
                T t11 = (z) m10[i11];
                if (t11.b().bitLength() == i10) {
                    return t11;
                }
                i11++;
            }
        }
        return null;
    }

    public static <T> T[] i(b bVar) {
        Object[] m10 = m(bVar);
        if (m10 == null) {
            return null;
        }
        return (Object[]) m10.clone();
    }

    private static Object[] j(b bVar) {
        ThreadLocal<Map<String, Object[]>> threadLocal = f34660d;
        Map map = threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
        }
        return (Object[]) map.remove(bVar.f34669a);
    }

    private static <T> void k(b bVar, T... tArr) {
        if (bVar.f34670b.isAssignableFrom(tArr[0].getClass())) {
            l(bVar, tArr);
            f34661e.put(bVar.f34669a, tArr);
            return;
        }
        throw new IllegalArgumentException("Bad property value passed");
    }

    private static <T> void l(b bVar, T[] tArr) {
        ThreadLocal<Map<String, Object[]>> threadLocal = f34660d;
        Map map = threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
        }
        map.put(bVar.f34669a, tArr);
    }

    private static Object[] m(b bVar) {
        Map<String, Object[]> map = f34660d.get();
        if (map == null || !map.containsKey(bVar.f34669a)) {
            map = f34661e;
        }
        return map.get(bVar.f34669a);
    }

    public static <T> void n(b bVar, T... tArr) {
        a(f34657a);
        k(bVar, (Object[]) tArr.clone());
    }

    public static void o(SecureRandom secureRandom) {
        a(f34659c);
        synchronized (f34662f) {
            f34663g = secureRandom;
        }
    }

    public static <T> void p(b bVar, T... tArr) {
        a(f34658b);
        if (bVar.f34670b.isAssignableFrom(tArr[0].getClass())) {
            l(bVar, (Object[]) tArr.clone());
            return;
        }
        throw new IllegalArgumentException("Bad property value passed");
    }

    private static q q(z zVar) {
        return new q(zVar.b(), zVar.a(), zVar.c(), b(zVar.b().bitLength()), 0, (BigInteger) null, new v(zVar.d().b(), zVar.d().a()));
    }
}
