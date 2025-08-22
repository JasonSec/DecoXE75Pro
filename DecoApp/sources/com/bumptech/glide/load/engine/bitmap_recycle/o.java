package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.n;
import java.util.NavigableMap;

@RequiresApi(19)
final class o implements l {

    /* renamed from: d  reason: collision with root package name */
    private static final int f18821d = 8;

    /* renamed from: a  reason: collision with root package name */
    private final b f18822a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Bitmap> f18823b = new h<>();

    /* renamed from: c  reason: collision with root package name */
    private final NavigableMap<Integer, Integer> f18824c = new PrettyPrintTreeMap();

    @VisibleForTesting
    static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f18825a;

        /* renamed from: b  reason: collision with root package name */
        int f18826b;

        a(b bVar) {
            this.f18825a = bVar;
        }

        public void a() {
            this.f18825a.c(this);
        }

        public void b(int i10) {
            this.f18826b = i10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.f18826b == ((a) obj).f18826b;
        }

        public int hashCode() {
            return this.f18826b;
        }

        public String toString() {
            return o.g(this.f18826b);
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

        public a e(int i10) {
            a aVar = (a) super.b();
            aVar.b(i10);
            return aVar;
        }
    }

    o() {
    }

    private void f(Integer num) {
        Integer num2 = this.f18824c.get(num);
        if (num2.intValue() == 1) {
            this.f18824c.remove(num);
        } else {
            this.f18824c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    static String g(int i10) {
        return "[" + i10 + "]";
    }

    private static String h(Bitmap bitmap) {
        return g(n.h(bitmap));
    }

    public String a(Bitmap bitmap) {
        return h(bitmap);
    }

    public String b(int i10, int i11, Bitmap.Config config) {
        return g(n.g(i10, i11, config));
    }

    public int c(Bitmap bitmap) {
        return n.h(bitmap);
    }

    public void d(Bitmap bitmap) {
        a e10 = this.f18822a.e(n.h(bitmap));
        this.f18823b.d(e10, bitmap);
        Integer num = this.f18824c.get(Integer.valueOf(e10.f18826b));
        NavigableMap<Integer, Integer> navigableMap = this.f18824c;
        Integer valueOf = Integer.valueOf(e10.f18826b);
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        navigableMap.put(valueOf, Integer.valueOf(i10));
    }

    @Nullable
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        int g10 = n.g(i10, i11, config);
        a e10 = this.f18822a.e(g10);
        Integer ceilingKey = this.f18824c.ceilingKey(Integer.valueOf(g10));
        if (!(ceilingKey == null || ceilingKey.intValue() == g10 || ceilingKey.intValue() > g10 * 8)) {
            this.f18822a.c(e10);
            e10 = this.f18822a.e(ceilingKey.intValue());
        }
        Bitmap a10 = this.f18823b.a(e10);
        if (a10 != null) {
            a10.reconfigure(i10, i11, config);
            f(ceilingKey);
        }
        return a10;
    }

    @Nullable
    public Bitmap removeLast() {
        Bitmap f10 = this.f18823b.f();
        if (f10 != null) {
            f(Integer.valueOf(n.h(f10)));
        }
        return f10;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f18823b + "\n  SortedSizes" + this.f18824c;
    }
}
