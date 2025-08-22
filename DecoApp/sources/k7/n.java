package k7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.radio.TPRadioButton;
import t1.c;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33747a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f33748b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPWheelView f33749c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPRadioButton f33750d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPRadioButton f33751e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPRadioButton f33752f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f33753g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f33754h;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPWheelView tPWheelView, @NonNull TPRadioButton tPRadioButton, @NonNull TPRadioButton tPRadioButton2, @NonNull TPRadioButton tPRadioButton3, @NonNull g gVar, @NonNull TextView textView) {
        this.f33747a = constraintLayout;
        this.f33748b = materialCardView;
        this.f33749c = tPWheelView;
        this.f33750d = tPRadioButton;
        this.f33751e = tPRadioButton2;
        this.f33752f = tPRadioButton3;
        this.f33753g = gVar;
        this.f33754h = textView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0037, code lost:
        r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.n a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.card_repeat
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            com.google.android.material.card.MaterialCardView r4 = (com.google.android.material.card.MaterialCardView) r4
            if (r4 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.loopView
            android.view.View r1 = t1.d.a(r11, r0)
            r5 = r1
            com.tplink.design.picker.TPWheelView r5 = (com.tplink.design.picker.TPWheelView) r5
            if (r5 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.rb_day
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            com.tplink.design.radio.TPRadioButton r6 = (com.tplink.design.radio.TPRadioButton) r6
            if (r6 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.rb_mouth
            android.view.View r1 = t1.d.a(r11, r0)
            r7 = r1
            com.tplink.design.radio.TPRadioButton r7 = (com.tplink.design.radio.TPRadioButton) r7
            if (r7 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.rb_week
            android.view.View r1 = t1.d.a(r11, r0)
            r8 = r1
            com.tplink.design.radio.TPRadioButton r8 = (com.tplink.design.radio.TPRadioButton) r8
            if (r8 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0058
            a7.g r9 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.tv_repeat
            android.view.View r1 = t1.d.a(r11, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0058
            k7.n r0 = new k7.n
            r3 = r11
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L_0x0058:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k7.n.a(android.view.View):k7.n");
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_fragment_repeat, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33747a;
    }
}
