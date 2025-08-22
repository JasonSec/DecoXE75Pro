package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.c;
import com.bumptech.glide.gifdecoder.e;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.l;
import com.bumptech.glide.util.i;
import com.bumptech.glide.util.n;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

public class a implements g<ByteBuffer, c> {

    /* renamed from: f  reason: collision with root package name */
    private static final String f19449f = "BufferGifDecoder";

    /* renamed from: g  reason: collision with root package name */
    private static final C0221a f19450g = new C0221a();

    /* renamed from: h  reason: collision with root package name */
    private static final b f19451h = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Context f19452a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ImageHeaderParser> f19453b;

    /* renamed from: c  reason: collision with root package name */
    private final b f19454c;

    /* renamed from: d  reason: collision with root package name */
    private final C0221a f19455d;

    /* renamed from: e  reason: collision with root package name */
    private final b f19456e;

    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.gif.a$a  reason: collision with other inner class name */
    static class C0221a {
        C0221a() {
        }

        /* access modifiers changed from: package-private */
        public GifDecoder a(GifDecoder.a aVar, com.bumptech.glide.gifdecoder.b bVar, ByteBuffer byteBuffer, int i10) {
            return new e(aVar, bVar, byteBuffer, i10);
        }
    }

    @VisibleForTesting
    static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<c> f19457a = n.f(0);

        b() {
        }

        /* access modifiers changed from: package-private */
        public synchronized c a(ByteBuffer byteBuffer) {
            c poll;
            poll = this.f19457a.poll();
            if (poll == null) {
                poll = new c();
            }
            return poll.q(byteBuffer);
        }

        /* access modifiers changed from: package-private */
        public synchronized void b(c cVar) {
            cVar.a();
            this.f19457a.offer(cVar);
        }
    }

    public a(Context context) {
        this(context, com.bumptech.glide.c.e(context).n().g(), com.bumptech.glide.c.e(context).h(), com.bumptech.glide.c.e(context).g());
    }

    public a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this(context, list, eVar, bVar, f19451h, f19450g);
    }

    @VisibleForTesting
    a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar, b bVar2, C0221a aVar) {
        this.f19452a = context.getApplicationContext();
        this.f19453b = list;
        this.f19455d = aVar;
        this.f19456e = new b(eVar, bVar);
        this.f19454c = bVar2;
    }

    @Nullable
    private e c(ByteBuffer byteBuffer, int i10, int i11, c cVar, f fVar) {
        long b10 = i.b();
        try {
            com.bumptech.glide.gifdecoder.b d10 = cVar.d();
            if (d10.b() > 0) {
                if (d10.c() == 0) {
                    Bitmap.Config config = fVar.c(i.f19504a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                    GifDecoder a10 = this.f19455d.a(this.f19456e, d10, byteBuffer, e(d10, i10, i11));
                    a10.d(config);
                    a10.b();
                    Bitmap a11 = a10.a();
                    if (a11 == null) {
                        if (Log.isLoggable(f19449f, 2)) {
                            Log.v(f19449f, "Decoded GIF from stream in " + i.a(b10));
                        }
                        return null;
                    }
                    e eVar = new e(new c(this.f19452a, a10, l.c(), i10, i11, a11));
                    if (Log.isLoggable(f19449f, 2)) {
                        Log.v(f19449f, "Decoded GIF from stream in " + i.a(b10));
                    }
                    return eVar;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable(f19449f, 2)) {
                Log.v(f19449f, "Decoded GIF from stream in " + i.a(b10));
            }
        }
    }

    private static int e(com.bumptech.glide.gifdecoder.b bVar, int i10, int i11) {
        int min = Math.min(bVar.a() / i11, bVar.d() / i10);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable(f19449f, 2) && max > 1) {
            Log.v(f19449f, "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + bVar.d() + "x" + bVar.a() + "]");
        }
        return max;
    }

    /* renamed from: d */
    public e b(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull f fVar) {
        c a10 = this.f19454c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, a10, fVar);
        } finally {
            this.f19454c.b(a10);
        }
    }

    /* renamed from: f */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull f fVar) throws IOException {
        return !((Boolean) fVar.c(i.f19505b)).booleanValue() && com.bumptech.glide.load.b.g(this.f19453b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }
}
