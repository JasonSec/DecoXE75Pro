package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPRefreshLayout f51440a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPLoadingIndicator f51441b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final p f51442c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f51443d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f51444e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPRefreshLayout f51445f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f51446g;

    private h(@NonNull TPRefreshLayout tPRefreshLayout, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull p pVar, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPRefreshLayout tPRefreshLayout2, @NonNull RecyclerView recyclerView) {
        this.f51440a = tPRefreshLayout;
        this.f51441b = tPLoadingIndicator;
        this.f51442c = pVar;
        this.f51443d = materialCardView;
        this.f51444e = tPSingleLineItemView;
        this.f51445f = tPRefreshLayout2;
        this.f51446g = recyclerView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = com.tplink.apps.feature.smart.smartaction.c.C0358c.shortcut_empty_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static p9.h a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.smart.smartaction.c.C0358c.loading_indicator
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            com.tplink.design.indicator.TPLoadingIndicator r4 = (com.tplink.design.indicator.TPLoadingIndicator) r4
            if (r4 == 0) goto L_0x0043
            int r0 = com.tplink.apps.feature.smart.smartaction.c.C0358c.shortcut_empty_layout
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x0043
            p9.p r5 = p9.p.a(r1)
            int r0 = com.tplink.apps.feature.smart.smartaction.c.C0358c.shortcut_history_cv
            android.view.View r1 = t1.d.a(r10, r0)
            r6 = r1
            com.google.android.material.card.MaterialCardView r6 = (com.google.android.material.card.MaterialCardView) r6
            if (r6 == 0) goto L_0x0043
            int r0 = com.tplink.apps.feature.smart.smartaction.c.C0358c.shortcut_history_item
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x0043
            r8 = r10
            com.tplink.design.layout.TPRefreshLayout r8 = (com.tplink.design.layout.TPRefreshLayout) r8
            int r0 = com.tplink.apps.feature.smart.smartaction.c.C0358c.shortcut_rv
            android.view.View r1 = t1.d.a(r10, r0)
            r9 = r1
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L_0x0043
            p9.h r10 = new p9.h
            r2 = r10
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r10
        L_0x0043:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p9.h.a(android.view.View):p9.h");
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_fragment_smart_shortcut_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPRefreshLayout getRoot() {
        return this.f51440a;
    }
}
