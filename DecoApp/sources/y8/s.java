package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import t1.c;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53200a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f53201b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f53202c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53203d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f53204e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53205f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53206g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPIndeterminateProgressButton f53207h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f53208i;

    private s(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull g gVar) {
        this.f53200a = constraintLayout;
        this.f53201b = constraintLayout2;
        this.f53202c = imageView;
        this.f53203d = textView;
        this.f53204e = textView2;
        this.f53205f = textView3;
        this.f53206g = textView4;
        this.f53207h = tPIndeterminateProgressButton;
        this.f53208i = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.s a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_ccl
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            if (r4 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_iv
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_mac_tv
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_name_tv
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_pair_content
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_pair_title
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.next_btn
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r10 = (com.tplink.design.button.TPIndeterminateProgressButton) r10
            if (r10 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r12, r0)
            if (r1 == 0) goto L_0x0063
            a7.g r11 = a7.g.a(r1)
            y8.s r0 = new y8.s
            r3 = r12
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L_0x0063:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.s.a(android.view.View):y8.s");
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_hue_bridge_pair, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53200a;
    }
}
