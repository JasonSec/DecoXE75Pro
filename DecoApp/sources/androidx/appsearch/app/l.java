package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import k.a;

public class l {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1860b = "packageName";

    /* renamed from: c  reason: collision with root package name */
    private static final String f1861c = "sha256Certificate";

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f1862a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public l(@NonNull Bundle bundle) {
        this.f1862a = (Bundle) r.l(bundle);
    }

    public l(@NonNull String str, @NonNull byte[] bArr) {
        Bundle bundle = new Bundle();
        this.f1862a = bundle;
        bundle.putString(f1860b, str);
        bundle.putByteArray(f1861c, bArr);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle a() {
        return this.f1862a;
    }

    @NonNull
    public String b() {
        return (String) r.l(this.f1862a.getString(f1860b));
    }

    @NonNull
    public byte[] c() {
        return (byte[]) r.l(this.f1862a.getByteArray(f1861c));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l)) {
            return false;
        }
        return a.c(this.f1862a, ((l) obj).f1862a);
    }

    public int hashCode() {
        return a.d(this.f1862a);
    }
}
