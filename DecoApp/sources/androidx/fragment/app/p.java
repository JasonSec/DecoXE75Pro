package androidx.fragment.app;

import android.content.res.Configuration;
import androidx.core.util.d;

public final /* synthetic */ class p implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f11796a;

    public /* synthetic */ p(FragmentManager fragmentManager) {
        this.f11796a = fragmentManager;
    }

    public final void accept(Object obj) {
        this.f11796a.f1((Configuration) obj);
    }
}
