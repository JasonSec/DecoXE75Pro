package y7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35401a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f35402b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f35403c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f35404d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f35405e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f35406f;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull ConstraintLayout constraintLayout2, @NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f35401a = constraintLayout;
        this.f35402b = tPBlankView;
        this.f35403c = constraintLayout2;
        this.f35404d = nestedScrollView;
        this.f35405e = recyclerView;
        this.f35406f = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.nat.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y7.k a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.nat.c.b.bv_loading
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            com.tplink.design.blank.TPBlankView r4 = (com.tplink.design.blank.TPBlankView) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.cv_client
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            if (r5 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.nested_scroll_view
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            androidx.core.widget.NestedScrollView r6 = (androidx.core.widget.NestedScrollView) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.rv_list
            android.view.View r1 = t1.d.a(r9, r0)
            r7 = r1
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            if (r7 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r8 = a7.g.a(r1)
            y7.k r0 = new y7.k
            r3 = r9
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r0
        L_0x0042:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.k.a(android.view.View):y7.k");
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_fragment_address_reservation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35401a;
    }
}
