package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;

public final class d0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52788a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f52789b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52790c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f52791d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f52792e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f52793f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f52794g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52795h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f52796i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f52797j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextViewDrawable f52798k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f52799l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f52800m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextViewDrawable f52801n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f52802o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final g f52803p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Button f52804q;

    private d0(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull MaterialCardView materialCardView2, @NonNull RecyclerView recyclerView2, @NonNull Group group, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull Button button, @NonNull Group group2, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TextView textView2, @NonNull g gVar, @NonNull Button button2) {
        this.f52788a = constraintLayout;
        this.f52789b = materialCardView;
        this.f52790c = recyclerView;
        this.f52791d = materialCardView2;
        this.f52792e = recyclerView2;
        this.f52793f = group;
        this.f52794g = tPUnderlineButton;
        this.f52795h = textView;
        this.f52796i = tPTextViewDrawable;
        this.f52797j = tPTextViewDrawable2;
        this.f52798k = tPTextViewDrawable3;
        this.f52799l = button;
        this.f52800m = group2;
        this.f52801n = tPTextViewDrawable4;
        this.f52802o = textView2;
        this.f52803p = gVar;
        this.f52804q = button2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009f, code lost:
        r1 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.d0 a(@androidx.annotation.NonNull android.view.View r21) {
        /*
            r0 = r21
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.add_fail_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.google.android.material.card.MaterialCardView r5 = (com.google.android.material.card.MaterialCardView) r5
            if (r5 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.add_fail_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.add_success_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.google.android.material.card.MaterialCardView r7 = (com.google.android.material.card.MaterialCardView) r7
            if (r7 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.add_success_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.all_failed_group
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            androidx.constraintlayout.widget.Group r9 = (androidx.constraintlayout.widget.Group) r9
            if (r9 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.contact_us_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.button.TPUnderlineButton r10 = (com.tplink.design.button.TPUnderlineButton) r10
            if (r10 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.content_text_view
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.first_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            com.tplink.design.text.TPTextViewDrawable r12 = (com.tplink.design.text.TPTextViewDrawable) r12
            if (r12 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.fourth_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.text.TPTextViewDrawable r13 = (com.tplink.design.text.TPTextViewDrawable) r13
            if (r13 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.second_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.text.TPTextViewDrawable r14 = (com.tplink.design.text.TPTextViewDrawable) r14
            if (r14 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.skip_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.Button r15 = (android.widget.Button) r15
            if (r15 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.some_failed_group
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            androidx.constraintlayout.widget.Group r16 = (androidx.constraintlayout.widget.Group) r16
            if (r16 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.third_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.text.TPTextViewDrawable r17 = (com.tplink.design.text.TPTextViewDrawable) r17
            if (r17 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.title_text_view
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00c1
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00c1
            a7.g r19 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.try_again_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            android.widget.Button r20 = (android.widget.Button) r20
            if (r20 == 0) goto L_0x00c1
            y8.d0 r1 = new y8.d0
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r1
        L_0x00c1:
            android.content.res.Resources r0 = r21.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.d0.a(android.view.View):y8.d0");
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_tss_add_failed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52788a;
    }
}
