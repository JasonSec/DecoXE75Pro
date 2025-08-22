package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53153a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f53154b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53155c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f53156d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f53157e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f53158f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53159g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f53160h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f53161i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LinearLayout f53162j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f53163k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPUnderlineButton f53164l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f53165m;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar) {
        this.f53153a = constraintLayout;
        this.f53154b = button;
        this.f53155c = textView;
        this.f53156d = imageView;
        this.f53157e = tPConstraintCardView;
        this.f53158f = recyclerView;
        this.f53159g = textView2;
        this.f53160h = textView3;
        this.f53161i = textView4;
        this.f53162j = linearLayout;
        this.f53163k = constraintLayout2;
        this.f53164l = tPUnderlineButton;
        this.f53165m = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007b, code lost:
        r1 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.q a(@androidx.annotation.NonNull android.view.View r17) {
        /*
            r0 = r17
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.add_button
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_found_title
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_iv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_list_card
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.card.TPConstraintCardView r8 = (com.tplink.design.card.TPConstraintCardView) r8
            if (r8 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_list_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_mac_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_name_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_test_button
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_test_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.LinearLayout r13 = (android.widget.LinearLayout) r13
            if (r13 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.iot_single_device_cl
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            androidx.constraintlayout.widget.ConstraintLayout r14 = (androidx.constraintlayout.widget.ConstraintLayout) r14
            if (r14 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.link_text_button
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.button.TPUnderlineButton r15 = (com.tplink.design.button.TPUnderlineButton) r15
            if (r15 == 0) goto L_0x0091
            int r1 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x0091
            a7.g r16 = a7.g.a(r2)
            y8.q r1 = new y8.q
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r1
        L_0x0091:
            android.content.res.Resources r0 = r17.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.q.a(android.view.View):y8.q");
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_found_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53153a;
    }
}
