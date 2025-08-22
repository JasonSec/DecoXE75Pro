package jcifs.smb;

import java.net.MalformedURLException;
import jcifs.CIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.e;
import tl.r;

abstract class k implements e<a0> {

    /* renamed from: e  reason: collision with root package name */
    private static final Logger f91890e = LoggerFactory.getLogger((Class<?>) k.class);

    /* renamed from: a  reason: collision with root package name */
    private final e<j> f91891a;

    /* renamed from: b  reason: collision with root package name */
    private final r f91892b;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f91893c;

    /* renamed from: d  reason: collision with root package name */
    private a0 f91894d = c();

    public k(a0 a0Var, e<j> eVar, r rVar) {
        this.f91893c = a0Var;
        this.f91891a = eVar;
        this.f91892b = rVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0036, code lost:
        if (r0 != null) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0040, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private tl.a0 c() {
        /*
            r4 = this;
        L_0x0000:
            tl.e<jcifs.smb.j> r0 = r4.f91891a
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L_0x004e
            tl.e<jcifs.smb.j> r0 = r4.f91891a
            java.lang.Object r0 = r0.next()
            jcifs.smb.j r0 = (jcifs.smb.j) r0
            tl.r r1 = r4.f91892b
            java.lang.String r2 = "Failed to create child URL"
            if (r1 != 0) goto L_0x001b
            tl.a0 r0 = r4.a(r0)     // Catch:{ MalformedURLException -> 0x0047 }
            return r0
        L_0x001b:
            tl.a0 r0 = r4.a(r0)     // Catch:{ CIFSException -> 0x0041 }
            tl.r r1 = r4.f91892b     // Catch:{ all -> 0x0033 }
            boolean r1 = r1.a(r0)     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x002d
            if (r0 == 0) goto L_0x002c
            r0.close()     // Catch:{ CIFSException -> 0x0041 }
        L_0x002c:
            return r0
        L_0x002d:
            if (r0 == 0) goto L_0x0000
            r0.close()     // Catch:{ CIFSException -> 0x0041 }
            goto L_0x0000
        L_0x0033:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0035 }
        L_0x0035:
            r3 = move-exception
            if (r0 == 0) goto L_0x0040
            r0.close()     // Catch:{ all -> 0x003c }
            goto L_0x0040
        L_0x003c:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x0041 }
        L_0x0040:
            throw r3     // Catch:{ CIFSException -> 0x0041 }
        L_0x0041:
            r0 = move-exception
            org.slf4j.Logger r1 = f91890e
            java.lang.String r2 = "Filter failed"
            goto L_0x004a
        L_0x0047:
            r0 = move-exception
            org.slf4j.Logger r1 = f91890e
        L_0x004a:
            r1.error((java.lang.String) r2, (java.lang.Throwable) r0)
            goto L_0x0000
        L_0x004e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.k.c():tl.a0");
    }

    /* access modifiers changed from: protected */
    public abstract a0 a(j jVar) throws MalformedURLException;

    public void close() throws CIFSException {
        this.f91891a.close();
    }

    /* access modifiers changed from: protected */
    public final a0 e() {
        return this.f91893c;
    }

    /* renamed from: g */
    public a0 next() {
        a0 a0Var = this.f91894d;
        this.f91894d = c();
        return a0Var;
    }

    public boolean hasNext() {
        return this.f91894d != null;
    }

    public void remove() {
        this.f91891a.remove();
    }
}
