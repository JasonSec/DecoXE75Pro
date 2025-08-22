package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47484a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f47485b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f47486c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f47487d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47488e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f47489f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPRefreshLayout f47490g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f47491h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSearchBar f47492i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f47493j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f47494k;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull TextView textView2, @NonNull TPSearchBar tPSearchBar, @NonNull g gVar, @NonNull TPTextView tPTextView) {
        this.f47484a = constraintLayout;
        this.f47485b = fragmentContainerView;
        this.f47486c = tPBlankView;
        this.f47487d = recyclerView;
        this.f47488e = textView;
        this.f47489f = tPLoadingIndicator;
        this.f47490g = tPRefreshLayout;
        this.f47491h = textView2;
        this.f47492i = tPSearchBar;
        this.f47493j = gVar;
        this.f47494k = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.p a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.advanced_ll
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            androidx.fragment.app.FragmentContainerView r4 = (androidx.fragment.app.FragmentContainerView) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.blank_view
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.tplink.design.blank.TPBlankView r5 = (com.tplink.design.blank.TPBlankView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_rv
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.filter_description_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.loading_indicator
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            com.tplink.design.indicator.TPLoadingIndicator r8 = (com.tplink.design.indicator.TPLoadingIndicator) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.refresh_layout
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            com.tplink.design.layout.TPRefreshLayout r9 = (com.tplink.design.layout.TPRefreshLayout) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.refresh_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.search_bar
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            com.tplink.design.searchview.TPSearchBar r11 = (com.tplink.design.searchview.TPSearchBar) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.g r12 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r13 = r1
            com.tplink.design.text.TPTextView r13 = (com.tplink.design.text.TPTextView) r13
            if (r13 == 0) goto L_0x0079
            g8.p r0 = new g8.p
            r3 = r14
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x0079:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.p.a(android.view.View):g8.p");
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_dpi_filter_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47484a;
    }
}
