package androidx.appsearch.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class r {

    /* renamed from: d  reason: collision with root package name */
    public static final String f1921d = "results";

    /* renamed from: e  reason: collision with root package name */
    public static final String f1922e = "nextPageToken";

    /* renamed from: a  reason: collision with root package name */
    private final long f1923a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private List<q> f1924b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f1925c;

    public r(@NonNull Bundle bundle) {
        Bundle bundle2 = (Bundle) androidx.core.util.r.l(bundle);
        this.f1925c = bundle2;
        this.f1923a = bundle2.getLong(f1922e);
    }

    @NonNull
    public Bundle a() {
        return this.f1925c;
    }

    public long b() {
        return this.f1923a;
    }

    @NonNull
    public List<q> c() {
        if (this.f1924b == null) {
            ArrayList parcelableArrayList = this.f1925c.getParcelableArrayList(f1921d);
            if (parcelableArrayList == null) {
                this.f1924b = Collections.emptyList();
            } else {
                this.f1924b = new ArrayList(parcelableArrayList.size());
                for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                    this.f1924b.add(new q((Bundle) parcelableArrayList.get(i10)));
                }
            }
        }
        return this.f1924b;
    }
}
