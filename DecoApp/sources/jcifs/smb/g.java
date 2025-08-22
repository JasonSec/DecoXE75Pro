package jcifs.smb;

import com.alibaba.android.arouter.utils.b;
import jcifs.CIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.e;
import tl.s;

public abstract class g implements e<j> {

    /* renamed from: i  reason: collision with root package name */
    private static final Logger f91846i = LoggerFactory.getLogger((Class<?>) g.class);

    /* renamed from: a  reason: collision with root package name */
    private final y0 f91847a;

    /* renamed from: b  reason: collision with root package name */
    private final s f91848b;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f91849c;

    /* renamed from: d  reason: collision with root package name */
    private final String f91850d;

    /* renamed from: e  reason: collision with root package name */
    private final int f91851e;

    /* renamed from: f  reason: collision with root package name */
    private j f91852f;

    /* renamed from: g  reason: collision with root package name */
    private int f91853g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f91854h = false;

    public g(y0 y0Var, a0 a0Var, String str, s sVar, int i10) throws CIFSException {
        this.f91849c = a0Var;
        this.f91850d = str;
        this.f91848b = sVar;
        this.f91851e = i10;
        this.f91847a = y0Var.a();
        try {
            j z10 = z();
            this.f91852f = z10;
            if (z10 == null) {
                c();
            }
        } catch (Exception e10) {
            c();
            throw e10;
        }
    }

    private final boolean h(j jVar) {
        int hashCode;
        String name = jVar.getName();
        if (name.length() < 3 && (((hashCode = name.hashCode()) == c0.f91774p || hashCode == c0.f91775q) && (name.equals(b.f17338h) || name.equals("..")))) {
            return false;
        }
        s sVar = this.f91848b;
        if (sVar == null) {
            return true;
        }
        try {
            return sVar.a(this.f91849c, name);
        } catch (CIFSException e10) {
            f91846i.error("Failed to apply name filter", (Throwable) e10);
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public final j a(boolean z10) throws CIFSException {
        j jVar;
        j[] l10 = l();
        do {
            int i10 = this.f91853g;
            if (i10 < l10.length) {
                jVar = l10[i10];
                this.f91853g = i10 + 1;
            } else if (z10 || x()) {
                return null;
            } else {
                if (!g()) {
                    c();
                    return null;
                }
                this.f91853g = 0;
                return a(true);
            }
        } while (!h(jVar));
        return jVar;
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: protected */
    public synchronized void c() throws CIFSException {
        if (!this.f91854h) {
            this.f91854h = true;
            try {
                e();
                this.f91852f = null;
                this.f91847a.release();
            } catch (Throwable th2) {
                this.f91852f = null;
                this.f91847a.release();
                throw th2;
            }
        }
    }

    public void close() throws CIFSException {
        if (this.f91852f != null) {
            c();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void e() throws CIFSException;

    /* access modifiers changed from: protected */
    public abstract boolean g() throws CIFSException;

    public boolean hasNext() {
        return this.f91852f != null;
    }

    public final a0 j() {
        return this.f91849c;
    }

    /* access modifiers changed from: protected */
    public abstract j[] l();

    public final int m() {
        return this.f91851e;
    }

    public final y0 q() {
        return this.f91847a;
    }

    public final String r() {
        return this.f91850d;
    }

    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    /* access modifiers changed from: protected */
    public abstract boolean x();

    /* renamed from: y */
    public j next() {
        j jVar = this.f91852f;
        try {
            j a10 = a(false);
            if (a10 == null) {
                c();
                return jVar;
            }
            this.f91852f = a10;
            return jVar;
        } catch (CIFSException e10) {
            f91846i.warn("Enumeration failed", (Throwable) e10);
            this.f91852f = null;
            try {
                c();
            } catch (CIFSException unused) {
                f91846i.debug("Failed to close enum", (Throwable) e10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract j z() throws CIFSException;
}
