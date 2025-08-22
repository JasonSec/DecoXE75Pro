package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class f0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52858a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52859b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f52860c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f52861d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f52862e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52863f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f52864g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f52865h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f52866i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52867j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f52868k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageButton f52869l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f52870m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final g f52871n;

    private f0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull RecyclerView recyclerView2, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageButton imageButton, @NonNull TextView textView3, @NonNull g gVar) {
        this.f52858a = constraintLayout;
        this.f52859b = textView;
        this.f52860c = tPConstraintCardView;
        this.f52861d = tPTextField;
        this.f52862e = tPUnderlineButton;
        this.f52863f = tPConstraintCardView2;
        this.f52864g = recyclerView;
        this.f52865h = tPConstraintCardView3;
        this.f52866i = recyclerView2;
        this.f52867j = textView2;
        this.f52868k = button;
        this.f52869l = imageButton;
        this.f52870m = textView3;
        this.f52871n = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0087, code lost:
        r1 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.f0 a(@androidx.annotation.NonNull android.view.View r18) {
        /*
            r0 = r18
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.device_name_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.device_name_tf
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.text.TPTextField r7 = (com.tplink.design.text.TPTextField) r7
            if (r7 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.link_text_button
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.button.TPUnderlineButton r8 = (com.tplink.design.button.TPUnderlineButton) r8
            if (r8 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.location_custom_list_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            com.tplink.design.card.TPConstraintCardView r9 = (com.tplink.design.card.TPConstraintCardView) r9
            if (r9 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.location_custom_list_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.recyclerview.widget.RecyclerView r10 = (androidx.recyclerview.widget.RecyclerView) r10
            if (r10 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.location_list_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.card.TPConstraintCardView r11 = (com.tplink.design.card.TPConstraintCardView) r11
            if (r11 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.location_list_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            androidx.recyclerview.widget.RecyclerView r12 = (androidx.recyclerview.widget.RecyclerView) r12
            if (r12 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.location_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.next_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.Button r14 = (android.widget.Button) r14
            if (r14 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.primary_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.ImageButton r15 = (android.widget.ImageButton) r15
            if (r15 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x009d
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x009d
            a7.g r17 = a7.g.a(r2)
            y8.f0 r1 = new y8.f0
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r1
        L_0x009d:
            android.content.res.Resources r0 = r18.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.f0.a(android.view.View):y8.f0");
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_tss_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52858a;
    }
}
