package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.tracing.b;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.module.c;
import com.bumptech.glide.util.h;
import java.util.List;

final class j {

    class a implements h.b<Registry> {

        /* renamed from: a  reason: collision with root package name */
        private boolean f18586a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f18587b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f18588c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ com.bumptech.glide.module.a f18589d;

        a(c cVar, List list, com.bumptech.glide.module.a aVar) {
            this.f18587b = cVar;
            this.f18588c = list;
            this.f18589d = aVar;
        }

        /* renamed from: a */
        public Registry get() {
            if (!this.f18586a) {
                b.c("Glide registry");
                this.f18586a = true;
                try {
                    return j.a(this.f18587b, this.f18588c, this.f18589d);
                } finally {
                    this.f18586a = false;
                    b.f();
                }
            } else {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
        }
    }

    private j() {
    }

    static Registry a(c cVar, List<c> list, @Nullable com.bumptech.glide.module.a aVar) {
        e h10 = cVar.h();
        com.bumptech.glide.load.engine.bitmap_recycle.b g10 = cVar.g();
        Context applicationContext = cVar.k().getApplicationContext();
        f g11 = cVar.k().g();
        Registry registry = new Registry();
        b(applicationContext, registry, h10, g10, g11);
        c(applicationContext, cVar, registry, list, aVar);
        return registry;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0276  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void b(android.content.Context r24, com.bumptech.glide.Registry r25, com.bumptech.glide.load.engine.bitmap_recycle.e r26, com.bumptech.glide.load.engine.bitmap_recycle.b r27, com.bumptech.glide.f r28) {
        /*
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser r4 = new com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser
            r4.<init>()
            r1.t(r4)
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 27
            if (r4 < r5) goto L_0x001e
            com.bumptech.glide.load.resource.bitmap.x r5 = new com.bumptech.glide.load.resource.bitmap.x
            r5.<init>()
            r1.t(r5)
        L_0x001e:
            android.content.res.Resources r5 = r24.getResources()
            java.util.List r6 = r25.g()
            com.bumptech.glide.load.resource.gif.a r7 = new com.bumptech.glide.load.resource.gif.a
            r7.<init>(r0, r6, r2, r3)
            com.bumptech.glide.load.g r8 = com.bumptech.glide.load.resource.bitmap.VideoDecoder.m(r26)
            com.bumptech.glide.load.resource.bitmap.u r9 = new com.bumptech.glide.load.resource.bitmap.u
            java.util.List r10 = r25.g()
            android.util.DisplayMetrics r11 = r5.getDisplayMetrics()
            r9.<init>(r10, r11, r2, r3)
            r10 = 28
            if (r4 < r10) goto L_0x0055
            java.lang.Class<com.bumptech.glide.d$c> r11 = com.bumptech.glide.d.c.class
            r12 = r28
            boolean r11 = r12.b(r11)
            if (r11 == 0) goto L_0x0055
            com.bumptech.glide.load.resource.bitmap.c0 r11 = new com.bumptech.glide.load.resource.bitmap.c0
            r11.<init>()
            com.bumptech.glide.load.resource.bitmap.l r12 = new com.bumptech.glide.load.resource.bitmap.l
            r12.<init>()
            goto L_0x005f
        L_0x0055:
            com.bumptech.glide.load.resource.bitmap.j r12 = new com.bumptech.glide.load.resource.bitmap.j
            r12.<init>(r9)
            com.bumptech.glide.load.resource.bitmap.i0 r11 = new com.bumptech.glide.load.resource.bitmap.i0
            r11.<init>(r9, r3)
        L_0x005f:
            java.lang.String r13 = "Animation"
            java.lang.Class<java.nio.ByteBuffer> r14 = java.nio.ByteBuffer.class
            java.lang.Class<android.graphics.drawable.Drawable> r15 = android.graphics.drawable.Drawable.class
            r16 = r7
            java.lang.Class<java.io.InputStream> r7 = java.io.InputStream.class
            if (r4 < r10) goto L_0x0079
            com.bumptech.glide.load.g r10 = com.bumptech.glide.load.resource.drawable.e.f(r6, r3)
            r1.e(r13, r7, r15, r10)
            com.bumptech.glide.load.g r10 = com.bumptech.glide.load.resource.drawable.e.a(r6, r3)
            r1.e(r13, r14, r15, r10)
        L_0x0079:
            com.bumptech.glide.load.resource.drawable.k r10 = new com.bumptech.glide.load.resource.drawable.k
            r10.<init>(r0)
            r17 = r4
            com.bumptech.glide.load.resource.bitmap.e r4 = new com.bumptech.glide.load.resource.bitmap.e
            r4.<init>(r3)
            com.bumptech.glide.load.resource.transcode.a r0 = new com.bumptech.glide.load.resource.transcode.a
            r0.<init>()
            r28 = r0
            com.bumptech.glide.load.resource.transcode.d r0 = new com.bumptech.glide.load.resource.transcode.d
            r0.<init>()
            r18 = r0
            android.content.ContentResolver r0 = r24.getContentResolver()
            r19 = r0
            com.bumptech.glide.load.model.c r0 = new com.bumptech.glide.load.model.c
            r0.<init>()
            com.bumptech.glide.Registry r0 = r1.a(r14, r0)
            r20 = r10
            com.bumptech.glide.load.model.v r10 = new com.bumptech.glide.load.model.v
            r10.<init>(r3)
            com.bumptech.glide.Registry r0 = r0.a(r7, r10)
            java.lang.String r10 = "Bitmap"
            r21 = r15
            java.lang.Class<android.graphics.Bitmap> r15 = android.graphics.Bitmap.class
            com.bumptech.glide.Registry r0 = r0.e(r10, r14, r15, r12)
            r0.e(r10, r7, r15, r11)
            boolean r0 = com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.c()
            r22 = r13
            java.lang.Class<android.os.ParcelFileDescriptor> r13 = android.os.ParcelFileDescriptor.class
            if (r0 == 0) goto L_0x00cc
            com.bumptech.glide.load.resource.bitmap.e0 r0 = new com.bumptech.glide.load.resource.bitmap.e0
            r0.<init>(r9)
            r1.e(r10, r13, r15, r0)
        L_0x00cc:
            com.bumptech.glide.Registry r0 = r1.e(r10, r13, r15, r8)
            com.bumptech.glide.load.g r9 = com.bumptech.glide.load.resource.bitmap.VideoDecoder.c(r26)
            java.lang.Class<android.content.res.AssetFileDescriptor> r1 = android.content.res.AssetFileDescriptor.class
            com.bumptech.glide.Registry r0 = r0.e(r10, r1, r15, r9)
            com.bumptech.glide.load.model.x$a r9 = com.bumptech.glide.load.model.x.a.a()
            com.bumptech.glide.Registry r0 = r0.d(r15, r15, r9)
            com.bumptech.glide.load.resource.bitmap.k0 r9 = new com.bumptech.glide.load.resource.bitmap.k0
            r9.<init>()
            com.bumptech.glide.Registry r0 = r0.e(r10, r15, r15, r9)
            com.bumptech.glide.Registry r0 = r0.b(r15, r4)
            com.bumptech.glide.load.resource.bitmap.a r9 = new com.bumptech.glide.load.resource.bitmap.a
            r9.<init>((android.content.res.Resources) r5, r12)
            java.lang.String r12 = "BitmapDrawable"
            r23 = r1
            java.lang.Class<android.graphics.drawable.BitmapDrawable> r1 = android.graphics.drawable.BitmapDrawable.class
            com.bumptech.glide.Registry r0 = r0.e(r12, r14, r1, r9)
            com.bumptech.glide.load.resource.bitmap.a r9 = new com.bumptech.glide.load.resource.bitmap.a
            r9.<init>((android.content.res.Resources) r5, r11)
            com.bumptech.glide.Registry r0 = r0.e(r12, r7, r1, r9)
            com.bumptech.glide.load.resource.bitmap.a r9 = new com.bumptech.glide.load.resource.bitmap.a
            r9.<init>((android.content.res.Resources) r5, r8)
            com.bumptech.glide.Registry r0 = r0.e(r12, r13, r1, r9)
            com.bumptech.glide.load.resource.bitmap.b r8 = new com.bumptech.glide.load.resource.bitmap.b
            r8.<init>(r2, r4)
            com.bumptech.glide.Registry r0 = r0.b(r1, r8)
            com.bumptech.glide.load.resource.gif.j r4 = new com.bumptech.glide.load.resource.gif.j
            r8 = r16
            r4.<init>(r6, r8, r3)
            java.lang.Class<com.bumptech.glide.load.resource.gif.c> r6 = com.bumptech.glide.load.resource.gif.c.class
            r9 = r22
            com.bumptech.glide.Registry r0 = r0.e(r9, r7, r6, r4)
            com.bumptech.glide.Registry r0 = r0.e(r9, r14, r6, r8)
            com.bumptech.glide.load.resource.gif.d r4 = new com.bumptech.glide.load.resource.gif.d
            r4.<init>()
            com.bumptech.glide.Registry r0 = r0.b(r6, r4)
            com.bumptech.glide.load.model.x$a r4 = com.bumptech.glide.load.model.x.a.a()
            java.lang.Class<com.bumptech.glide.gifdecoder.GifDecoder> r8 = com.bumptech.glide.gifdecoder.GifDecoder.class
            com.bumptech.glide.Registry r0 = r0.d(r8, r8, r4)
            com.bumptech.glide.load.resource.gif.h r4 = new com.bumptech.glide.load.resource.gif.h
            r4.<init>(r2)
            com.bumptech.glide.Registry r0 = r0.e(r10, r8, r15, r4)
            java.lang.Class<android.net.Uri> r4 = android.net.Uri.class
            r8 = r20
            r9 = r21
            com.bumptech.glide.Registry r0 = r0.c(r4, r9, r8)
            com.bumptech.glide.load.resource.bitmap.f0 r10 = new com.bumptech.glide.load.resource.bitmap.f0
            r10.<init>(r8, r2)
            com.bumptech.glide.Registry r0 = r0.c(r4, r15, r10)
            g2.a$a r8 = new g2.a$a
            r8.<init>()
            com.bumptech.glide.Registry r0 = r0.u(r8)
            com.bumptech.glide.load.model.d$b r8 = new com.bumptech.glide.load.model.d$b
            r8.<init>()
            java.lang.Class<java.io.File> r10 = java.io.File.class
            com.bumptech.glide.Registry r0 = r0.d(r10, r14, r8)
            com.bumptech.glide.load.model.g$e r8 = new com.bumptech.glide.load.model.g$e
            r8.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r10, r7, r8)
            h2.a r8 = new h2.a
            r8.<init>()
            com.bumptech.glide.Registry r0 = r0.c(r10, r10, r8)
            com.bumptech.glide.load.model.g$b r8 = new com.bumptech.glide.load.model.g$b
            r8.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r10, r13, r8)
            com.bumptech.glide.load.model.x$a r8 = com.bumptech.glide.load.model.x.a.a()
            com.bumptech.glide.Registry r0 = r0.d(r10, r10, r8)
            com.bumptech.glide.load.data.k$a r8 = new com.bumptech.glide.load.data.k$a
            r8.<init>(r3)
            r0.u(r8)
            boolean r0 = com.bumptech.glide.load.data.ParcelFileDescriptorRewinder.c()
            if (r0 == 0) goto L_0x01ad
            com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a r0 = new com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a
            r0.<init>()
            r3 = r25
            r8 = r23
            r3.u(r0)
            goto L_0x01b1
        L_0x01ad:
            r3 = r25
            r8 = r23
        L_0x01b1:
            com.bumptech.glide.load.model.p r0 = com.bumptech.glide.load.model.f.g(r24)
            com.bumptech.glide.load.model.p r11 = com.bumptech.glide.load.model.f.c(r24)
            com.bumptech.glide.load.model.p r12 = com.bumptech.glide.load.model.f.e(r24)
            r16 = r6
            java.lang.Class r6 = java.lang.Integer.TYPE
            com.bumptech.glide.Registry r2 = r3.d(r6, r7, r0)
            r20 = r1
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            com.bumptech.glide.Registry r0 = r2.d(r1, r7, r0)
            com.bumptech.glide.Registry r0 = r0.d(r6, r8, r11)
            com.bumptech.glide.Registry r0 = r0.d(r1, r8, r11)
            com.bumptech.glide.Registry r0 = r0.d(r6, r9, r12)
            com.bumptech.glide.Registry r0 = r0.d(r1, r9, r12)
            com.bumptech.glide.load.model.p r2 = com.bumptech.glide.load.model.u.f(r24)
            com.bumptech.glide.Registry r0 = r0.d(r4, r7, r2)
            com.bumptech.glide.load.model.p r2 = com.bumptech.glide.load.model.u.e(r24)
            r0.d(r4, r8, r2)
            com.bumptech.glide.load.model.t$d r0 = new com.bumptech.glide.load.model.t$d
            r0.<init>(r5)
            com.bumptech.glide.load.model.t$a r2 = new com.bumptech.glide.load.model.t$a
            r2.<init>(r5)
            com.bumptech.glide.load.model.t$c r11 = new com.bumptech.glide.load.model.t$c
            r11.<init>(r5)
            com.bumptech.glide.Registry r12 = r3.d(r1, r4, r0)
            com.bumptech.glide.Registry r0 = r12.d(r6, r4, r0)
            com.bumptech.glide.Registry r0 = r0.d(r1, r8, r2)
            com.bumptech.glide.Registry r0 = r0.d(r6, r8, r2)
            com.bumptech.glide.Registry r0 = r0.d(r1, r7, r11)
            r0.d(r6, r7, r11)
            com.bumptech.glide.load.model.e$c r0 = new com.bumptech.glide.load.model.e$c
            r0.<init>()
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            com.bumptech.glide.Registry r0 = r3.d(r1, r7, r0)
            com.bumptech.glide.load.model.e$c r2 = new com.bumptech.glide.load.model.e$c
            r2.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r4, r7, r2)
            com.bumptech.glide.load.model.w$c r2 = new com.bumptech.glide.load.model.w$c
            r2.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r1, r7, r2)
            com.bumptech.glide.load.model.w$b r2 = new com.bumptech.glide.load.model.w$b
            r2.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r1, r13, r2)
            com.bumptech.glide.load.model.w$a r2 = new com.bumptech.glide.load.model.w$a
            r2.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r1, r8, r2)
            com.bumptech.glide.load.model.a$c r1 = new com.bumptech.glide.load.model.a$c
            android.content.res.AssetManager r2 = r24.getAssets()
            r1.<init>(r2)
            com.bumptech.glide.Registry r0 = r0.d(r4, r7, r1)
            com.bumptech.glide.load.model.a$b r1 = new com.bumptech.glide.load.model.a$b
            android.content.res.AssetManager r2 = r24.getAssets()
            r1.<init>(r2)
            com.bumptech.glide.Registry r0 = r0.d(r4, r8, r1)
            com.bumptech.glide.load.model.stream.d$a r1 = new com.bumptech.glide.load.model.stream.d$a
            r2 = r24
            r6 = r28
            r1.<init>(r2)
            com.bumptech.glide.Registry r0 = r0.d(r4, r7, r1)
            com.bumptech.glide.load.model.stream.e$a r1 = new com.bumptech.glide.load.model.stream.e$a
            r1.<init>(r2)
            r0.d(r4, r7, r1)
            r0 = 29
            r1 = r17
            if (r1 < r0) goto L_0x0286
            com.bumptech.glide.load.model.stream.f$c r0 = new com.bumptech.glide.load.model.stream.f$c
            r0.<init>(r2)
            r3.d(r4, r7, r0)
            com.bumptech.glide.load.model.stream.f$b r0 = new com.bumptech.glide.load.model.stream.f$b
            r0.<init>(r2)
            r3.d(r4, r13, r0)
        L_0x0286:
            com.bumptech.glide.load.model.y$d r0 = new com.bumptech.glide.load.model.y$d
            r1 = r19
            r0.<init>(r1)
            com.bumptech.glide.Registry r0 = r3.d(r4, r7, r0)
            com.bumptech.glide.load.model.y$b r11 = new com.bumptech.glide.load.model.y$b
            r11.<init>(r1)
            com.bumptech.glide.Registry r0 = r0.d(r4, r13, r11)
            com.bumptech.glide.load.model.y$a r11 = new com.bumptech.glide.load.model.y$a
            r11.<init>(r1)
            com.bumptech.glide.Registry r0 = r0.d(r4, r8, r11)
            com.bumptech.glide.load.model.z$a r1 = new com.bumptech.glide.load.model.z$a
            r1.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r4, r7, r1)
            com.bumptech.glide.load.model.stream.i$a r1 = new com.bumptech.glide.load.model.stream.i$a
            r1.<init>()
            java.lang.Class<java.net.URL> r8 = java.net.URL.class
            com.bumptech.glide.Registry r0 = r0.d(r8, r7, r1)
            com.bumptech.glide.load.model.l$a r1 = new com.bumptech.glide.load.model.l$a
            r1.<init>(r2)
            com.bumptech.glide.Registry r0 = r0.d(r4, r10, r1)
            com.bumptech.glide.load.model.stream.b$a r1 = new com.bumptech.glide.load.model.stream.b$a
            r1.<init>()
            java.lang.Class<com.bumptech.glide.load.model.h> r2 = com.bumptech.glide.load.model.h.class
            com.bumptech.glide.Registry r0 = r0.d(r2, r7, r1)
            com.bumptech.glide.load.model.b$a r1 = new com.bumptech.glide.load.model.b$a
            r1.<init>()
            java.lang.Class<byte[]> r2 = byte[].class
            com.bumptech.glide.Registry r0 = r0.d(r2, r14, r1)
            com.bumptech.glide.load.model.b$d r1 = new com.bumptech.glide.load.model.b$d
            r1.<init>()
            com.bumptech.glide.Registry r0 = r0.d(r2, r7, r1)
            com.bumptech.glide.load.model.x$a r1 = com.bumptech.glide.load.model.x.a.a()
            com.bumptech.glide.Registry r0 = r0.d(r4, r4, r1)
            com.bumptech.glide.load.model.x$a r1 = com.bumptech.glide.load.model.x.a.a()
            com.bumptech.glide.Registry r0 = r0.d(r9, r9, r1)
            com.bumptech.glide.load.resource.drawable.l r1 = new com.bumptech.glide.load.resource.drawable.l
            r1.<init>()
            com.bumptech.glide.Registry r0 = r0.c(r9, r9, r1)
            com.bumptech.glide.load.resource.transcode.b r1 = new com.bumptech.glide.load.resource.transcode.b
            r1.<init>((android.content.res.Resources) r5)
            r4 = r20
            com.bumptech.glide.Registry r0 = r0.x(r15, r4, r1)
            com.bumptech.glide.Registry r0 = r0.x(r15, r2, r6)
            com.bumptech.glide.load.resource.transcode.c r1 = new com.bumptech.glide.load.resource.transcode.c
            r7 = r26
            r8 = r18
            r1.<init>(r7, r6, r8)
            com.bumptech.glide.Registry r0 = r0.x(r9, r2, r1)
            r1 = r16
            r0.x(r1, r2, r8)
            com.bumptech.glide.load.g r0 = com.bumptech.glide.load.resource.bitmap.VideoDecoder.d(r26)
            r3.c(r14, r15, r0)
            com.bumptech.glide.load.resource.bitmap.a r1 = new com.bumptech.glide.load.resource.bitmap.a
            r1.<init>((android.content.res.Resources) r5, r0)
            r3.c(r14, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.j.b(android.content.Context, com.bumptech.glide.Registry, com.bumptech.glide.load.engine.bitmap_recycle.e, com.bumptech.glide.load.engine.bitmap_recycle.b, com.bumptech.glide.f):void");
    }

    private static void c(Context context, c cVar, Registry registry, List<c> list, @Nullable com.bumptech.glide.module.a aVar) {
        for (c next : list) {
            try {
                next.b(context, cVar, registry);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + next.getClass().getName(), e10);
            }
        }
        if (aVar != null) {
            aVar.b(context, cVar, registry);
        }
    }

    static h.b<Registry> d(c cVar, List<c> list, @Nullable com.bumptech.glide.module.a aVar) {
        return new a(cVar, list, aVar);
    }
}
