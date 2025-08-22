package jcifs.smb;

import jcifs.CIFSException;
import jcifs.internal.smb1.net.a;
import jcifs.internal.smb1.net.b;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.b0;
import tl.e;
import tl.s;

public class o implements e<j> {

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f91937i = LoggerFactory.getLogger((Class<?>) o.class);

    /* renamed from: a  reason: collision with root package name */
    private final a f91938a;

    /* renamed from: b  reason: collision with root package name */
    private final b f91939b;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f91940c;

    /* renamed from: d  reason: collision with root package name */
    private final y0 f91941d;

    /* renamed from: e  reason: collision with root package name */
    private final s f91942e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f91943f;

    /* renamed from: g  reason: collision with root package name */
    private int f91944g;

    /* renamed from: h  reason: collision with root package name */
    private j f91945h;

    public o(c0 c0Var, y0 y0Var, String str, int i10, s sVar) throws CIFSException {
        b bVar;
        this.f91940c = c0Var;
        this.f91942e = sVar;
        b0 D2 = c0Var.D2();
        boolean z10 = D2.getType() == 2;
        this.f91943f = z10;
        if (D2.l().getHost().isEmpty()) {
            this.f91938a = new a(y0Var.b(), y0Var.x2(), Integer.MIN_VALUE);
            bVar = new b(y0Var.b());
        } else if (z10) {
            this.f91938a = new a(y0Var.b(), D2.l().getHost(), -1);
            bVar = new b(y0Var.b());
        } else {
            throw new SmbException("The requested list operations is invalid: " + D2.l());
        }
        this.f91939b = bVar;
        this.f91941d = y0Var.a();
        try {
            this.f91945h = j();
        } catch (Exception e10) {
            this.f91941d.release();
            throw e10;
        }
    }

    private j a() throws CIFSException {
        int g12 = this.f91939b.i1() == 234 ? this.f91939b.g1() - 1 : this.f91939b.g1();
        while (this.f91944g < g12) {
            j[] h12 = this.f91939b.h1();
            int i10 = this.f91944g;
            j jVar = h12[i10];
            this.f91944g = i10 + 1;
            if (g(jVar)) {
                return jVar;
            }
        }
        if (!this.f91943f || this.f91939b.i1() != 234) {
            return null;
        }
        this.f91938a.m1(0, this.f91939b.y1());
        this.f91939b.reset();
        this.f91938a.q1(jcifs.internal.smb1.trans.a.f91199i2);
        this.f91941d.h(this.f91938a, this.f91939b, new RequestParam[0]);
        c();
        this.f91944g = 0;
        return a();
    }

    private void c() throws SmbException {
        int i12 = this.f91939b.i1();
        if (i12 == 2184) {
            throw new SmbUnsupportedOperationException();
        } else if (i12 != 0 && i12 != 234) {
            throw new SmbException(i12, true);
        }
    }

    private void e() {
        this.f91941d.release();
        this.f91945h = null;
    }

    private final boolean g(j jVar) {
        String name = jVar.getName();
        s sVar = this.f91942e;
        if (sVar == null) {
            return true;
        }
        try {
            return sVar.a(this.f91940c, name);
        } catch (CIFSException e10) {
            f91937i.error("Failed to apply name filter", (Throwable) e10);
            return false;
        }
    }

    private j j() throws CIFSException {
        this.f91941d.h(this.f91938a, this.f91939b, new RequestParam[0]);
        c();
        j a10 = a();
        if (a10 == null) {
            e();
        }
        return a10;
    }

    public void close() throws CIFSException {
        if (this.f91945h != null) {
            e();
        }
    }

    /* renamed from: h */
    public j next() {
        j jVar = this.f91945h;
        try {
            j a10 = a();
            if (a10 == null) {
                e();
                return jVar;
            }
            this.f91945h = a10;
            return jVar;
        } catch (CIFSException e10) {
            f91937i.warn("Enumeration failed", (Throwable) e10);
            this.f91945h = null;
        }
    }

    public boolean hasNext() {
        return this.f91945h != null;
    }

    public void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
