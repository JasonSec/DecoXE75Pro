package androidx.camera.view.transform;

import android.content.ContentResolver;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.impl.utils.u;
import androidx.camera.view.TransformExperimental;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

@RequiresApi(21)
@TransformExperimental
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f5332a;

    @NonNull
    public d a(@NonNull ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        InputStream openInputStream = contentResolver.openInputStream(uri);
        try {
            d c10 = c(openInputStream);
            if (openInputStream != null) {
                openInputStream.close();
            }
            return c10;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    @NonNull
    public d b(@NonNull File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            d c10 = c(fileInputStream);
            fileInputStream.close();
            return c10;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    @NonNull
    public d c(@NonNull InputStream inputStream) throws IOException {
        m l10 = m.l(inputStream);
        Rect rect = new Rect(0, 0, l10.x(), l10.r());
        Matrix b10 = u.b(rect);
        if (this.f5332a) {
            b10.postConcat(u.a(l10.u(), l10.x(), l10.r()));
        }
        return new d(b10, u.k(rect));
    }

    public boolean d() {
        return this.f5332a;
    }

    public void e(boolean z10) {
        this.f5332a = z10;
    }
}
