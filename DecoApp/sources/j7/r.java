package j7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33503a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f33504b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33505c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33506d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33507e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f33508f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33509g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f33510h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f33511i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPIndeterminateProgressButton f33512j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f33513k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f33514l;

    private r(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TextView textView4, @NonNull g gVar, @NonNull Group group2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f33503a = constraintLayout;
        this.f33504b = group;
        this.f33505c = textView;
        this.f33506d = textView2;
        this.f33507e = textView3;
        this.f33508f = imageView;
        this.f33509g = textView4;
        this.f33510h = gVar;
        this.f33511i = group2;
        this.f33512j = tPIndeterminateProgressButton;
        this.f33513k = tPTextView;
        this.f33514l = button;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        r0 = com.tplink.apps.feature.advanced.ecomode.c.e.mp_toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.r a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.btn_group
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            androidx.constraintlayout.widget.Group r4 = (androidx.constraintlayout.widget.Group) r4
            if (r4 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_introduce_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_smart_introduce_tv1
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.eco_smart_introduce_tv2
            android.view.View r1 = t1.d.a(r15, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.iv_eco_mode_guide
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.manager_note_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.mp_toolbar
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0084
            a7.g r10 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.smart_tip_group
            android.view.View r1 = t1.d.a(r15, r0)
            r11 = r1
            androidx.constraintlayout.widget.Group r11 = (androidx.constraintlayout.widget.Group) r11
            if (r11 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.start_with_guidance_btn
            android.view.View r1 = t1.d.a(r15, r0)
            r12 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r12 = (com.tplink.design.button.TPIndeterminateProgressButton) r12
            if (r12 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.tv_eco_mode_title
            android.view.View r1 = t1.d.a(r15, r0)
            r13 = r1
            com.tplink.design.text.TPTextView r13 = (com.tplink.design.text.TPTextView) r13
            if (r13 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.advanced.ecomode.c.e.tv_start_now
            android.view.View r1 = t1.d.a(r15, r0)
            r14 = r1
            android.widget.Button r14 = (android.widget.Button) r14
            if (r14 == 0) goto L_0x0084
            j7.r r0 = new j7.r
            r3 = r15
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L_0x0084:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.r.a(android.view.View):j7.r");
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_mode_introduce_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33503a;
    }
}
