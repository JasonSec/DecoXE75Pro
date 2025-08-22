package o7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.internet.c;
import t1.c;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33838a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f33839b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f33840c;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull g gVar) {
        this.f33838a = constraintLayout;
        this.f33839b = fragmentContainerView;
        this.f33840c = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.apps.feature.internet.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o7.a a(@androidx.annotation.NonNull android.view.View r3) {
        /*
            int r0 = com.tplink.apps.feature.internet.c.b.internet_connection_container
            android.view.View r1 = t1.d.a(r3, r0)
            androidx.fragment.app.FragmentContainerView r1 = (androidx.fragment.app.FragmentContainerView) r1
            if (r1 == 0) goto L_0x001e
            int r0 = com.tplink.apps.feature.internet.c.b.toolbar
            android.view.View r2 = t1.d.a(r3, r0)
            if (r2 == 0) goto L_0x001e
            a7.g r0 = a7.g.a(r2)
            o7.a r2 = new o7.a
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2.<init>(r3, r1, r0)
            return r2
        L_0x001e:
            android.content.res.Resources r3 = r3.getResources()
            java.lang.String r3 = r3.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.a.a(android.view.View):o7.a");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_activity_internet_connection, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33838a;
    }
}
