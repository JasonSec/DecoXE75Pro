package r9;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.apps.feature.subscription.c;
import t1.c;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51840a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f51841b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f51842c;

    private b(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull g gVar) {
        this.f51840a = linearLayout;
        this.f51841b = fragmentContainerView;
        this.f51842c = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.apps.feature.subscription.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r9.b a(@androidx.annotation.NonNull android.view.View r3) {
        /*
            int r0 = com.tplink.apps.feature.subscription.c.d.billing_fragment_container_fl
            android.view.View r1 = t1.d.a(r3, r0)
            androidx.fragment.app.FragmentContainerView r1 = (androidx.fragment.app.FragmentContainerView) r1
            if (r1 == 0) goto L_0x001e
            int r0 = com.tplink.apps.feature.subscription.c.d.toolbar
            android.view.View r2 = t1.d.a(r3, r0)
            if (r2 == 0) goto L_0x001e
            a7.g r0 = a7.g.a(r2)
            r9.b r2 = new r9.b
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: r9.b.a(android.view.View):r9.b");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.activity_promotion_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51840a;
    }
}
