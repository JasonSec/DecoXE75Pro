package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.n;

class c implements l {

    /* renamed from: a  reason: collision with root package name */
    private final b f18767a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Bitmap> f18768b = new h<>();

    @VisibleForTesting
    static class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f18769a;

        /* renamed from: b  reason: collision with root package name */
        private int f18770b;

        /* renamed from: c  reason: collision with root package name */
        private int f18771c;

        /* renamed from: d  reason: collision with root package name */
        private Bitmap.Config f18772d;

        public a(b bVar) {
            this.f18769a = bVar;
        }

        public void a() {
            this.f18769a.c(this);
        }

        public void b(int i10, int i11, Bitmap.Config config) {
            this.f18770b = i10;
            this.f18771c = i11;
            this.f18772d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f18770b == aVar.f18770b && this.f18771c == aVar.f18771c && this.f18772d == aVar.f18772d;
        }

        public int hashCode() {
            int i10 = ((this.f18770b * 31) + this.f18771c) * 31;
            Bitmap.Config config = this.f18772d;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return c.f(this.f18770b, this.f18771c, this.f18772d);
        }
    }

    @VisibleForTesting
    static class b extends d<a> {
        b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public a a() {
            return new a(this);
        }

        /* access modifiers changed from: package-private */
        public a e(int i10, int i11, Bitmap.Config config) {
            a aVar = (a) b();
            aVar.b(i10, i11, config);
            return aVar;
        }
    }

    c() {
    }

    static String f(int i10, int i11, Bitmap.Config config) {
        return "[" + i10 + "x" + i11 + "], " + config;
    }

    private static String g(Bitmap bitmap) {
        return f(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    public String a(Bitmap bitmap) {
        return g(bitmap);
    }

    public String b(int i10, int i11, Bitmap.Config config) {
        return f(i10, i11, config);
    }

    public int c(Bitmap bitmap) {
        return n.h(bitmap);
    }

    public void d(Bitmap bitmap) {
        this.f18768b.d(this.f18767a.e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        return this.f18768b.a(this.f18767a.e(i10, i11, config));
    }

    public Bitmap removeLast() {
        return this.f18768b.f();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f18768b;
    }
}
