package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.Build;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import java.nio.ByteBuffer;

@KeepForSdk
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final d f26699a = new d();

    private d() {
    }

    @NonNull
    @KeepForSdk
    public static ByteBuffer a(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return byteBuffer;
        }
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @NonNull
    @KeepForSdk
    public static d g() {
        return f26699a;
    }

    @NonNull
    @KeepForSdk
    public static Bitmap k(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12) throws MlKitException {
        byte[] n10 = n(l(byteBuffer, true).array(), i10, i11);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(n10, 0, n10.length);
        return m(decodeByteArray, i12, decodeByteArray.getWidth(), decodeByteArray.getHeight());
    }

    @NonNull
    @KeepForSdk
    public static ByteBuffer l(@NonNull ByteBuffer byteBuffer, boolean z10) {
        int i10;
        byteBuffer.rewind();
        int limit = byteBuffer.limit();
        int i11 = limit / 6;
        ByteBuffer allocate = z10 ? ByteBuffer.allocate(limit) : ByteBuffer.allocateDirect(limit);
        int i12 = 0;
        while (true) {
            i10 = i11 * 4;
            if (i12 >= i10) {
                break;
            }
            allocate.put(i12, byteBuffer.get(i12));
            i12++;
        }
        for (int i13 = 0; i13 < i11 + i11; i13++) {
            allocate.put(i10 + i13, byteBuffer.get(((i13 % 2) * i11) + i10 + (i13 / 2)));
        }
        return allocate;
    }

    @NonNull
    public static Bitmap m(@NonNull Bitmap bitmap, int i10, int i11, int i12) {
        if (i10 == 0) {
            return Bitmap.createBitmap(bitmap, 0, 0, i11, i12);
        }
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i10);
        return Bitmap.createBitmap(bitmap, 0, 0, i11, i12, matrix, true);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:16|17) */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        throw r9;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x003e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static byte[] n(@androidx.annotation.NonNull byte[] r8, int r9, int r10) throws com.google.mlkit.common.MlKitException {
        /*
            java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
            android.graphics.YuvImage r7 = new android.graphics.YuvImage
            r3 = 17
            r6 = 0
            r1 = r7
            r2 = r8
            r4 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x003f }
            r8.<init>()     // Catch:{ IOException -> 0x003f }
            r1 = 0
            android.graphics.Rect r2 = new android.graphics.Rect     // Catch:{ all -> 0x0026 }
            r2.<init>(r1, r1, r9, r10)     // Catch:{ all -> 0x0026 }
            r9 = 100
            r7.compressToJpeg(r2, r9, r8)     // Catch:{ all -> 0x0026 }
            byte[] r9 = r8.toByteArray()     // Catch:{ all -> 0x0026 }
            r8.close()     // Catch:{ IOException -> 0x003f }
            return r9
        L_0x0026:
            r9 = move-exception
            r8.close()     // Catch:{ all -> 0x002b }
            goto L_0x003e
        L_0x002b:
            r8 = move-exception
            java.lang.String r10 = "addSuppressed"
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ Exception -> 0x003e }
            r3[r1] = r0     // Catch:{ Exception -> 0x003e }
            java.lang.reflect.Method r10 = r0.getDeclaredMethod(r10, r3)     // Catch:{ Exception -> 0x003e }
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x003e }
            r0[r1] = r8     // Catch:{ Exception -> 0x003e }
            r10.invoke(r9, r0)     // Catch:{ Exception -> 0x003e }
        L_0x003e:
            throw r9     // Catch:{ IOException -> 0x003f }
        L_0x003f:
            r8 = move-exception
            java.lang.String r9 = "ImageConvertUtils"
            java.lang.String r10 = "Error closing ByteArrayOutputStream"
            android.util.Log.w(r9, r10)
            com.google.mlkit.common.MlKitException r9 = new com.google.mlkit.common.MlKitException
            java.lang.String r10 = "Image conversion error from NV21 format"
            r0 = 13
            r9.<init>(r10, r0, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.vision.common.internal.d.n(byte[], int, int):byte[]");
    }

    private static final void o(Image.Plane plane, int i10, int i11, byte[] bArr, int i12, int i13) {
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        int limit = ((buffer.limit() + plane.getRowStride()) - 1) / plane.getRowStride();
        if (limit != 0) {
            int i14 = i10 / (i11 / limit);
            int i15 = 0;
            for (int i16 = 0; i16 < limit; i16++) {
                int i17 = i15;
                for (int i18 = 0; i18 < i14; i18++) {
                    bArr[i12] = buffer.get(i17);
                    i12 += i13;
                    i17 += plane.getPixelStride();
                }
                i15 += plane.getRowStride();
            }
        }
    }

    @NonNull
    @KeepForSdk
    public byte[] b(@NonNull ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return byteBuffer.array();
        }
        byteBuffer.rewind();
        int limit = byteBuffer.limit();
        byte[] bArr = new byte[limit];
        byteBuffer.get(bArr, 0, limit);
        return bArr;
    }

    @NonNull
    @KeepForSdk
    public ByteBuffer c(@NonNull ByteBuffer byteBuffer) {
        Preconditions.checkNotNull(byteBuffer);
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        ByteBuffer allocateDirect = byteBuffer.isDirect() ? ByteBuffer.allocateDirect(capacity) : ByteBuffer.allocate(capacity);
        allocateDirect.limit(byteBuffer.limit());
        allocateDirect.put((ByteBuffer) byteBuffer.rewind());
        allocateDirect.position(position);
        byteBuffer.position(position);
        return allocateDirect;
    }

    @NonNull
    @KeepForSdk
    public Bitmap d(@NonNull Image image, int i10) {
        Preconditions.checkArgument(image.getFormat() == 256, "Only JPEG is supported now");
        Image.Plane[] planes = image.getPlanes();
        if (planes == null || planes.length != 1) {
            throw new IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
        }
        ByteBuffer buffer = planes[0].getBuffer();
        buffer.rewind();
        int remaining = buffer.remaining();
        byte[] bArr = new byte[remaining];
        buffer.get(bArr);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, remaining);
        return m(decodeByteArray, i10, decodeByteArray.getWidth(), decodeByteArray.getHeight());
    }

    @NonNull
    @KeepForSdk
    public ByteBuffer e(@NonNull InputImage inputImage, boolean z10) throws MlKitException {
        boolean z11 = z10;
        int j10 = inputImage.j();
        if (j10 == -1) {
            Bitmap bitmap = (Bitmap) Preconditions.checkNotNull(inputImage.g());
            if (Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, bitmap.isMutable());
            }
            Bitmap bitmap2 = bitmap;
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            int i10 = width * height;
            int[] iArr = new int[i10];
            bitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
            int ceil = (int) Math.ceil(((double) height) / 2.0d);
            int ceil2 = ((ceil + ceil) * ((int) Math.ceil(((double) width) / 2.0d))) + i10;
            ByteBuffer allocate = z11 ? ByteBuffer.allocate(ceil2) : ByteBuffer.allocateDirect(ceil2);
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < height; i13++) {
                int i14 = 0;
                while (i14 < width) {
                    int i15 = iArr[i12];
                    int i16 = i15 >> 16;
                    int i17 = i15 >> 8;
                    int i18 = i15 & 255;
                    int i19 = i11 + 1;
                    int i20 = i16 & 255;
                    int i21 = i17 & 255;
                    allocate.put(i11, (byte) Math.min(255, (((((i20 * 66) + (i21 * 129)) + (i18 * 25)) + 128) >> 8) + 16));
                    if (i13 % 2 == 0 && i12 % 2 == 0) {
                        int i22 = i10 + 1;
                        allocate.put(i10, (byte) Math.min(255, (((((i20 * 112) - (i21 * 94)) - (i18 * 18)) + 128) >> 8) + 128));
                        i10 = i22 + 1;
                        allocate.put(i22, (byte) Math.min(255, (((((i20 * -38) - (i21 * 74)) + (i18 * 112)) + 128) >> 8) + 128));
                    }
                    i12++;
                    i14++;
                    i11 = i19;
                }
            }
            return allocate;
        } else if (j10 == 17) {
            return z11 ? a((ByteBuffer) Preconditions.checkNotNull(inputImage.h())) : (ByteBuffer) Preconditions.checkNotNull(inputImage.h());
        } else if (j10 == 35) {
            return j((Image.Plane[]) Preconditions.checkNotNull(inputImage.m()), inputImage.o(), inputImage.k());
        } else if (j10 == 842094169) {
            return l((ByteBuffer) Preconditions.checkNotNull(inputImage.h()), z11);
        } else {
            throw new MlKitException("Unsupported image format", 13);
        }
    }

    @NonNull
    @KeepForSdk
    public Bitmap f(@NonNull InputImage inputImage) throws MlKitException {
        int j10 = inputImage.j();
        if (j10 == -1) {
            return m((Bitmap) Preconditions.checkNotNull(inputImage.g()), inputImage.n(), inputImage.o(), inputImage.k());
        }
        if (j10 == 17) {
            return i((ByteBuffer) Preconditions.checkNotNull(inputImage.h()), inputImage.o(), inputImage.k(), inputImage.n());
        }
        if (j10 == 35) {
            return i(j((Image.Plane[]) Preconditions.checkNotNull(inputImage.m()), inputImage.o(), inputImage.k()), inputImage.o(), inputImage.k(), inputImage.n());
        }
        if (j10 == 842094169) {
            return k((ByteBuffer) Preconditions.checkNotNull(inputImage.h()), inputImage.o(), inputImage.k(), inputImage.n());
        }
        throw new MlKitException("Unsupported image format", 13);
    }

    @NonNull
    @KeepForSdk
    public Bitmap h(@NonNull InputImage inputImage) throws MlKitException {
        Bitmap g10 = inputImage.g();
        return g10 != null ? m(g10, inputImage.n(), inputImage.o(), inputImage.k()) : f(inputImage);
    }

    @NonNull
    @KeepForSdk
    public Bitmap i(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12) throws MlKitException {
        byte[] n10 = n(b(byteBuffer), i10, i11);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(n10, 0, n10.length);
        return m(decodeByteArray, i12, decodeByteArray.getWidth(), decodeByteArray.getHeight());
    }

    @NonNull
    @KeepForSdk
    public ByteBuffer j(@NonNull Image.Plane[] planeArr, int i10, int i11) {
        int i12 = i10 * i11;
        int i13 = i12 / 4;
        byte[] bArr = new byte[(i13 + i13 + i12)];
        ByteBuffer buffer = planeArr[1].getBuffer();
        ByteBuffer buffer2 = planeArr[2].getBuffer();
        int position = buffer2.position();
        int limit = buffer.limit();
        buffer2.position(position + 1);
        buffer.limit(limit - 1);
        int i14 = (i12 + i12) / 4;
        boolean z10 = buffer2.remaining() == i14 + -2 && buffer2.compareTo(buffer) == 0;
        buffer2.position(position);
        buffer.limit(limit);
        if (z10) {
            planeArr[0].getBuffer().get(bArr, 0, i12);
            ByteBuffer buffer3 = planeArr[1].getBuffer();
            planeArr[2].getBuffer().get(bArr, i12, 1);
            buffer3.get(bArr, i12 + 1, i14 - 1);
        } else {
            int i15 = i10;
            int i16 = i11;
            byte[] bArr2 = bArr;
            o(planeArr[0], i15, i16, bArr2, 0, 1);
            o(planeArr[1], i15, i16, bArr2, i12 + 1, 2);
            o(planeArr[2], i10, i11, bArr, i12, 2);
        }
        return ByteBuffer.wrap(bArr);
    }
}
