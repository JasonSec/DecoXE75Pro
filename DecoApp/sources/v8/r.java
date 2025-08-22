package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52442a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52443b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f52444c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f52445d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52446e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final x f52447f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52448g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f52449h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPLoadingIndicator f52450i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52451j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RelativeLayout f52452k;

    private r(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull x xVar, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout) {
        this.f52442a = constraintLayout;
        this.f52443b = tPConstraintCardView;
        this.f52444c = tPTwoLineItemView;
        this.f52445d = tPConstraintCardView2;
        this.f52446e = textView;
        this.f52447f = xVar;
        this.f52448g = imageView;
        this.f52449h = constraintLayout2;
        this.f52450i = tPLoadingIndicator;
        this.f52451j = textView2;
        this.f52452k = relativeLayout;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.device_item;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.r a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.smart.management.c.e.action_card
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.automation_item
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.tplink.design.list.TPTwoLineItemView r5 = (com.tplink.design.list.TPTwoLineItemView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.bg_card
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.description_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.device_item
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            v8.x r8 = v8.x.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.shortcut_icon_iv
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.shortcut_layout
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.shortcut_loading
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            com.tplink.design.indicator.TPLoadingIndicator r11 = (com.tplink.design.indicator.TPLoadingIndicator) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.shortcut_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r12 = r1
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.smart.management.c.e.test_pag_view
            android.view.View r1 = t1.d.a(r14, r0)
            r13 = r1
            android.widget.RelativeLayout r13 = (android.widget.RelativeLayout) r13
            if (r13 == 0) goto L_0x0079
            v8.r r0 = new v8.r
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
        throw new UnsupportedOperationException("Method not decompiled: v8.r.a(android.view.View):v8.r");
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_smart_guide_page, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52442a;
    }
}
