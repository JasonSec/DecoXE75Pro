package androidx.core.content;

import android.content.LocusId;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;

public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    private final String f8660a;

    /* renamed from: b  reason: collision with root package name */
    private final LocusId f8661b;

    @RequiresApi(29)
    private static class a {
        private a() {
        }

        @NonNull
        static LocusId a(@NonNull String str) {
            return new LocusId(str);
        }

        @NonNull
        static String b(@NonNull LocusId locusId) {
            return locusId.getId();
        }
    }

    public i0(@NonNull String str) {
        this.f8660a = (String) r.q(str, "id cannot be empty");
        this.f8661b = Build.VERSION.SDK_INT >= 29 ? a.a(str) : null;
    }

    @NonNull
    private String b() {
        int length = this.f8660a.length();
        return length + "_chars";
    }

    @RequiresApi(29)
    @NonNull
    public static i0 d(@NonNull LocusId locusId) {
        r.m(locusId, "locusId cannot be null");
        return new i0((String) r.q(a.b(locusId), "id cannot be empty"));
    }

    @NonNull
    public String a() {
        return this.f8660a;
    }

    @RequiresApi(29)
    @NonNull
    public LocusId c() {
        return this.f8661b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i0.class != obj.getClass()) {
            return false;
        }
        String str = this.f8660a;
        String str2 = ((i0) obj).f8660a;
        return str == null ? str2 == null : str.equals(str2);
    }

    public int hashCode() {
        String str = this.f8660a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    @NonNull
    public String toString() {
        return "LocusIdCompat[" + b() + "]";
    }
}
