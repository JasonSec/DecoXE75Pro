package jcifs.smb;

import java.net.MalformedURLException;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.e;
import tl.r;

class z implements e<a0> {

    /* renamed from: e  reason: collision with root package name */
    private static final Logger f92098e = LoggerFactory.getLogger((Class<?>) z.class);

    /* renamed from: a  reason: collision with root package name */
    private final Iterator<j> f92099a;

    /* renamed from: b  reason: collision with root package name */
    private final r f92100b;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f92101c;

    /* renamed from: d  reason: collision with root package name */
    private a0 f92102d = c();

    public z(a0 a0Var, Iterator<j> it2, r rVar) {
        this.f92101c = a0Var;
        this.f92099a = it2;
        this.f92100b = rVar;
    }

    private a0 a(j jVar) throws MalformedURLException {
        return new c0(this.f92101c, jVar.getName(), false, jVar.getType(), 17, 0, 0, 0, 0);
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
            java.util.Iterator<jcifs.smb.j> r0 = r4.f92099a
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L_0x004e
            java.util.Iterator<jcifs.smb.j> r0 = r4.f92099a
            java.lang.Object r0 = r0.next()
            jcifs.smb.j r0 = (jcifs.smb.j) r0
            tl.r r1 = r4.f92100b
            java.lang.String r2 = "Failed to create child URL"
            if (r1 != 0) goto L_0x001b
            tl.a0 r0 = r4.a(r0)     // Catch:{ MalformedURLException -> 0x0041 }
            return r0
        L_0x001b:
            tl.a0 r0 = r4.a(r0)     // Catch:{ CIFSException -> 0x0045 }
            tl.r r1 = r4.f92100b     // Catch:{ all -> 0x0033 }
            boolean r1 = r1.a(r0)     // Catch:{ all -> 0x0033 }
            if (r1 != 0) goto L_0x002d
            if (r0 == 0) goto L_0x0000
            r0.close()     // Catch:{ CIFSException -> 0x0045 }
            goto L_0x0000
        L_0x002d:
            if (r0 == 0) goto L_0x0032
            r0.close()     // Catch:{ CIFSException -> 0x0045 }
        L_0x0032:
            return r0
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
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x0045 }
        L_0x0040:
            throw r3     // Catch:{ CIFSException -> 0x0045 }
        L_0x0041:
            r0 = move-exception
            org.slf4j.Logger r1 = f92098e
            goto L_0x004a
        L_0x0045:
            r0 = move-exception
            org.slf4j.Logger r1 = f92098e
            java.lang.String r2 = "Failed to apply filter"
        L_0x004a:
            r1.error((java.lang.String) r2, (java.lang.Throwable) r0)
            goto L_0x0000
        L_0x004e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.z.c():tl.a0");
    }

    public void close() {
        this.f92102d = null;
    }

    /* renamed from: e */
    public a0 next() {
        a0 a0Var = this.f92102d;
        this.f92102d = c();
        return a0Var;
    }

    public boolean hasNext() {
        return this.f92102d != null;
    }

    public void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
