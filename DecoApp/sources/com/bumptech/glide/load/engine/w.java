package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.e;
import com.bumptech.glide.load.model.o;
import java.io.IOException;
import java.util.List;

class w implements e, e.a {

    /* renamed from: h  reason: collision with root package name */
    private static final String f19093h = "SourceGenerator";

    /* renamed from: a  reason: collision with root package name */
    private final f<?> f19094a;

    /* renamed from: b  reason: collision with root package name */
    private final e.a f19095b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f19096c;

    /* renamed from: d  reason: collision with root package name */
    private volatile b f19097d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Object f19098e;

    /* renamed from: f  reason: collision with root package name */
    private volatile o.a<?> f19099f;

    /* renamed from: g  reason: collision with root package name */
    private volatile c f19100g;

    class a implements d.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o.a f19101a;

        a(o.a aVar) {
            this.f19101a = aVar;
        }

        public void c(@NonNull Exception exc) {
            if (w.this.f(this.f19101a)) {
                w.this.i(this.f19101a, exc);
            }
        }

        public void d(@Nullable Object obj) {
            if (w.this.f(this.f19101a)) {
                w.this.h(this.f19101a, obj);
            }
        }
    }

    w(f<?> fVar, e.a aVar) {
        this.f19094a = fVar;
        this.f19095b = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00e0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean d(java.lang.Object r12) throws java.io.IOException {
        /*
            r11 = this;
            java.lang.String r0 = "SourceGenerator"
            long r1 = com.bumptech.glide.util.i.b()
            r3 = 0
            com.bumptech.glide.load.engine.f<?> r4 = r11.f19094a     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.data.e r4 = r4.o(r12)     // Catch:{ all -> 0x00dd }
            java.lang.Object r5 = r4.a()     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.f<?> r6 = r11.f19094a     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.a r6 = r6.q(r5)     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.d r7 = new com.bumptech.glide.load.engine.d     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.f<?> r8 = r11.f19094a     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.f r8 = r8.k()     // Catch:{ all -> 0x00dd }
            r7.<init>(r6, r5, r8)     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.c r5 = new com.bumptech.glide.load.engine.c     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.model.o$a<?> r8 = r11.f19099f     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.c r8 = r8.f19174a     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.f<?> r9 = r11.f19094a     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.c r9 = r9.p()     // Catch:{ all -> 0x00dd }
            r5.<init>(r8, r9)     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.f<?> r8 = r11.f19094a     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.cache.a r8 = r8.d()     // Catch:{ all -> 0x00dd }
            r8.a(r5, r7)     // Catch:{ all -> 0x00dd }
            r7 = 2
            boolean r7 = android.util.Log.isLoggable(r0, r7)     // Catch:{ all -> 0x00dd }
            java.lang.String r9 = ", data: "
            if (r7 == 0) goto L_0x0071
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00dd }
            r7.<init>()     // Catch:{ all -> 0x00dd }
            java.lang.String r10 = "Finished encoding source to cache, key: "
            r7.append(r10)     // Catch:{ all -> 0x00dd }
            r7.append(r5)     // Catch:{ all -> 0x00dd }
            r7.append(r9)     // Catch:{ all -> 0x00dd }
            r7.append(r12)     // Catch:{ all -> 0x00dd }
            java.lang.String r10 = ", encoder: "
            r7.append(r10)     // Catch:{ all -> 0x00dd }
            r7.append(r6)     // Catch:{ all -> 0x00dd }
            java.lang.String r6 = ", duration: "
            r7.append(r6)     // Catch:{ all -> 0x00dd }
            double r1 = com.bumptech.glide.util.i.a(r1)     // Catch:{ all -> 0x00dd }
            r7.append(r1)     // Catch:{ all -> 0x00dd }
            java.lang.String r1 = r7.toString()     // Catch:{ all -> 0x00dd }
            android.util.Log.v(r0, r1)     // Catch:{ all -> 0x00dd }
        L_0x0071:
            java.io.File r1 = r8.b(r5)     // Catch:{ all -> 0x00dd }
            r2 = 1
            if (r1 == 0) goto L_0x0093
            r11.f19100g = r5     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.b r12 = new com.bumptech.glide.load.engine.b     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.model.o$a<?> r0 = r11.f19099f     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.c r0 = r0.f19174a     // Catch:{ all -> 0x00dd }
            java.util.List r0 = java.util.Collections.singletonList(r0)     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.f<?> r1 = r11.f19094a     // Catch:{ all -> 0x00dd }
            r12.<init>(r0, r1, r11)     // Catch:{ all -> 0x00dd }
            r11.f19097d = r12     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.model.o$a<?> r12 = r11.f19099f
            com.bumptech.glide.load.data.d<Data> r12 = r12.f19176c
            r12.b()
            return r2
        L_0x0093:
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x00dd }
            if (r1 == 0) goto L_0x00bb
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00dd }
            r1.<init>()     // Catch:{ all -> 0x00dd }
            java.lang.String r5 = "Attempt to write: "
            r1.append(r5)     // Catch:{ all -> 0x00dd }
            com.bumptech.glide.load.engine.c r5 = r11.f19100g     // Catch:{ all -> 0x00dd }
            r1.append(r5)     // Catch:{ all -> 0x00dd }
            r1.append(r9)     // Catch:{ all -> 0x00dd }
            r1.append(r12)     // Catch:{ all -> 0x00dd }
            java.lang.String r12 = " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly..."
            r1.append(r12)     // Catch:{ all -> 0x00dd }
            java.lang.String r12 = r1.toString()     // Catch:{ all -> 0x00dd }
            android.util.Log.d(r0, r12)     // Catch:{ all -> 0x00dd }
        L_0x00bb:
            com.bumptech.glide.load.engine.e$a r12 = r11.f19095b     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.model.o$a<?> r0 = r11.f19099f     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.c r5 = r0.f19174a     // Catch:{ all -> 0x00da }
            java.lang.Object r6 = r4.a()     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.model.o$a<?> r0 = r11.f19099f     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.data.d<Data> r7 = r0.f19176c     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.model.o$a<?> r0 = r11.f19099f     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.data.d<Data> r0 = r0.f19176c     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.DataSource r8 = r0.e()     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.model.o$a<?> r0 = r11.f19099f     // Catch:{ all -> 0x00da }
            com.bumptech.glide.load.c r9 = r0.f19174a     // Catch:{ all -> 0x00da }
            r4 = r12
            r4.g(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x00da }
            return r3
        L_0x00da:
            r12 = move-exception
            r3 = r2
            goto L_0x00de
        L_0x00dd:
            r12 = move-exception
        L_0x00de:
            if (r3 != 0) goto L_0x00e7
            com.bumptech.glide.load.model.o$a<?> r0 = r11.f19099f
            com.bumptech.glide.load.data.d<Data> r0 = r0.f19176c
            r0.b()
        L_0x00e7:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.w.d(java.lang.Object):boolean");
    }

    private boolean e() {
        return this.f19096c < this.f19094a.g().size();
    }

    private void j(o.a<?> aVar) {
        this.f19099f.f19176c.f(this.f19094a.l(), new a(aVar));
    }

    public void a(c cVar, Exception exc, d<?> dVar, DataSource dataSource) {
        this.f19095b.a(cVar, exc, dVar, this.f19099f.f19176c.e());
    }

    public boolean b() {
        if (this.f19098e != null) {
            Object obj = this.f19098e;
            this.f19098e = null;
            try {
                if (!d(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable(f19093h, 3)) {
                    Log.d(f19093h, "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f19097d != null && this.f19097d.b()) {
            return true;
        }
        this.f19097d = null;
        this.f19099f = null;
        boolean z10 = false;
        while (!z10 && e()) {
            List<o.a<?>> g10 = this.f19094a.g();
            int i10 = this.f19096c;
            this.f19096c = i10 + 1;
            this.f19099f = g10.get(i10);
            if (this.f19099f != null && (this.f19094a.e().c(this.f19099f.f19176c.e()) || this.f19094a.u(this.f19099f.f19176c.a()))) {
                j(this.f19099f);
                z10 = true;
            }
        }
        return z10;
    }

    public void c() {
        throw new UnsupportedOperationException();
    }

    public void cancel() {
        o.a<?> aVar = this.f19099f;
        if (aVar != null) {
            aVar.f19176c.cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean f(o.a<?> aVar) {
        o.a<?> aVar2 = this.f19099f;
        return aVar2 != null && aVar2 == aVar;
    }

    public void g(c cVar, Object obj, d<?> dVar, DataSource dataSource, c cVar2) {
        this.f19095b.g(cVar, obj, dVar, this.f19099f.f19176c.e(), cVar);
    }

    /* access modifiers changed from: package-private */
    public void h(o.a<?> aVar, Object obj) {
        h e10 = this.f19094a.e();
        if (obj == null || !e10.c(aVar.f19176c.e())) {
            e.a aVar2 = this.f19095b;
            c cVar = aVar.f19174a;
            d<Data> dVar = aVar.f19176c;
            aVar2.g(cVar, obj, dVar, dVar.e(), this.f19100g);
            return;
        }
        this.f19098e = obj;
        this.f19095b.c();
    }

    /* access modifiers changed from: package-private */
    public void i(o.a<?> aVar, @NonNull Exception exc) {
        e.a aVar2 = this.f19095b;
        c cVar = this.f19100g;
        d<Data> dVar = aVar.f19176c;
        aVar2.a(cVar, exc, dVar, dVar.e());
    }
}
