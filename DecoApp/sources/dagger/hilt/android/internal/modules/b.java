package dagger.hilt.android.internal.modules;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import dagger.internal.e;
import dagger.internal.j;
import sl.a;

@ScopeMetadata("dagger.Reusable")
@DaggerGenerated
@QualifierMetadata
public final class b implements e<FragmentActivity> {

    /* renamed from: a  reason: collision with root package name */
    private final a<Activity> f80251a;

    public b(a<Activity> aVar) {
        this.f80251a = aVar;
    }

    public static b a(a<Activity> aVar) {
        return new b(aVar);
    }

    public static FragmentActivity c(Activity activity) {
        return (FragmentActivity) j.f(a.b(activity));
    }

    /* renamed from: b */
    public FragmentActivity get() {
        return c(this.f80251a.get());
    }
}
