package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.b0;
import com.bumptech.glide.util.i;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.n;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public final class u {

    /* renamed from: f  reason: collision with root package name */
    static final String f19397f = "Downsampler";

    /* renamed from: g  reason: collision with root package name */
    public static final e<DecodeFormat> f19398g = e.g("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: h  reason: collision with root package name */
    public static final e<PreferredColorSpace> f19399h = e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    @Deprecated

    /* renamed from: i  reason: collision with root package name */
    public static final e<DownsampleStrategy> f19400i = DownsampleStrategy.f19287h;

    /* renamed from: j  reason: collision with root package name */
    public static final e<Boolean> f19401j;

    /* renamed from: k  reason: collision with root package name */
    public static final e<Boolean> f19402k;

    /* renamed from: l  reason: collision with root package name */
    private static final String f19403l = "image/vnd.wap.wbmp";

    /* renamed from: m  reason: collision with root package name */
    private static final String f19404m = "image/x-ico";

    /* renamed from: n  reason: collision with root package name */
    private static final Set<String> f19405n = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{f19403l, f19404m})));

    /* renamed from: o  reason: collision with root package name */
    private static final b f19406o = new a();

    /* renamed from: p  reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f19407p = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));

    /* renamed from: q  reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f19408q = n.f(0);

    /* renamed from: a  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f19409a;

    /* renamed from: b  reason: collision with root package name */
    private final DisplayMetrics f19410b;

    /* renamed from: c  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f19411c;

    /* renamed from: d  reason: collision with root package name */
    private final List<ImageHeaderParser> f19412d;

    /* renamed from: e  reason: collision with root package name */
    private final a0 f19413e = a0.d();

    class a implements b {
        a() {
        }

        public void a(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, Bitmap bitmap) {
        }

        public void b() {
        }
    }

    public interface b {
        void a(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, Bitmap bitmap) throws IOException;

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f19401j = e.g("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f19402k = e.g("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
    }

    public u(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.f19412d = list;
        this.f19410b = (DisplayMetrics) m.d(displayMetrics);
        this.f19409a = (com.bumptech.glide.load.engine.bitmap_recycle.e) m.d(eVar);
        this.f19411c = (com.bumptech.glide.load.engine.bitmap_recycle.b) m.d(bVar);
    }

    private static int A(double d10) {
        return (int) (d10 + 0.5d);
    }

    @TargetApi(26)
    private static void B(BitmapFactory.Options options, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, int i10, int i11) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            config = options.outConfig;
        } else {
            return;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = eVar.f(i10, i11, config);
    }

    private boolean C(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    private static int a(double d10) {
        int o10 = o(d10);
        int A = A(((double) o10) * d10);
        return A((d10 / ((double) (((float) A) / ((float) o10)))) * ((double) A));
    }

    private void b(b0 b0Var, DecodeFormat decodeFormat, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean z12;
        if (!this.f19413e.k(i10, i11, options, z10, z11)) {
            if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
                try {
                    z12 = b0Var.d().hasAlpha();
                } catch (IOException e10) {
                    if (Log.isLoggable(f19397f, 3)) {
                        Log.d(f19397f, "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e10);
                    }
                    z12 = false;
                }
                Bitmap.Config config = z12 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                options.inPreferredConfig = config;
                if (config == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                    return;
                }
                return;
            }
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, b0 b0Var, b bVar, com.bumptech.glide.load.engine.bitmap_recycle.e eVar, DownsampleStrategy downsampleStrategy, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) throws IOException {
        int i15;
        int i16;
        int i17;
        int i18;
        ImageHeaderParser.ImageType imageType2 = imageType;
        DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
        int i19 = i11;
        int i20 = i12;
        int i21 = i13;
        int i22 = i14;
        BitmapFactory.Options options2 = options;
        if (i19 > 0 && i20 > 0) {
            if (u(i10)) {
                i15 = i19;
                i16 = i20;
            } else {
                i16 = i19;
                i15 = i20;
            }
            float b10 = downsampleStrategy2.b(i16, i15, i21, i22);
            if (b10 > 0.0f) {
                DownsampleStrategy.SampleSizeRounding a10 = downsampleStrategy2.a(i16, i15, i21, i22);
                if (a10 != null) {
                    float f10 = (float) i16;
                    float f11 = (float) i15;
                    int A = i16 / A((double) (b10 * f10));
                    int A2 = i15 / A((double) (b10 * f11));
                    DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
                    int max = Math.max(1, Integer.highestOneBit(a10 == sampleSizeRounding ? Math.max(A, A2) : Math.min(A, A2)));
                    if (a10 == sampleSizeRounding && ((float) max) < 1.0f / b10) {
                        max <<= 1;
                    }
                    options2.inSampleSize = max;
                    if (imageType2 == ImageHeaderParser.ImageType.JPEG) {
                        float min = (float) Math.min(max, 8);
                        i17 = (int) Math.ceil((double) (f10 / min));
                        i18 = (int) Math.ceil((double) (f11 / min));
                        int i23 = max / 8;
                        if (i23 > 0) {
                            i17 /= i23;
                            i18 /= i23;
                        }
                    } else if (imageType2 == ImageHeaderParser.ImageType.PNG || imageType2 == ImageHeaderParser.ImageType.PNG_A) {
                        float f12 = (float) max;
                        i17 = (int) Math.floor((double) (f10 / f12));
                        i18 = (int) Math.floor((double) (f11 / f12));
                    } else if (imageType.isWebp()) {
                        float f13 = (float) max;
                        i17 = Math.round(f10 / f13);
                        i18 = Math.round(f11 / f13);
                    } else if (i16 % max == 0 && i15 % max == 0) {
                        i17 = i16 / max;
                        i18 = i15 / max;
                    } else {
                        int[] p10 = p(b0Var, options2, bVar, eVar);
                        i17 = p10[0];
                        i18 = p10[1];
                    }
                    double b11 = (double) downsampleStrategy2.b(i17, i18, i21, i22);
                    options2.inTargetDensity = a(b11);
                    options2.inDensity = o(b11);
                    if (v(options)) {
                        options2.inScaled = true;
                    } else {
                        options2.inTargetDensity = 0;
                        options2.inDensity = 0;
                    }
                    if (Log.isLoggable(f19397f, 2)) {
                        Log.v(f19397f, "Calculate scaling, source: [" + i11 + "x" + i12 + "], degreesToRotate: " + i10 + ", target: [" + i21 + "x" + i22 + "], power of two scaled: [" + i17 + "x" + i18 + "], exact scale factor: " + b10 + ", power of 2 sample size: " + max + ", adjusted scale factor: " + b11 + ", target density: " + options2.inTargetDensity + ", density: " + options2.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            int i24 = i20;
            int i25 = i19;
            throw new IllegalArgumentException("Cannot scale with factor: " + b10 + " from: " + downsampleStrategy2 + ", source: [" + i25 + "x" + i24 + "], target: [" + i21 + "x" + i22 + "]");
        } else if (Log.isLoggable(f19397f, 3)) {
            Log.d(f19397f, "Unable to determine dimensions for: " + imageType2 + " with target [" + i21 + "x" + i22 + "]");
        }
    }

    private s<Bitmap> e(b0 b0Var, int i10, int i11, f fVar, b bVar) throws IOException {
        f fVar2 = fVar;
        byte[] bArr = (byte[]) this.f19411c.c(65536, byte[].class);
        BitmapFactory.Options n10 = n();
        n10.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) fVar2.c(f19398g);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) fVar2.c(f19399h);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) fVar2.c(DownsampleStrategy.f19287h);
        boolean booleanValue = ((Boolean) fVar2.c(f19401j)).booleanValue();
        e eVar = f19402k;
        try {
            return g.f(k(b0Var, n10, downsampleStrategy, decodeFormat, preferredColorSpace, fVar2.c(eVar) != null && ((Boolean) fVar2.c(eVar)).booleanValue(), i10, i11, booleanValue, bVar), this.f19409a);
        } finally {
            y(n10);
            this.f19411c.e(bArr);
        }
    }

    private Bitmap k(b0 b0Var, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z10, int i10, int i11, boolean z11, b bVar) throws IOException {
        int i12;
        int i13;
        String str;
        int i14;
        int i15;
        BitmapFactory.Options options2 = options;
        PreferredColorSpace preferredColorSpace2 = preferredColorSpace;
        b bVar2 = bVar;
        long b10 = i.b();
        int[] p10 = p(b0Var, options2, bVar2, this.f19409a);
        boolean z12 = false;
        int i16 = p10[0];
        int i17 = p10[1];
        String str2 = options2.outMimeType;
        boolean z13 = (i16 == -1 || i17 == -1) ? false : z10;
        int c10 = b0Var.c();
        int j10 = j0.j(c10);
        boolean m10 = j0.m(c10);
        int i18 = i10;
        if (i18 == Integer.MIN_VALUE) {
            i13 = i11;
            i12 = u(j10) ? i17 : i16;
        } else {
            i13 = i11;
            i12 = i18;
        }
        int i19 = i13 == Integer.MIN_VALUE ? u(j10) ? i16 : i17 : i13;
        ImageHeaderParser.ImageType d10 = b0Var.d();
        ImageHeaderParser.ImageType imageType = d10;
        int i20 = c10;
        c(d10, b0Var, bVar, this.f19409a, downsampleStrategy, j10, i16, i17, i12, i19, options);
        String str3 = str2;
        int i21 = i17;
        int i22 = i16;
        b bVar3 = bVar2;
        PreferredColorSpace preferredColorSpace3 = preferredColorSpace2;
        BitmapFactory.Options options3 = options2;
        b(b0Var, decodeFormat, z13, m10, options, i12, i19);
        int i23 = Build.VERSION.SDK_INT;
        int i24 = options3.inSampleSize;
        if (C(imageType)) {
            if (i22 < 0 || i21 < 0 || !z11) {
                float f10 = v(options) ? ((float) options3.inTargetDensity) / ((float) options3.inDensity) : 1.0f;
                int i25 = options3.inSampleSize;
                float f11 = (float) i25;
                String str4 = f19397f;
                i15 = Math.round(((float) ((int) Math.ceil((double) (((float) i22) / f11)))) * f10);
                i14 = Math.round(((float) ((int) Math.ceil((double) (((float) i21) / f11)))) * f10);
                str = str4;
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + i15 + "x" + i14 + "] for source [" + i22 + "x" + i21 + "], sampleSize: " + i25 + ", targetDensity: " + options3.inTargetDensity + ", density: " + options3.inDensity + ", density multiplier: " + f10);
                }
            } else {
                str = f19397f;
                i15 = i12;
                i14 = i19;
            }
            if (i15 > 0 && i14 > 0) {
                B(options3, this.f19409a, i15, i14);
            }
        } else {
            str = f19397f;
        }
        if (preferredColorSpace3 != null) {
            if (i23 >= 28) {
                if (preferredColorSpace3 == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) {
                    z12 = true;
                }
                options3.inPreferredColorSpace = ColorSpace.get(z12 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i23 >= 26) {
                options3.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap l10 = l(b0Var, options3, bVar3, this.f19409a);
        bVar3.a(this.f19409a, l10);
        if (Log.isLoggable(str, 2)) {
            w(i22, i21, str3, options, l10, i10, i11, b10);
        }
        if (l10 == null) {
            return null;
        }
        l10.setDensity(this.f19410b.densityDpi);
        Bitmap o10 = j0.o(this.f19409a, l10, i20);
        if (l10.equals(o10)) {
            return o10;
        }
        this.f19409a.d(l10);
        return o10;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        throw r1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x004e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.graphics.Bitmap l(com.bumptech.glide.load.resource.bitmap.b0 r5, android.graphics.BitmapFactory.Options r6, com.bumptech.glide.load.resource.bitmap.u.b r7, com.bumptech.glide.load.engine.bitmap_recycle.e r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto L_0x000c
            r7.b()
            r5.b()
        L_0x000c:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = com.bumptech.glide.load.resource.bitmap.j0.i()
            r4.lock()
            android.graphics.Bitmap r5 = r5.a(r6)     // Catch:{ IllegalArgumentException -> 0x0027 }
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.j0.i()
            r6.unlock()
            return r5
        L_0x0025:
            r5 = move-exception
            goto L_0x0050
        L_0x0027:
            r4 = move-exception
            java.io.IOException r1 = x(r4, r1, r2, r3, r6)     // Catch:{ all -> 0x0025 }
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch:{ all -> 0x0025 }
            if (r2 == 0) goto L_0x0038
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch:{ all -> 0x0025 }
        L_0x0038:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x004f
            r8.d(r0)     // Catch:{ IOException -> 0x004e }
            r0 = 0
            r6.inBitmap = r0     // Catch:{ IOException -> 0x004e }
            android.graphics.Bitmap r5 = l(r5, r6, r7, r8)     // Catch:{ IOException -> 0x004e }
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.j0.i()
            r6.unlock()
            return r5
        L_0x004e:
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x004f:
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x0050:
            java.util.concurrent.locks.Lock r6 = com.bumptech.glide.load.resource.bitmap.j0.i()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.u.l(com.bumptech.glide.load.resource.bitmap.b0, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.u$b, com.bumptech.glide.load.engine.bitmap_recycle.e):android.graphics.Bitmap");
    }

    @TargetApi(19)
    @Nullable
    private static String m(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options n() {
        BitmapFactory.Options poll;
        synchronized (u.class) {
            Queue<BitmapFactory.Options> queue = f19408q;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                z(poll);
            }
        }
        return poll;
    }

    private static int o(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    private static int[] p(b0 b0Var, BitmapFactory.Options options, b bVar, com.bumptech.glide.load.engine.bitmap_recycle.e eVar) throws IOException {
        options.inJustDecodeBounds = true;
        l(b0Var, options, bVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String q(BitmapFactory.Options options) {
        return m(options.inBitmap);
    }

    private static boolean u(int i10) {
        return i10 == 90 || i10 == 270;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r1.inDensity;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean v(android.graphics.BitmapFactory.Options r1) {
        /*
            int r0 = r1.inTargetDensity
            if (r0 <= 0) goto L_0x000c
            int r1 = r1.inDensity
            if (r1 <= 0) goto L_0x000c
            if (r0 == r1) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.u.v(android.graphics.BitmapFactory$Options):boolean");
    }

    private static void w(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        Log.v(f19397f, "Decoded " + m(bitmap) + " from [" + i10 + "x" + i11 + "] " + str + " with inBitmap " + q(options) + " for [" + i12 + "x" + i13 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + i.a(j10));
    }

    private static IOException x(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + q(options), illegalArgumentException);
    }

    private static void y(BitmapFactory.Options options) {
        z(options);
        Queue<BitmapFactory.Options> queue = f19408q;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void z(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    @RequiresApi(21)
    public s<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, f fVar) throws IOException {
        return e(new b0.e(parcelFileDescriptor, this.f19412d, this.f19411c), i10, i11, fVar, f19406o);
    }

    public s<Bitmap> f(InputStream inputStream, int i10, int i11, f fVar) throws IOException {
        return g(inputStream, i10, i11, fVar, f19406o);
    }

    public s<Bitmap> g(InputStream inputStream, int i10, int i11, f fVar, b bVar) throws IOException {
        return e(new b0.d(inputStream, this.f19412d, this.f19411c), i10, i11, fVar, bVar);
    }

    public s<Bitmap> h(ByteBuffer byteBuffer, int i10, int i11, f fVar) throws IOException {
        return e(new b0.b(byteBuffer, this.f19412d, this.f19411c), i10, i11, fVar, f19406o);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void i(File file, int i10, int i11, f fVar) throws IOException {
        e(new b0.c(file, this.f19412d, this.f19411c), i10, i11, fVar, f19406o);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void j(byte[] bArr, int i10, int i11, f fVar) throws IOException {
        e(new b0.a(bArr, this.f19412d, this.f19411c), i10, i11, fVar, f19406o);
    }

    public boolean r(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean s(InputStream inputStream) {
        return true;
    }

    public boolean t(ByteBuffer byteBuffer) {
        return true;
    }
}
