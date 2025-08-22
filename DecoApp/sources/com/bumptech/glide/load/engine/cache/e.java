package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.b;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.cache.a;
import java.io.File;
import java.io.IOException;

public class e implements a {

    /* renamed from: f  reason: collision with root package name */
    private static final String f18842f = "DiskLruCacheWrapper";

    /* renamed from: g  reason: collision with root package name */
    private static final int f18843g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f18844h = 1;

    /* renamed from: i  reason: collision with root package name */
    private static e f18845i;

    /* renamed from: a  reason: collision with root package name */
    private final m f18846a;

    /* renamed from: b  reason: collision with root package name */
    private final File f18847b;

    /* renamed from: c  reason: collision with root package name */
    private final long f18848c;

    /* renamed from: d  reason: collision with root package name */
    private final c f18849d = new c();

    /* renamed from: e  reason: collision with root package name */
    private b f18850e;

    @Deprecated
    protected e(File file, long j10) {
        this.f18847b = file;
        this.f18848c = j10;
        this.f18846a = new m();
    }

    public static a d(File file, long j10) {
        return new e(file, j10);
    }

    @Deprecated
    public static synchronized a e(File file, long j10) {
        e eVar;
        synchronized (e.class) {
            if (f18845i == null) {
                f18845i = new e(file, j10);
            }
            eVar = f18845i;
        }
        return eVar;
    }

    private synchronized b f() throws IOException {
        if (this.f18850e == null) {
            this.f18850e = b.P(this.f18847b, 1, 1, this.f18848c);
        }
        return this.f18850e;
    }

    private synchronized void g() {
        this.f18850e = null;
    }

    public void a(c cVar, a.b bVar) {
        b.c B;
        String b10 = this.f18846a.b(cVar);
        this.f18849d.a(b10);
        try {
            if (Log.isLoggable(f18842f, 2)) {
                Log.v(f18842f, "Put: Obtained: " + b10 + " for for Key: " + cVar);
            }
            try {
                b f10 = f();
                if (f10.F(b10) == null) {
                    B = f10.B(b10);
                    if (B != null) {
                        if (bVar.a(B.f(0))) {
                            B.e();
                        }
                        B.b();
                        this.f18849d.b(b10);
                        return;
                    }
                    throw new IllegalStateException("Had two simultaneous puts for: " + b10);
                }
            } catch (IOException e10) {
                if (Log.isLoggable(f18842f, 5)) {
                    Log.w(f18842f, "Unable to put to disk cache", e10);
                }
            } catch (Throwable th2) {
                B.b();
                throw th2;
            }
        } finally {
            this.f18849d.b(b10);
        }
    }

    public File b(c cVar) {
        String b10 = this.f18846a.b(cVar);
        if (Log.isLoggable(f18842f, 2)) {
            Log.v(f18842f, "Get: Obtained: " + b10 + " for for Key: " + cVar);
        }
        try {
            b.e F = f().F(b10);
            if (F != null) {
                return F.b(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable(f18842f, 5)) {
                return null;
            }
            Log.w(f18842f, "Unable to get from disk cache", e10);
            return null;
        }
    }

    public void c(c cVar) {
        try {
            f().l0(this.f18846a.b(cVar));
        } catch (IOException e10) {
            if (Log.isLoggable(f18842f, 5)) {
                Log.w(f18842f, "Unable to delete from disk cache", e10);
            }
        }
    }

    public synchronized void clear() {
        try {
            f().delete();
        } catch (IOException e10) {
            try {
                if (Log.isLoggable(f18842f, 5)) {
                    Log.w(f18842f, "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            } catch (Throwable th2) {
                g();
                throw th2;
            }
        }
        g();
    }
}
