package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.s;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class VideoDecoder<T> implements com.bumptech.glide.load.g<T, Bitmap> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f19295d = "VideoDecoder";

    /* renamed from: e  reason: collision with root package name */
    public static final long f19296e = -1;
    @VisibleForTesting

    /* renamed from: f  reason: collision with root package name */
    static final int f19297f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final com.bumptech.glide.load.e<Long> f19298g = com.bumptech.glide.load.e.b("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* renamed from: h  reason: collision with root package name */
    public static final com.bumptech.glide.load.e<Integer> f19299h = com.bumptech.glide.load.e.b("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* renamed from: i  reason: collision with root package name */
    private static final f f19300i = new f();

    /* renamed from: j  reason: collision with root package name */
    private static final List<String> f19301j = Collections.unmodifiableList(Arrays.asList(new String[]{"TP1A", "TD1A.220804.031"}));

    /* renamed from: k  reason: collision with root package name */
    private static final String f19302k = "video/webm";

    /* renamed from: a  reason: collision with root package name */
    private final e<T> f19303a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f19304b;

    /* renamed from: c  reason: collision with root package name */
    private final f f19305c;

    private static final class VideoDecoderException extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        VideoDecoderException() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    class a implements e.b<Long> {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f19306a = ByteBuffer.allocate(8);

        a() {
        }

        /* renamed from: b */
        public void a(@NonNull byte[] bArr, @NonNull Long l10, @NonNull MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f19306a) {
                this.f19306a.position(0);
                messageDigest.update(this.f19306a.putLong(l10.longValue()).array());
            }
        }
    }

    class b implements e.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f19307a = ByteBuffer.allocate(4);

        b() {
        }

        /* renamed from: b */
        public void a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            if (num != null) {
                messageDigest.update(bArr);
                synchronized (this.f19307a) {
                    this.f19307a.position(0);
                    messageDigest.update(this.f19307a.putInt(num.intValue()).array());
                }
            }
        }
    }

    private static final class c implements e<AssetFileDescriptor> {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        /* renamed from: c */
        public void a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        /* renamed from: d */
        public void b(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
    }

    @RequiresApi(23)
    static final class d implements e<ByteBuffer> {

        class a extends MediaDataSource {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ByteBuffer f19308a;

            a(ByteBuffer byteBuffer) {
                this.f19308a = byteBuffer;
            }

            public void close() {
            }

            public long getSize() {
                return (long) this.f19308a.limit();
            }

            public int readAt(long j10, byte[] bArr, int i10, int i11) {
                if (j10 >= ((long) this.f19308a.limit())) {
                    return -1;
                }
                this.f19308a.position((int) j10);
                int min = Math.min(i11, this.f19308a.remaining());
                this.f19308a.get(bArr, i10, min);
                return min;
            }
        }

        d() {
        }

        private MediaDataSource c(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        /* renamed from: d */
        public void a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(c(byteBuffer));
        }

        /* renamed from: e */
        public void b(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(c(byteBuffer));
        }
    }

    @VisibleForTesting
    interface e<T> {
        void a(MediaExtractor mediaExtractor, T t10) throws IOException;

        void b(MediaMetadataRetriever mediaMetadataRetriever, T t10);
    }

    @VisibleForTesting
    static class f {
        f() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    static final class g implements e<ParcelFileDescriptor> {
        g() {
        }

        /* renamed from: c */
        public void a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        /* renamed from: d */
        public void b(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    VideoDecoder(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, e<T> eVar2) {
        this(eVar, eVar2, f19300i);
    }

    @VisibleForTesting
    VideoDecoder(com.bumptech.glide.load.engine.bitmap_recycle.e eVar, e<T> eVar2, f fVar) {
        this.f19304b = eVar;
        this.f19303a = eVar2;
        this.f19305c = fVar;
    }

    public static com.bumptech.glide.load.g<AssetFileDescriptor, Bitmap> c(com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        return new VideoDecoder(eVar, new c((a) null));
    }

    @RequiresApi(api = 23)
    public static com.bumptech.glide.load.g<ByteBuffer, Bitmap> d(com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        return new VideoDecoder(eVar, new d());
    }

    private static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (!j()) {
            return bitmap;
        }
        boolean z10 = false;
        try {
            if (i(mediaMetadataRetriever) && Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                z10 = true;
            }
        } catch (NumberFormatException unused) {
            if (Log.isLoggable(f19295d, 3)) {
                Log.d(f19295d, "Exception trying to extract HDR transfer function or rotation");
            }
        }
        if (!z10) {
            return bitmap;
        }
        if (Log.isLoggable(f19295d, 3)) {
            Log.d(f19295d, "Applying HDR 180 deg thumbnail correction");
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(180.0f, ((float) bitmap.getWidth()) / 2.0f, ((float) bitmap.getHeight()) / 2.0f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    @Nullable
    private Bitmap f(@NonNull T t10, MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, DownsampleStrategy downsampleStrategy) {
        if (!l(t10, mediaMetadataRetriever)) {
            Bitmap h10 = (Build.VERSION.SDK_INT < 27 || i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.f19285f) ? null : h(mediaMetadataRetriever, j10, i10, i11, i12, downsampleStrategy);
            if (h10 == null) {
                h10 = g(mediaMetadataRetriever, j10, i10);
            }
            Bitmap e10 = e(mediaMetadataRetriever, h10);
            if (e10 != null) {
                return e10;
            }
            throw new VideoDecoderException();
        }
        throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
    }

    private static Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10) {
        return mediaMetadataRetriever.getFrameAtTime(j10, i10);
    }

    @TargetApi(27)
    @Nullable
    private static Bitmap h(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, DownsampleStrategy downsampleStrategy) {
        try {
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (parseInt3 == 90 || parseInt3 == 270) {
                int i13 = parseInt2;
                parseInt2 = parseInt;
                parseInt = i13;
            }
            float b10 = downsampleStrategy.b(parseInt, parseInt2, i11, i12);
            return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(((float) parseInt) * b10), Math.round(b10 * ((float) parseInt2)));
        } catch (Throwable th2) {
            if (!Log.isLoggable(f19295d, 3)) {
                return null;
            }
            Log.d(f19295d, "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
            return null;
        }
    }

    @RequiresApi(30)
    private static boolean i(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        String extractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int parseInt = Integer.parseInt(extractMetadata);
        return (parseInt == 7 || parseInt == 6) && Integer.parseInt(extractMetadata2) == 6;
    }

    @VisibleForTesting
    static boolean j() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return k();
        }
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 30 && i10 < 33;
    }

    private static boolean k() {
        for (String startsWith : f19301j) {
            if (Build.ID.startsWith(startsWith)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0061 A[Catch:{ all -> 0x006c }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0068 A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean l(@androidx.annotation.NonNull T r7, android.media.MediaMetadataRetriever r8) {
        /*
            r6 = this;
            java.lang.String r0 = "VideoDecoder"
            java.lang.String r1 = android.os.Build.DEVICE
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0012
            java.lang.String r4 = ".+_cheets|cheets_.+"
            boolean r1 = r1.matches(r4)
            if (r1 == 0) goto L_0x0012
            r1 = r2
            goto L_0x0013
        L_0x0012:
            r1 = r3
        L_0x0013:
            if (r1 != 0) goto L_0x0016
            return r3
        L_0x0016:
            r1 = 12
            r4 = 0
            java.lang.String r8 = r8.extractMetadata(r1)     // Catch:{ all -> 0x0059 }
            java.lang.String r1 = "video/webm"
            boolean r8 = r1.equals(r8)     // Catch:{ all -> 0x0059 }
            if (r8 != 0) goto L_0x0027
            return r3
        L_0x0027:
            android.media.MediaExtractor r8 = new android.media.MediaExtractor     // Catch:{ all -> 0x0059 }
            r8.<init>()     // Catch:{ all -> 0x0059 }
            com.bumptech.glide.load.resource.bitmap.VideoDecoder$e<T> r1 = r6.f19303a     // Catch:{ all -> 0x0056 }
            r1.a(r8, r7)     // Catch:{ all -> 0x0056 }
            int r7 = r8.getTrackCount()     // Catch:{ all -> 0x0056 }
            r1 = r3
        L_0x0036:
            if (r1 >= r7) goto L_0x0052
            android.media.MediaFormat r4 = r8.getTrackFormat(r1)     // Catch:{ all -> 0x0056 }
            java.lang.String r5 = "mime"
            java.lang.String r4 = r4.getString(r5)     // Catch:{ all -> 0x0056 }
            java.lang.String r5 = "video/x-vnd.on2.vp8"
            boolean r4 = r5.equals(r4)     // Catch:{ all -> 0x0056 }
            if (r4 == 0) goto L_0x004f
            r8.release()
            return r2
        L_0x004f:
            int r1 = r1 + 1
            goto L_0x0036
        L_0x0052:
            r8.release()
            goto L_0x006b
        L_0x0056:
            r7 = move-exception
            r4 = r8
            goto L_0x005a
        L_0x0059:
            r7 = move-exception
        L_0x005a:
            r8 = 3
            boolean r8 = android.util.Log.isLoggable(r0, r8)     // Catch:{ all -> 0x006c }
            if (r8 == 0) goto L_0x0066
            java.lang.String r8 = "Exception trying to extract track info for a webm video on CrOS."
            android.util.Log.d(r0, r8, r7)     // Catch:{ all -> 0x006c }
        L_0x0066:
            if (r4 == 0) goto L_0x006b
            r4.release()
        L_0x006b:
            return r3
        L_0x006c:
            r7 = move-exception
            if (r4 == 0) goto L_0x0072
            r4.release()
        L_0x0072:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.VideoDecoder.l(java.lang.Object, android.media.MediaMetadataRetriever):boolean");
    }

    public static com.bumptech.glide.load.g<ParcelFileDescriptor, Bitmap> m(com.bumptech.glide.load.engine.bitmap_recycle.e eVar) {
        return new VideoDecoder(eVar, new g());
    }

    public boolean a(@NonNull T t10, @NonNull com.bumptech.glide.load.f fVar) {
        return true;
    }

    public s<Bitmap> b(@NonNull T t10, int i10, int i11, @NonNull com.bumptech.glide.load.f fVar) throws IOException {
        int i12;
        long longValue = ((Long) fVar.c(f19298g)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) fVar.c(f19299h);
            if (num == null) {
                num = 2;
            }
            DownsampleStrategy downsampleStrategy = (DownsampleStrategy) fVar.c(DownsampleStrategy.f19287h);
            if (downsampleStrategy == null) {
                downsampleStrategy = DownsampleStrategy.f19286g;
            }
            DownsampleStrategy downsampleStrategy2 = downsampleStrategy;
            MediaMetadataRetriever a10 = this.f19305c.a();
            try {
                this.f19303a.b(a10, t10);
                Bitmap f10 = f(t10, a10, longValue, num.intValue(), i10, i11, downsampleStrategy2);
                if (i12 < 29) {
                    a10.release();
                }
                return g.f(f10, this.f19304b);
            } finally {
                if (Build.VERSION.SDK_INT >= 29) {
                    a10.close();
                } else {
                    a10.release();
                }
            }
        } else {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + longValue);
        }
    }
}
