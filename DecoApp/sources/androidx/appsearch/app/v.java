package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;

public class v {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1959b = "sizeBytes";

    /* renamed from: c  reason: collision with root package name */
    private static final String f1960c = "aliveDocumentsCount";

    /* renamed from: d  reason: collision with root package name */
    private static final String f1961d = "aliveNamespacesCount";

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f1962a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private long f1963a;

        /* renamed from: b  reason: collision with root package name */
        private int f1964b;

        /* renamed from: c  reason: collision with root package name */
        private int f1965c;

        @NonNull
        public v a() {
            Bundle bundle = new Bundle();
            bundle.putLong(v.f1959b, this.f1963a);
            bundle.putInt(v.f1960c, this.f1964b);
            bundle.putInt(v.f1961d, this.f1965c);
            return new v(bundle);
        }

        @NonNull
        public a b(int i10) {
            this.f1964b = i10;
            return this;
        }

        @NonNull
        public a c(int i10) {
            this.f1965c = i10;
            return this;
        }

        @NonNull
        public a d(long j10) {
            this.f1963a = j10;
            return this;
        }
    }

    v(@NonNull Bundle bundle) {
        this.f1962a = (Bundle) r.l(bundle);
    }

    public int a() {
        return this.f1962a.getInt(f1960c);
    }

    public int b() {
        return this.f1962a.getInt(f1961d);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle c() {
        return this.f1962a;
    }

    public long d() {
        return this.f1962a.getLong(f1959b);
    }
}
