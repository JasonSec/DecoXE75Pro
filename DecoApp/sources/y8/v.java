package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53274a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f53275b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f53276c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53277d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f53278e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f53279f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f53280g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f53281h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f53282i;

    private v(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView3, @NonNull g gVar) {
        this.f53274a = constraintLayout;
        this.f53275b = barrier;
        this.f53276c = imageView;
        this.f53277d = textView;
        this.f53278e = textView2;
        this.f53279f = imageView2;
        this.f53280g = tPUnderlineButton;
        this.f53281h = textView3;
        this.f53282i = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.v a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.bottom_barrier
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            androidx.constraintlayout.widget.Barrier r4 = (androidx.constraintlayout.widget.Barrier) r4
            if (r4 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.device_ssid_connect_iv
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            if (r5 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.device_ssid_connect_tip
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.device_ssid_connect_tv
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.iv_device_loading
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.link_text_button
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            com.tplink.design.button.TPUnderlineButton r9 = (com.tplink.design.button.TPUnderlineButton) r9
            if (r9 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.title_text_view
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r12, r0)
            if (r1 == 0) goto L_0x0063
            a7.g r11 = a7.g.a(r1)
            y8.v r0 = new y8.v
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
        throw new UnsupportedOperationException("Method not decompiled: y8.v.a(android.view.View):y8.v");
    }

    @NonNull
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_network_connect_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53274a;
    }
}
