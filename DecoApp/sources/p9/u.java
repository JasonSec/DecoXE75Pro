package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.slider.Slider;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f51532a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f51533b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f51534c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f51535d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Slider f51536e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f51537f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51538g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f51539h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final q f51540i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f51541j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final r f51542k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f51543l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final s f51544m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f51545n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TabLayout f51546o;

    private u(@NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView2, @NonNull Slider slider, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull q qVar, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull r rVar, @NonNull TextView textView2, @NonNull s sVar, @NonNull TextView textView3, @NonNull TabLayout tabLayout) {
        this.f51532a = nestedScrollView;
        this.f51533b = imageView;
        this.f51534c = tPConstraintCardView;
        this.f51535d = imageView2;
        this.f51536e = slider;
        this.f51537f = tPTwoLineItemView;
        this.f51538g = textView;
        this.f51539h = tPConstraintCardView2;
        this.f51540i = qVar;
        this.f51541j = tPTwoLineItemView2;
        this.f51542k = rVar;
        this.f51543l = textView2;
        this.f51544m = sVar;
        this.f51545n = textView3;
        this.f51546o = tabLayout;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_color_picker_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_color_temperature_layout;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007d, code lost:
        r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_effect_picker_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static p9.u a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_brightness_bright
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_brightness_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_brightness_dark
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_brightness_slider
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.google.android.material.slider.Slider r8 = (com.google.android.material.slider.Slider) r8
            if (r8 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_brightness_switch_item
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.list.TPTwoLineItemView r9 = (com.tplink.design.list.TPTwoLineItemView) r9
            if (r9 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_brightness_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_color_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.card.TPConstraintCardView r11 = (com.tplink.design.card.TPConstraintCardView) r11
            if (r11 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_color_picker_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00ab
            p9.q r12 = p9.q.a(r2)
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_color_switch_item
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPTwoLineItemView r13 = (com.tplink.design.list.TPTwoLineItemView) r13
            if (r13 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_color_temperature_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00ab
            p9.r r14 = p9.r.a(r2)
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_color_tip_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_effect_picker_layout
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00ab
            p9.s r16 = p9.s.a(r2)
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_not_support_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00ab
            int r1 = com.tplink.apps.feature.smart.smartaction.c.C0358c.light_tab_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.google.android.material.tabs.TabLayout r18 = (com.google.android.material.tabs.TabLayout) r18
            if (r18 == 0) goto L_0x00ab
            p9.u r1 = new p9.u
            r4 = r0
            androidx.core.widget.NestedScrollView r4 = (androidx.core.widget.NestedScrollView) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r1
        L_0x00ab:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p9.u.a(android.view.View):p9.u");
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_action_light_detail_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f51532a;
    }
}
