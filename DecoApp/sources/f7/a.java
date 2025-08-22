package f7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001f\u0010 J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0007J$\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007J\u001c\u0010\u0016\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\bH\u0007J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0007J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0007R\u0014\u0010\u001e\u001a\u00020\n8\u0002XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006!"}, d2 = {"Lf7/a;", "", "Landroid/content/Context;", "context", "Ljava/io/File;", "file", "Landroid/graphics/Bitmap;", "c", "", "filePath", "", "g", "Landroid/net/Uri;", "uri", "h", "avatarUri", "Landroid/graphics/Matrix;", "matrix", "a", "imgFile", "bitmap", "Lkotlin/d1;", "b", "base64Data", "e", "Landroid/graphics/Bitmap$CompressFormat;", "format", "d", "f", "I", "AVATAR_MAX_SIZE", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f33119a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final int f33120b = 204800;

    private a() {
    }

    @JvmStatic
    @Nullable
    public static final Bitmap a(@NotNull Context context, @NotNull Uri uri, @Nullable Matrix matrix) throws IOException {
        String str;
        Bitmap bitmap;
        f0.p(context, "context");
        f0.p(uri, "avatarUri");
        Bitmap bitmap2 = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
        if (bitmap2 == null) {
            return null;
        }
        int width = bitmap2.getWidth();
        int height = bitmap2.getHeight();
        int min = Math.min(width, height);
        if (matrix != null) {
            bitmap = Bitmap.createBitmap(bitmap2, (width - min) / 2, (height - min) / 2, min, min, matrix, true);
            str = "{\n            Bitmap.cre…e\n            )\n        }";
        } else {
            Matrix matrix2 = new Matrix();
            matrix2.postRotate((float) h(context, uri));
            bitmap = Bitmap.createBitmap(bitmap2, (width - min) / 2, (height - min) / 2, min, min, matrix2, true);
            str = "{\n            val mt = M…e\n            )\n        }";
        }
        f0.o(bitmap, str);
        bitmap2.isRecycled();
        return bitmap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005e, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        kotlin.io.b.a(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0062, code lost:
        throw r8;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b(@org.jetbrains.annotations.Nullable java.io.File r7, @org.jetbrains.annotations.Nullable android.graphics.Bitmap r8) {
        /*
            if (r8 != 0) goto L_0x0003
            return
        L_0x0003:
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            int r0 = r8.getAllocationByteCount()
            r1 = 204800(0x32000, float:2.86986E-40)
            if (r0 <= r1) goto L_0x0030
            double r0 = (double) r0
            r2 = 4684869512372158464(0x4104000000000000, double:163840.0)
            double r0 = r0 / r2
            r2 = 1
            double r2 = (double) r2
            double r0 = java.lang.Math.sqrt(r0)
            double r2 = r2 / r0
            float r0 = (float) r2
            r5.postScale(r0, r0)
            r1 = 0
            r2 = 0
            int r3 = r8.getWidth()
            int r4 = r8.getHeight()
            r6 = 1
            r0 = r8
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5, r6)
        L_0x0030:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0063 }
            r0.<init>(r7)     // Catch:{ IOException -> 0x0063 }
            java.io.BufferedOutputStream r7 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x005c }
            r7.<init>(r0)     // Catch:{ all -> 0x005c }
            if (r8 == 0) goto L_0x0046
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch:{ all -> 0x0044 }
            r2 = 100
            r8.compress(r1, r2, r7)     // Catch:{ all -> 0x0044 }
            goto L_0x0046
        L_0x0044:
            r8 = move-exception
            goto L_0x0056
        L_0x0046:
            r7.flush()     // Catch:{ all -> 0x0044 }
            r0.flush()     // Catch:{ all -> 0x0044 }
            kotlin.d1 r8 = kotlin.d1.f92397a     // Catch:{ all -> 0x0044 }
            r8 = 0
            kotlin.io.b.a(r7, r8)     // Catch:{ all -> 0x005c }
            kotlin.io.b.a(r0, r8)     // Catch:{ IOException -> 0x0063 }
            goto L_0x006b
        L_0x0056:
            throw r8     // Catch:{ all -> 0x0057 }
        L_0x0057:
            r1 = move-exception
            kotlin.io.b.a(r7, r8)     // Catch:{ all -> 0x005c }
            throw r1     // Catch:{ all -> 0x005c }
        L_0x005c:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x005e }
        L_0x005e:
            r8 = move-exception
            kotlin.io.b.a(r0, r7)     // Catch:{ IOException -> 0x0063 }
            throw r8     // Catch:{ IOException -> 0x0063 }
        L_0x0063:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            td.a.f(r7)
        L_0x006b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f7.a.b(java.io.File, android.graphics.Bitmap):void");
    }

    @JvmStatic
    @Nullable
    public static final Bitmap c(@Nullable Context context, @Nullable File file) {
        if (file == null || context == null) {
            return null;
        }
        int g10 = g(file.getAbsolutePath());
        Matrix matrix = new Matrix();
        matrix.postRotate((float) g10);
        try {
            Uri fromFile = Uri.fromFile(file);
            f0.o(fromFile, "fromFile(file)");
            if (g10 == 0) {
                matrix = null;
            }
            return a(context, fromFile, matrix);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final String d(@NotNull Bitmap bitmap, @NotNull Bitmap.CompressFormat compressFormat) {
        f0.p(bitmap, "bitmap");
        f0.p(compressFormat, "format");
        String str = compressFormat == Bitmap.CompressFormat.PNG ? "data:image/png;base64," : compressFormat == Bitmap.CompressFormat.JPEG ? "data:image/jpeg;base64," : "";
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return str + Base64.encodeToString(byteArray, 2);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap e(@NotNull String str) {
        f0.p(str, "base64Data");
        byte[] decode = Base64.decode(str, 2);
        f0.o(decode, "decode(base64Data, Base64.NO_WRAP)");
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    @JvmStatic
    @NotNull
    public static final String f(@NotNull Bitmap bitmap, @NotNull Bitmap.CompressFormat compressFormat) {
        f0.p(bitmap, "bitmap");
        f0.p(compressFormat, "format");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
        String s10 = xd.a.s(byteArrayOutputStream.toByteArray());
        f0.o(s10, "getMD5String(imageByte)");
        return s10;
    }

    @JvmStatic
    public static final int g(@Nullable String str) {
        try {
            f0.m(str);
            int attributeInt = new ExifInterface(str).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e10) {
            td.a.f(e10.toString());
            return 0;
        }
    }

    @JvmStatic
    public static final int h(@NotNull Context context, @NotNull Uri uri) {
        f0.p(context, "context");
        f0.p(uri, "uri");
        int i10 = 0;
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream != null) {
                int attributeInt = new ExifInterface(openInputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt == 3) {
                    i10 = 180;
                } else if (attributeInt == 6) {
                    i10 = 90;
                } else if (attributeInt == 8) {
                    i10 = 270;
                }
            } else {
                openInputStream = null;
            }
            if (openInputStream != null) {
                openInputStream.close();
            }
        } catch (IOException e10) {
            td.a.f(e10.toString());
        }
        return i10;
    }
}
