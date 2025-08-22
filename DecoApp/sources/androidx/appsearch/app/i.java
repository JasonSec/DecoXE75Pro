package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.collection.c;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.Set;

public final class i {

    /* renamed from: b  reason: collision with root package name */
    private static final String f1854b = "version";

    /* renamed from: c  reason: collision with root package name */
    private static final String f1855c = "schemas";

    /* renamed from: a  reason: collision with root package name */
    private final Bundle f1856a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private int f1857a = 0;

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<Bundle> f1858b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        private boolean f1859c = false;

        private void c() {
            if (this.f1859c) {
                this.f1858b = new ArrayList<>(this.f1858b);
                this.f1859c = false;
            }
        }

        @NonNull
        public a a(@NonNull AppSearchSchema appSearchSchema) {
            r.l(appSearchSchema);
            c();
            this.f1858b.add(appSearchSchema.c());
            return this;
        }

        @NonNull
        public i b() {
            Bundle bundle = new Bundle();
            bundle.putInt(i.f1854b, this.f1857a);
            bundle.putParcelableArrayList(i.f1855c, this.f1858b);
            this.f1859c = true;
            return new i(bundle);
        }

        @NonNull
        public a d(@IntRange(from = 0) int i10) {
            c();
            this.f1857a = i10;
            return this;
        }
    }

    i(@NonNull Bundle bundle) {
        this.f1856a = (Bundle) r.l(bundle);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Bundle a() {
        return this.f1856a;
    }

    @NonNull
    public Set<AppSearchSchema> b() {
        ArrayList parcelableArrayList = this.f1856a.getParcelableArrayList(f1855c);
        c cVar = new c(parcelableArrayList.size());
        for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
            cVar.add(new AppSearchSchema((Bundle) parcelableArrayList.get(i10)));
        }
        return cVar;
    }

    @IntRange(from = 0)
    public int c() {
        return this.f1856a.getInt(f1854b);
    }
}
