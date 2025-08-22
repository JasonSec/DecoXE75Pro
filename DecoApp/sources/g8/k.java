package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47348a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f47349b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47350c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47351d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f47352e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f47353f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f47354g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f47355h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final d1 f47356i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialCardView f47357j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f47358k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final LinearLayout f47359l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f47360m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f47361n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f47362o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final e1 f47363p;

    private k(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull d1 d1Var, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull LinearLayout linearLayout2, @NonNull g gVar, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull e1 e1Var) {
        this.f47348a = linearLayout;
        this.f47349b = fragmentContainerView;
        this.f47350c = tPSingleLineItemView;
        this.f47351d = textView;
        this.f47352e = tPSingleLineItemView2;
        this.f47353f = tPConstraintCardView;
        this.f47354g = tPSingleLineItemView3;
        this.f47355h = tPSingleLineItemView4;
        this.f47356i = d1Var;
        this.f47357j = materialCardView;
        this.f47358k = tPTwoLineItemView;
        this.f47359l = linearLayout2;
        this.f47360m = gVar;
        this.f47361n = textView2;
        this.f47362o = tPTextView;
        this.f47363p = e1Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.custom_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007c, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a0, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekday_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.k a(@androidx.annotation.NonNull android.view.View r20) {
        /*
            r0 = r20
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.advanced_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.fragment.app.FragmentContainerView r5 = (androidx.fragment.app.FragmentContainerView) r5
            if (r5 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bedtime_custom_item
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bedtime_description_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bedtime_every_day_item
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPSingleLineItemView r8 = (com.tplink.design.list.TPSingleLineItemView) r8
            if (r8 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bedtime_mode_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bedtime_off_item
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.bedtime_weekday_item
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.list.TPSingleLineItemView r11 = (com.tplink.design.list.TPSingleLineItemView) r11
            if (r11 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.custom_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b6
            g8.d1 r12 = g8.d1.a(r2)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.every_day_content_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.google.android.material.card.MaterialCardView r13 = (com.google.android.material.card.MaterialCardView) r13
            if (r13 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.every_day_content_item
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.list.TPTwoLineItemView r14 = (com.tplink.design.list.TPTwoLineItemView) r14
            if (r14 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.mode_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.LinearLayout r15 = (android.widget.LinearLayout) r15
            if (r15 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b6
            a7.g r16 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.text.TPTextView r18 = (com.tplink.design.text.TPTextView) r18
            if (r18 == 0) goto L_0x00b6
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekday_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00b6
            g8.e1 r19 = g8.e1.a(r2)
            g8.k r1 = new g8.k
            r3 = r1
            r4 = r0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r1
        L_0x00b6:
            android.content.res.Resources r0 = r20.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.k.a(android.view.View):g8.k");
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_bedtime, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47348a;
    }
}
