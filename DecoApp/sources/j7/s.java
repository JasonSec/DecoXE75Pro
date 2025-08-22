package j7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33515a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f33516b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33517c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33518d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33519e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f33520f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f33521g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f33522h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f33523i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f33524j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33525k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f33526l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f33527m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPSingleLineItemView f33528n;

    private s(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull Button button2, @NonNull Button button3, @NonNull g gVar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3) {
        this.f33515a = constraintLayout;
        this.f33516b = button;
        this.f33517c = tPConstraintCardView;
        this.f33518d = tPConstraintCardView2;
        this.f33519e = tPConstraintCardView3;
        this.f33520f = button2;
        this.f33521g = button3;
        this.f33522h = gVar;
        this.f33523i = textView;
        this.f33524j = textView2;
        this.f33525k = textView3;
        this.f33526l = tPSingleLineItemView;
        this.f33527m = tPSingleLineItemView2;
        this.f33528n = tPSingleLineItemView3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static j7.s a(@androidx.annotation.NonNull android.view.View r18) {
        /*
            r0 = r18
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.custom_adv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.cv_custom
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.cv_smart
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.card.TPConstraintCardView r7 = (com.tplink.design.card.TPConstraintCardView) r7
            if (r7 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.cv_standby
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.card.TPConstraintCardView r8 = (com.tplink.design.card.TPConstraintCardView) r8
            if (r8 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.smart_adv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.Button r9 = (android.widget.Button) r9
            if (r9 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.standby_adv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.Button r10 = (android.widget.Button) r10
            if (r10 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x009e
            a7.g r11 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.tv_custom
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.tv_smart
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.tv_standby
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.tw_custom
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.list.TPSingleLineItemView r15 = (com.tplink.design.list.TPSingleLineItemView) r15
            if (r15 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.tw_smart
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.list.TPSingleLineItemView r16 = (com.tplink.design.list.TPSingleLineItemView) r16
            if (r16 == 0) goto L_0x009e
            int r1 = com.tplink.apps.feature.advanced.ecomode.c.e.tw_standby
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.list.TPSingleLineItemView r17 = (com.tplink.design.list.TPSingleLineItemView) r17
            if (r17 == 0) goto L_0x009e
            j7.s r1 = new j7.s
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r1
        L_0x009e:
            android.content.res.Resources r0 = r18.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.s.a(android.view.View):j7.s");
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_mode_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33515a;
    }
}
