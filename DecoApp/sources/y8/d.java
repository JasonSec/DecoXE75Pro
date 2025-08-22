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
import com.tplink.design.button.TPUnderlineButton;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52779a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52780b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52781c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52782d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52783e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f52784f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPIndeterminateProgressButton f52785g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPIndeterminateProgressButton f52786h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f52787i;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2, @NonNull g gVar) {
        this.f52779a = constraintLayout;
        this.f52780b = imageView;
        this.f52781c = textView;
        this.f52782d = textView2;
        this.f52783e = imageView2;
        this.f52784f = tPUnderlineButton;
        this.f52785g = tPIndeterminateProgressButton;
        this.f52786h = tPIndeterminateProgressButton2;
        this.f52787i = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.d a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.content_iv
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            if (r4 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_found_content
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_found_title
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.hue_bridge_reset_tip_iv
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.link_text_button
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            com.tplink.design.button.TPUnderlineButton r8 = (com.tplink.design.button.TPUnderlineButton) r8
            if (r8 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.remove_btn
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r9 = (com.tplink.design.button.TPIndeterminateProgressButton) r9
            if (r9 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.retry_btn
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r10 = (com.tplink.design.button.TPIndeterminateProgressButton) r10
            if (r10 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r12, r0)
            if (r1 == 0) goto L_0x0063
            a7.g r11 = a7.g.a(r1)
            y8.d r0 = new y8.d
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
        throw new UnsupportedOperationException("Method not decompiled: y8.d.a(android.view.View):y8.d");
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_iot_hue_bridge_offline, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52779a;
    }
}
