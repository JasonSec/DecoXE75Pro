package com.google.mlkit.vision.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_common.zzms;
import com.google.android.gms.internal.mlkit_vision_common.zzmu;
import com.google.mlkit.common.sdkinternal.i;
import com.google.mlkit.vision.common.internal.d;
import com.google.mlkit.vision.common.internal.e;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import javax.annotation.concurrent.Immutable;

@Immutable
public class InputImage implements i {

    /* renamed from: i  reason: collision with root package name */
    public static final int f26666i = 17;

    /* renamed from: j  reason: collision with root package name */
    public static final int f26667j = 842094169;
    @KeepForSdk

    /* renamed from: k  reason: collision with root package name */
    public static final int f26668k = -1;

    /* renamed from: l  reason: collision with root package name */
    public static final int f26669l = 35;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private volatile Bitmap f26670a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private volatile ByteBuffer f26671b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private volatile e f26672c;

    /* renamed from: d  reason: collision with root package name */
    private final int f26673d;

    /* renamed from: e  reason: collision with root package name */
    private final int f26674e;

    /* renamed from: f  reason: collision with root package name */
    private final int f26675f;
    @ImageFormat

    /* renamed from: g  reason: collision with root package name */
    private final int f26676g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final Matrix f26677h;

    @Retention(RetentionPolicy.CLASS)
    public @interface ImageFormat {
    }

    private InputImage(@NonNull Bitmap bitmap, int i10) {
        this.f26670a = (Bitmap) Preconditions.checkNotNull(bitmap);
        this.f26673d = bitmap.getWidth();
        this.f26674e = bitmap.getHeight();
        p(i10);
        this.f26675f = i10;
        this.f26676g = -1;
        this.f26677h = null;
    }

    private InputImage(@NonNull Image image, int i10, int i11, int i12, @Nullable Matrix matrix) {
        Preconditions.checkNotNull(image);
        this.f26672c = new e(image);
        this.f26673d = i10;
        this.f26674e = i11;
        p(i12);
        this.f26675f = i12;
        this.f26676g = 35;
        this.f26677h = matrix;
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private InputImage(@androidx.annotation.NonNull java.nio.ByteBuffer r5, int r6, int r7, int r8, @com.google.mlkit.vision.common.InputImage.ImageFormat int r9) {
        /*
            r4 = this;
            r4.<init>()
            r0 = 842094169(0x32315659, float:1.0322389E-8)
            r1 = 0
            r2 = 1
            if (r9 == r0) goto L_0x0012
            r0 = 17
            if (r9 != r0) goto L_0x0010
            r9 = r0
            goto L_0x0012
        L_0x0010:
            r0 = r1
            goto L_0x0013
        L_0x0012:
            r0 = r2
        L_0x0013:
            com.google.android.gms.common.internal.Preconditions.checkArgument(r0)
            java.lang.Object r0 = com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            r4.f26671b = r0
            int r0 = r5.limit()
            int r3 = r6 * r7
            if (r0 <= r3) goto L_0x0027
            r1 = r2
        L_0x0027:
            java.lang.String r0 = "Image dimension, ByteBuffer size and format don't match. Please check if the ByteBuffer is in the decalred format."
            com.google.android.gms.common.internal.Preconditions.checkArgument(r1, r0)
            r5.rewind()
            r4.f26673d = r6
            r4.f26674e = r7
            p(r8)
            r4.f26675f = r8
            r4.f26676g = r9
            r5 = 0
            r4.f26677h = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.vision.common.InputImage.<init>(java.nio.ByteBuffer, int, int, int, int):void");
    }

    @NonNull
    public static InputImage a(@NonNull Bitmap bitmap, int i10) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(bitmap, i10);
        r(-1, 1, elapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), i10);
        return inputImage;
    }

    @NonNull
    public static InputImage b(@NonNull byte[] bArr, int i10, int i11, int i12, @ImageFormat int i13) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(ByteBuffer.wrap((byte[]) Preconditions.checkNotNull(bArr)), i10, i11, i12, i13);
        r(i13, 2, elapsedRealtime, i11, i10, bArr.length, i12);
        return inputImage;
    }

    @NonNull
    public static InputImage c(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, @ImageFormat int i13) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        InputImage inputImage = new InputImage(byteBuffer, i10, i11, i12, i13);
        r(i13, 3, elapsedRealtime, i11, i10, byteBuffer.limit(), i12);
        return inputImage;
    }

    @NonNull
    public static InputImage d(@NonNull Context context, @NonNull Uri uri) throws IOException {
        Preconditions.checkNotNull(context, "Please provide a valid Context");
        Preconditions.checkNotNull(uri, "Please provide a valid imageUri");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap f10 = e.b().f(context.getContentResolver(), uri);
        InputImage inputImage = new InputImage(f10, 0);
        r(-1, 4, elapsedRealtime, f10.getHeight(), f10.getWidth(), f10.getAllocationByteCount(), 0);
        return inputImage;
    }

    @NonNull
    public static InputImage e(@NonNull Image image, int i10) {
        return q(image, i10, (Matrix) null);
    }

    @NonNull
    @KeepForSdk
    public static InputImage f(@NonNull Image image, int i10, @NonNull Matrix matrix) {
        Preconditions.checkArgument(image.getFormat() == 35, "Only YUV_420_888 is supported now");
        return q(image, i10, matrix);
    }

    private static int p(int i10) {
        boolean z10 = true;
        if (!(i10 == 0 || i10 == 90 || i10 == 180)) {
            if (i10 == 270) {
                i10 = 270;
            } else {
                z10 = false;
            }
        }
        Preconditions.checkArgument(z10, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i10;
    }

    private static InputImage q(@NonNull Image image, int i10, @Nullable Matrix matrix) {
        InputImage inputImage;
        int limit;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Preconditions.checkNotNull(image, "Please provide a valid image");
        p(i10);
        boolean z10 = true;
        if (!(image.getFormat() == 256 || image.getFormat() == 35)) {
            z10 = false;
        }
        Preconditions.checkArgument(z10, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            limit = image.getPlanes()[0].getBuffer().limit();
            inputImage = new InputImage(d.g().d(image, i10), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            inputImage = new InputImage(image, image.getWidth(), image.getHeight(), i10, matrix);
            limit = (image.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int i11 = limit;
        InputImage inputImage2 = inputImage;
        r(image.getFormat(), 5, elapsedRealtime, image.getHeight(), image.getWidth(), i11, i10);
        return inputImage2;
    }

    private static void r(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        zzmu.zza(zzms.zzb("vision-common"), i10, i11, j10, i12, i13, i14, i15);
    }

    @KeepForSdk
    @Nullable
    public Bitmap g() {
        return this.f26670a;
    }

    @KeepForSdk
    @Nullable
    public ByteBuffer h() {
        return this.f26671b;
    }

    @KeepForSdk
    @Nullable
    public Matrix i() {
        return this.f26677h;
    }

    @KeepForSdk
    @ImageFormat
    public int j() {
        return this.f26676g;
    }

    @KeepForSdk
    public int k() {
        return this.f26674e;
    }

    @KeepForSdk
    @Nullable
    public Image l() {
        if (this.f26672c == null) {
            return null;
        }
        return this.f26672c.a();
    }

    @KeepForSdk
    @Nullable
    public Image.Plane[] m() {
        if (this.f26672c == null) {
            return null;
        }
        return this.f26672c.b();
    }

    @KeepForSdk
    public int n() {
        return this.f26675f;
    }

    @KeepForSdk
    public int o() {
        return this.f26673d;
    }
}
