package v9;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.tss.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52599a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52600b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52601c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52602d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f52603e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52604f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f52605g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f52606h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f52607i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f52608j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f52609k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f52610l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f52611m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f52612n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f52613o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f52614p;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView3) {
        this.f52599a = constraintLayout;
        this.f52600b = imageView;
        this.f52601c = textView;
        this.f52602d = textView2;
        this.f52603e = tPConstraintCardView;
        this.f52604f = tPConstraintCardView2;
        this.f52605g = tPConstraintCardView3;
        this.f52606h = tPTwoLineItemView;
        this.f52607i = tPTwoLineItemView2;
        this.f52608j = tPTwoLineItemView3;
        this.f52609k = tPTwoLineItemView4;
        this.f52610l = tPTwoLineItemView5;
        this.f52611m = tPTwoLineItemView6;
        this.f52612n = gVar;
        this.f52613o = tPConstraintCardView4;
        this.f52614p = textView3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        r1 = com.tplink.apps.feature.tss.c.C0367c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v9.b a(@androidx.annotation.NonNull android.view.View r20) {
        /*
            r0 = r20
            int r1 = com.tplink.apps.feature.tss.c.C0367c.device_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.device_mac
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.device_model
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_cv_0
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.card.TPConstraintCardView r8 = (com.tplink.design.card.TPConstraintCardView) r8
            if (r8 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_cv_1
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_cv_2
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.card.TPConstraintCardView r10 = (com.tplink.design.card.TPConstraintCardView) r10
            if (r10 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_item_0
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.list.TPTwoLineItemView r11 = (com.tplink.design.list.TPTwoLineItemView) r11
            if (r11 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_item_1
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.list.TPTwoLineItemView r12 = (com.tplink.design.list.TPTwoLineItemView) r12
            if (r12 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_item_2
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_item_3
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.list.TPTwoLineItemView r14 = (com.tplink.design.list.TPTwoLineItemView) r14
            if (r14 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_item_4
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.list.TPTwoLineItemView r15 = (com.tplink.design.list.TPTwoLineItemView) r15
            if (r15 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.flow_item_5
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPTwoLineItemView r16 = (com.tplink.design.list.TPTwoLineItemView) r16
            if (r16 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b5
            a7.g r17 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.tss.c.C0367c.tss_device_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.card.TPConstraintCardView r18 = (com.tplink.design.card.TPConstraintCardView) r18
            if (r18 == 0) goto L_0x00b5
            int r1 = com.tplink.apps.feature.tss.c.C0367c.tss_device_title
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            android.widget.TextView r19 = (android.widget.TextView) r19
            if (r19 == 0) goto L_0x00b5
            v9.b r1 = new v9.b
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        L_0x00b5:
            android.content.res.Resources r0 = r20.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v9.b.a(android.view.View):v9.b");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_tss_activity_quick_setup_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52599a;
    }
}
