package androidx.camera.core.imagecapture;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.processing.t;
import com.google.auto.value.AutoValue;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;

@RequiresApi(api = 21)
class s implements androidx.camera.core.processing.s<a, ImageCapture.p> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4113a = "CameraX";

    /* renamed from: b  reason: collision with root package name */
    private static final String f4114b = ".tmp";

    /* renamed from: c  reason: collision with root package name */
    private static final int f4115c = 1024;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4116d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f4117e = 0;

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a c(@NonNull t<byte[]> tVar, @NonNull ImageCapture.o oVar) {
            return new e(tVar, oVar);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract ImageCapture.o a();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract t<byte[]> b();
    }

    s() {
    }

    private static Uri b(@NonNull File file, @NonNull File file2) throws ImageCaptureException {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new ImageCaptureException(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), (Throwable) null);
    }

    private static Uri c(@NonNull File file, @NonNull ImageCapture.o oVar) throws ImageCaptureException {
        ContentResolver a10 = oVar.a();
        Objects.requireNonNull(a10);
        ContentValues contentValues = oVar.b() != null ? new ContentValues(oVar.b()) : new ContentValues();
        k(contentValues, 1);
        Uri insert = a10.insert(oVar.f(), contentValues);
        if (insert != null) {
            try {
                f(file, insert, a10);
                m(insert, a10, 0);
                return insert;
            } catch (IOException e10) {
                throw new ImageCaptureException(1, "Failed to write to MediaStore URI: " + insert, e10);
            } catch (Throwable th2) {
                m(insert, a10, 0);
                throw th2;
            }
        } else {
            throw new ImageCaptureException(1, "Failed to insert a MediaStore URI.", (Throwable) null);
        }
    }

    private static void d(@NonNull File file, @NonNull OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    outputStream.write(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    @Nullable
    private static Uri e(@NonNull File file, @NonNull ImageCapture.o oVar) throws ImageCaptureException {
        if (i(oVar)) {
            return c(file, oVar);
        }
        if (j(oVar)) {
            try {
                OutputStream e10 = oVar.e();
                Objects.requireNonNull(e10);
                d(file, e10);
                return null;
            } catch (IOException unused) {
                throw new ImageCaptureException(1, "Failed to write to OutputStream.", (Throwable) null);
            }
        } else if (h(oVar)) {
            File c10 = oVar.c();
            Objects.requireNonNull(c10);
            return b(file, c10);
        } else {
            throw new ImageCaptureException(0, "Invalid OutputFileOptions", (Throwable) null);
        }
    }

    private static void f(@NonNull File file, @NonNull Uri uri, @NonNull ContentResolver contentResolver) throws IOException {
        OutputStream openOutputStream = contentResolver.openOutputStream(uri);
        if (openOutputStream != null) {
            try {
                d(file, openOutputStream);
                openOutputStream.close();
                return;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else {
            throw new FileNotFoundException(uri + " cannot be resolved.");
        }
        throw th;
    }

    @NonNull
    private static File g(@NonNull ImageCapture.o oVar) throws ImageCaptureException {
        try {
            File c10 = oVar.c();
            if (c10 == null) {
                return File.createTempFile(f4113a, ".tmp");
            }
            String parent = c10.getParent();
            return new File(parent, f4113a + UUID.randomUUID().toString() + ".tmp");
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to create temp file.", e10);
        }
    }

    private static boolean h(ImageCapture.o oVar) {
        return oVar.c() != null;
    }

    private static boolean i(ImageCapture.o oVar) {
        return (oVar.f() == null || oVar.a() == null || oVar.b() == null) ? false : true;
    }

    private static boolean j(ImageCapture.o oVar) {
        return oVar.e() != null;
    }

    private static void k(@NonNull ContentValues contentValues, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i10));
        }
    }

    private static void l(@NonNull File file, @NonNull m mVar, @NonNull ImageCapture.o oVar, int i10) throws ImageCaptureException {
        try {
            m i11 = m.i(file);
            mVar.h(i11);
            if (i11.v() == 0 && i10 != 0) {
                i11.E(i10);
            }
            ImageCapture.l d10 = oVar.d();
            if (d10.b()) {
                i11.m();
            }
            if (d10.d()) {
                i11.n();
            }
            if (d10.a() != null) {
                i11.b(d10.a());
            }
            i11.F();
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to update Exif data", e10);
        }
    }

    private static void m(@NonNull Uri uri, @NonNull ContentResolver contentResolver, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            k(contentValues, i10);
            contentResolver.update(uri, contentValues, (String) null, (String[]) null);
        }
    }

    private static void n(@NonNull File file, @NonNull byte[] bArr) throws ImageCaptureException {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            return;
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to write to temp file", e10);
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    @NonNull
    /* renamed from: a */
    public ImageCapture.p apply(@NonNull a aVar) throws ImageCaptureException {
        t<byte[]> b10 = aVar.b();
        ImageCapture.o a10 = aVar.a();
        File g10 = g(a10);
        n(g10, b10.c());
        m d10 = b10.d();
        Objects.requireNonNull(d10);
        l(g10, d10, a10, b10.f());
        return new ImageCapture.p(e(g10, a10));
    }
}
