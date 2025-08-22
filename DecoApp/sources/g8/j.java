package g8;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.searchview.TPSearchBar;
import t1.c;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f47332a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f47333b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47334c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSearchBar f47335d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final h f47336e;

    private j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPSearchBar tPSearchBar, @NonNull h hVar) {
        this.f47332a = coordinatorLayout;
        this.f47333b = recyclerView;
        this.f47334c = textView;
        this.f47335d = tPSearchBar;
        this.f47336e = hVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.top_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.j a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_rv
            android.view.View r1 = t1.d.a(r8, r0)
            r4 = r1
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            if (r4 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.filter_description_tv
            android.view.View r1 = t1.d.a(r8, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.search_bar
            android.view.View r1 = t1.d.a(r8, r0)
            r6 = r1
            com.tplink.design.searchview.TPSearchBar r6 = (com.tplink.design.searchview.TPSearchBar) r6
            if (r6 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.top_bar
            android.view.View r1 = t1.d.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            a7.h r7 = a7.h.a(r1)
            g8.j r0 = new g8.j
            r3 = r8
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        L_0x0037:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r8 = r1.concat(r8)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.j.a(android.view.View):g8.j");
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_app_block, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f47332a;
    }
}
