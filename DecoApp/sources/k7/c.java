package k7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33664a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f33665b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f33666c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f33667d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33668e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33669f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33670g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPLoadingIndicator f33671h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f33672i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f33673j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33674k;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView, @NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull RecyclerView recyclerView, @NonNull g gVar, @NonNull TextView textView3) {
        this.f33664a = constraintLayout;
        this.f33665b = tPTextView;
        this.f33666c = materialCardView;
        this.f33667d = materialCardView2;
        this.f33668e = tPTwoLineItemView;
        this.f33669f = textView;
        this.f33670g = textView2;
        this.f33671h = tPLoadingIndicator;
        this.f33672i = recyclerView;
        this.f33673j = gVar;
        this.f33674k = textView3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.c a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.customized_button_tip_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            com.tplink.design.text.TPTextView r4 = (com.tplink.design.text.TPTextView) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.cv_led_recycleView
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.google.android.material.card.MaterialCardView r5 = (com.google.android.material.card.MaterialCardView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.cv_led_status
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            com.google.android.material.card.MaterialCardView r6 = (com.google.android.material.card.MaterialCardView) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.item_status
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            com.tplink.design.list.TPTwoLineItemView r7 = (com.tplink.design.list.TPTwoLineItemView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.led_eco_tip
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.led_editable_notice_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.loading_indicator
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            com.tplink.design.indicator.TPLoadingIndicator r10 = (com.tplink.design.indicator.TPLoadingIndicator) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.recyclerView
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            androidx.recyclerview.widget.RecyclerView r11 = (androidx.recyclerview.widget.RecyclerView) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.g r12 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.tv_led_hint
            android.view.View r1 = t1.d.a(r14, r0)
            r13 = r1
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x0079
            k7.c r0 = new k7.c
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
        throw new UnsupportedOperationException("Method not decompiled: k7.c.a(android.view.View):k7.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_activity_led_control, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33664a;
    }
}
