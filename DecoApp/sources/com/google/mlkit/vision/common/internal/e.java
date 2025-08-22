package com.google.mlkit.vision.common.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.InputImage;
import java.nio.ByteBuffer;

@KeepForSdk
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final GmsLogger f26700a = new GmsLogger("MLKitImageUtils", "");

    /* renamed from: b  reason: collision with root package name */
    private static final e f26701b = new e();

    private e() {
    }

    @NonNull
    @KeepForSdk
    public static e b() {
        return f26701b;
    }

    @NonNull
    @KeepForSdk
    public IObjectWrapper a(@NonNull InputImage inputImage) throws MlKitException {
        Object obj;
        int j10 = inputImage.j();
        if (j10 != -1) {
            if (j10 != 17) {
                if (j10 == 35) {
                    obj = inputImage.l();
                } else if (j10 != 842094169) {
                    int j11 = inputImage.j();
                    throw new MlKitException("Unsupported image format: " + j11, 3);
                }
            }
            obj = (ByteBuffer) Preconditions.checkNotNull(inputImage.h());
        } else {
            obj = (Bitmap) Preconditions.checkNotNull(inputImage.g());
        }
        return ObjectWrapper.wrap(obj);
    }

    @KeepForSdk
    public int c(@NonNull InputImage inputImage) {
        return inputImage.j();
    }

    @KeepForSdk
    public int d(@NonNull InputImage inputImage) {
        if (inputImage.j() == -1) {
            return ((Bitmap) Preconditions.checkNotNull(inputImage.g())).getAllocationByteCount();
        }
        if (inputImage.j() == 17 || inputImage.j() == 842094169) {
            return ((ByteBuffer) Preconditions.checkNotNull(inputImage.h())).limit();
        }
        if (inputImage.j() != 35) {
            return 0;
        }
        return (((Image.Plane[]) Preconditions.checkNotNull(inputImage.m()))[0].getBuffer().limit() * 3) / 2;
    }

    @KeepForSdk
    @Nullable
    public Matrix e(int i10, int i11, int i12) {
        if (i12 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate(((float) (-i10)) / 2.0f, ((float) (-i11)) / 2.0f);
        matrix.postRotate((float) (i12 * 90));
        int i13 = i12 % 2;
        int i14 = i13 != 0 ? i11 : i10;
        if (i13 == 0) {
            i10 = i11;
        }
        matrix.postTranslate(((float) i14) / 2.0f, ((float) i10) / 2.0f);
        return matrix;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:21|22) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x008e, code lost:
        r11.postScale(-1.0f, 1.0f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00a3, code lost:
        r7 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ab, code lost:
        if (r7 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ad, code lost:
        r11 = android.graphics.Bitmap.createBitmap(r9, 0, 0, r5, r6, r7, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b5, code lost:
        if (r9 == r11) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00b7, code lost:
        r9.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:?, code lost:
        return r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:?, code lost:
        return r9;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0049 */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0066 A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0067 A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0085 A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0087 A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008b A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0092 A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0096 A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009a A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x009e A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00a5 A[Catch:{ FileNotFoundException -> 0x00c4 }] */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap f(@androidx.annotation.NonNull android.content.ContentResolver r11, @androidx.annotation.NonNull android.net.Uri r12) throws java.io.IOException {
        /*
            r10 = this;
            java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
            java.lang.String r1 = "MLKitImageUtils"
            android.graphics.Bitmap r9 = android.provider.MediaStore.Images.Media.getBitmap(r11, r12)     // Catch:{ FileNotFoundException -> 0x00c4 }
            if (r9 == 0) goto L_0x00bc
            java.lang.String r2 = "content"
            java.lang.String r3 = r12.getScheme()     // Catch:{ FileNotFoundException -> 0x00c4 }
            boolean r2 = r2.equals(r3)     // Catch:{ FileNotFoundException -> 0x00c4 }
            r3 = 0
            r4 = 0
            if (r2 != 0) goto L_0x0025
            java.lang.String r2 = "file"
            java.lang.String r5 = r12.getScheme()     // Catch:{ FileNotFoundException -> 0x00c4 }
            boolean r2 = r2.equals(r5)     // Catch:{ FileNotFoundException -> 0x00c4 }
            if (r2 != 0) goto L_0x0025
            goto L_0x006d
        L_0x0025:
            r2 = 1
            java.io.InputStream r11 = r11.openInputStream(r12)     // Catch:{ IOException -> 0x0053 }
            if (r11 == 0) goto L_0x004a
            androidx.exifinterface.media.ExifInterface r5 = new androidx.exifinterface.media.ExifInterface     // Catch:{ all -> 0x0032 }
            r5.<init>((java.io.InputStream) r11)     // Catch:{ all -> 0x0032 }
            goto L_0x004b
        L_0x0032:
            r5 = move-exception
            r11.close()     // Catch:{ all -> 0x0037 }
            goto L_0x0049
        L_0x0037:
            r11 = move-exception
            java.lang.String r6 = "addSuppressed"
            java.lang.Class[] r7 = new java.lang.Class[r2]     // Catch:{ Exception -> 0x0049 }
            r7[r4] = r0     // Catch:{ Exception -> 0x0049 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r6, r7)     // Catch:{ Exception -> 0x0049 }
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x0049 }
            r6[r4] = r11     // Catch:{ Exception -> 0x0049 }
            r0.invoke(r5, r6)     // Catch:{ Exception -> 0x0049 }
        L_0x0049:
            throw r5     // Catch:{ IOException -> 0x0053 }
        L_0x004a:
            r5 = r3
        L_0x004b:
            if (r11 == 0) goto L_0x0064
            r11.close()     // Catch:{ IOException -> 0x0051 }
            goto L_0x0064
        L_0x0051:
            r11 = move-exception
            goto L_0x0055
        L_0x0053:
            r11 = move-exception
            r5 = r3
        L_0x0055:
            com.google.android.gms.common.internal.GmsLogger r0 = f26700a     // Catch:{ FileNotFoundException -> 0x00c4 }
            java.lang.String r6 = java.lang.String.valueOf(r12)     // Catch:{ FileNotFoundException -> 0x00c4 }
            java.lang.String r7 = "failed to open file to read rotation meta data: "
            java.lang.String r6 = r7.concat(r6)     // Catch:{ FileNotFoundException -> 0x00c4 }
            r0.e(r1, r6, r11)     // Catch:{ FileNotFoundException -> 0x00c4 }
        L_0x0064:
            if (r5 != 0) goto L_0x0067
            goto L_0x006d
        L_0x0067:
            java.lang.String r11 = "Orientation"
            int r4 = r5.getAttributeInt(r11, r2)     // Catch:{ FileNotFoundException -> 0x00c4 }
        L_0x006d:
            android.graphics.Matrix r11 = new android.graphics.Matrix     // Catch:{ FileNotFoundException -> 0x00c4 }
            r11.<init>()     // Catch:{ FileNotFoundException -> 0x00c4 }
            int r5 = r9.getWidth()     // Catch:{ FileNotFoundException -> 0x00c4 }
            int r6 = r9.getHeight()     // Catch:{ FileNotFoundException -> 0x00c4 }
            r0 = -1028390912(0xffffffffc2b40000, float:-90.0)
            r2 = 1119092736(0x42b40000, float:90.0)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8 = 1065353216(0x3f800000, float:1.0)
            switch(r4) {
                case 2: goto L_0x00a5;
                case 3: goto L_0x009e;
                case 4: goto L_0x009a;
                case 5: goto L_0x0096;
                case 6: goto L_0x0092;
                case 7: goto L_0x008b;
                case 8: goto L_0x0087;
                default: goto L_0x0085;
            }     // Catch:{ FileNotFoundException -> 0x00c4 }
        L_0x0085:
            r7 = r3
            goto L_0x00ab
        L_0x0087:
            r11.postRotate(r0)     // Catch:{ FileNotFoundException -> 0x00c4 }
            goto L_0x00a3
        L_0x008b:
            r11.postRotate(r0)     // Catch:{ FileNotFoundException -> 0x00c4 }
        L_0x008e:
            r11.postScale(r7, r8)     // Catch:{ FileNotFoundException -> 0x00c4 }
            goto L_0x00a3
        L_0x0092:
            r11.postRotate(r2)     // Catch:{ FileNotFoundException -> 0x00c4 }
            goto L_0x00a3
        L_0x0096:
            r11.postRotate(r2)     // Catch:{ FileNotFoundException -> 0x00c4 }
            goto L_0x008e
        L_0x009a:
            r11.postScale(r8, r7)     // Catch:{ FileNotFoundException -> 0x00c4 }
            goto L_0x00a3
        L_0x009e:
            r0 = 1127481344(0x43340000, float:180.0)
            r11.postRotate(r0)     // Catch:{ FileNotFoundException -> 0x00c4 }
        L_0x00a3:
            r7 = r11
            goto L_0x00ab
        L_0x00a5:
            android.graphics.Matrix r11 = new android.graphics.Matrix     // Catch:{ FileNotFoundException -> 0x00c4 }
            r11.<init>()     // Catch:{ FileNotFoundException -> 0x00c4 }
            goto L_0x008e
        L_0x00ab:
            if (r7 == 0) goto L_0x00bb
            r3 = 0
            r4 = 0
            r8 = 1
            r2 = r9
            android.graphics.Bitmap r11 = android.graphics.Bitmap.createBitmap(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ FileNotFoundException -> 0x00c4 }
            if (r9 == r11) goto L_0x00bb
            r9.recycle()     // Catch:{ FileNotFoundException -> 0x00c4 }
            r9 = r11
        L_0x00bb:
            return r9
        L_0x00bc:
            java.io.IOException r11 = new java.io.IOException     // Catch:{ FileNotFoundException -> 0x00c4 }
            java.lang.String r0 = "The image Uri could not be resolved."
            r11.<init>(r0)     // Catch:{ FileNotFoundException -> 0x00c4 }
            throw r11     // Catch:{ FileNotFoundException -> 0x00c4 }
        L_0x00c4:
            r11 = move-exception
            com.google.android.gms.common.internal.GmsLogger r0 = f26700a
            java.lang.String r12 = java.lang.String.valueOf(r12)
            java.lang.String r2 = "Could not open file: "
            java.lang.String r12 = r2.concat(r12)
            r0.e(r1, r12, r11)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.vision.common.internal.e.f(android.content.ContentResolver, android.net.Uri):android.graphics.Bitmap");
    }
}
