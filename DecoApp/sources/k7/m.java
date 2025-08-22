package k7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33740a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f33741b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f33742c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f33743d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPLoadingIndicator f33744e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f33745f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f33746g;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f33740a = constraintLayout;
        this.f33741b = materialCardView;
        this.f33742c = materialCardView2;
        this.f33743d = tPSingleLineItemView;
        this.f33744e = tPLoadingIndicator;
        this.f33745f = recyclerView;
        this.f33746g = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.m a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.cv_item_reboot_schedule
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            com.google.android.material.card.MaterialCardView r4 = (com.google.android.material.card.MaterialCardView) r4
            if (r4 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.cv_recyclerView
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            com.google.android.material.card.MaterialCardView r5 = (com.google.android.material.card.MaterialCardView) r5
            if (r5 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.item_reboot_schedule
            android.view.View r1 = t1.d.a(r10, r0)
            r6 = r1
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.loading_indicator
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            com.tplink.design.indicator.TPLoadingIndicator r7 = (com.tplink.design.indicator.TPLoadingIndicator) r7
            if (r7 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.recyclerView
            android.view.View r1 = t1.d.a(r10, r0)
            r8 = r1
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x004d
            a7.g r9 = a7.g.a(r1)
            k7.m r0 = new k7.m
            r3 = r10
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        L_0x004d:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k7.m.a(android.view.View):k7.m");
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_fragment_reboot_schedule, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33740a;
    }
}
