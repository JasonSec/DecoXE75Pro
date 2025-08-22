package androidx.browser.trusted;

import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;

public final class p {

    /* renamed from: b  reason: collision with root package name */
    private static final String f2736b = "Token";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final r f2737a;

    private p(@NonNull r rVar) {
        this.f2737a = rVar;
    }

    @Nullable
    public static p a(@NonNull String str, @NonNull PackageManager packageManager) {
        List<byte[]> b10 = o.b(str, packageManager);
        if (b10 == null) {
            return null;
        }
        try {
            return new p(r.c(str, b10));
        } catch (IOException e10) {
            Log.e("Token", "Exception when creating token.", e10);
            return null;
        }
    }

    @NonNull
    public static p b(@NonNull byte[] bArr) {
        return new p(r.e(bArr));
    }

    public boolean c(@NonNull String str, @NonNull PackageManager packageManager) {
        return o.d(str, packageManager, this.f2737a);
    }

    @NonNull
    public byte[] d() {
        return this.f2737a.j();
    }
}
