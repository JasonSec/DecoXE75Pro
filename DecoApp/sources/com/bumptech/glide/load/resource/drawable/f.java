package com.bumptech.glide.load.resource.drawable;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.j;
import com.bumptech.glide.util.n;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

@RequiresApi(28)
@Deprecated
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final List<ImageHeaderParser> f19432a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f19433b;

    private static final class a implements s<Drawable> {

        /* renamed from: b  reason: collision with root package name */
        private static final int f19434b = 2;

        /* renamed from: a  reason: collision with root package name */
        private final AnimatedImageDrawable f19435a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f19435a = animatedImageDrawable;
        }

        public int a() {
            return this.f19435a.getIntrinsicWidth() * this.f19435a.getIntrinsicHeight() * n.i(Bitmap.Config.ARGB_8888) * 2;
        }

        @NonNull
        /* renamed from: b */
        public AnimatedImageDrawable get() {
            return this.f19435a;
        }

        public void c() {
            this.f19435a.stop();
            this.f19435a.clearAnimationCallbacks();
        }

        @NonNull
        public Class<Drawable> d() {
            return Drawable.class;
        }
    }

    private static final class b implements g<ByteBuffer, Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private final f f19436a;

        b(f fVar) {
            this.f19436a = fVar;
        }

        /* renamed from: c */
        public s<Drawable> b(@NonNull ByteBuffer byteBuffer, int i10, int i11, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
            return this.f19436a.b(ImageDecoder.createSource(byteBuffer), i10, i11, fVar);
        }

        /* renamed from: d */
        public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
            return this.f19436a.d(byteBuffer);
        }
    }

    private static final class c implements g<InputStream, Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private final f f19437a;

        c(f fVar) {
            this.f19437a = fVar;
        }

        /* renamed from: c */
        public s<Drawable> b(@NonNull InputStream inputStream, int i10, int i11, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
            return this.f19437a.b(ImageDecoder.createSource(com.bumptech.glide.util.a.b(inputStream)), i10, i11, fVar);
        }

        /* renamed from: d */
        public boolean a(@NonNull InputStream inputStream, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
            return this.f19437a.c(inputStream);
        }
    }

    private f(List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f19432a = list;
        this.f19433b = bVar;
    }

    public static g<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        return new b(new f(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP;
    }

    public static g<InputStream, Drawable> f(List<ImageHeaderParser> list, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        return new c(new f(list, bVar));
    }

    /* access modifiers changed from: package-private */
    public s<Drawable> b(@NonNull ImageDecoder.Source source, int i10, int i11, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
        Drawable a10 = ImageDecoder.decodeDrawable(source, new j(i10, i11, fVar));
        if (a10 instanceof AnimatedImageDrawable) {
            return new a((AnimatedImageDrawable) a10);
        }
        throw new IOException("Received unexpected drawable type for animated webp, failing: " + a10);
    }

    /* access modifiers changed from: package-private */
    public boolean c(InputStream inputStream) throws IOException {
        return e(com.bumptech.glide.load.b.f(this.f19432a, inputStream, this.f19433b));
    }

    /* access modifiers changed from: package-private */
    public boolean d(ByteBuffer byteBuffer) throws IOException {
        return e(com.bumptech.glide.load.b.g(this.f19432a, byteBuffer));
    }
}
