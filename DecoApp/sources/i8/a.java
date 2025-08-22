package i8;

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
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47971a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47972b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f47973c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f47974d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f47975e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f47976f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f47977g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f47978h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f47979i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f47980j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextViewDrawable f47981k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextViewDrawable f47982l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextViewDrawable f47983m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPUnderlineButton f47984n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f47985o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f47986p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f47987q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final NestedScrollView f47988r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPUnderlineButton f47989s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final g f47990t;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull TPTextView tPTextView2, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView3, @NonNull TPTextView tPTextView3, @NonNull ImageView imageView2, @NonNull NestedScrollView nestedScrollView, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull g gVar) {
        this.f47971a = constraintLayout;
        this.f47972b = textView;
        this.f47973c = tPTextView;
        this.f47974d = button;
        this.f47975e = constraintLayout2;
        this.f47976f = constraintLayout3;
        this.f47977g = constraintLayout4;
        this.f47978h = tPTextView2;
        this.f47979i = textView2;
        this.f47980j = imageView;
        this.f47981k = tPTextViewDrawable;
        this.f47982l = tPTextViewDrawable2;
        this.f47983m = tPTextViewDrawable3;
        this.f47984n = tPUnderlineButton;
        this.f47985o = textView3;
        this.f47986p = tPTextView3;
        this.f47987q = imageView2;
        this.f47988r = nestedScrollView;
        this.f47989s = tPUnderlineButton2;
        this.f47990t = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00cf, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static i8.a a(@androidx.annotation.NonNull android.view.View r24) {
        /*
            r0 = r24
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.connect_note_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.connect_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.text.TPTextView r6 = (com.tplink.design.text.TPTextView) r6
            if (r6 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.primary_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_layout_1
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_layout_2
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            if (r9 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_layout_3
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            if (r10 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_note_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.text.TPTextView r11 = (com.tplink.design.text.TPTextView) r11
            if (r11 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_note_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_note_view
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            if (r13 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_tips_1
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.text.TPTextViewDrawable r14 = (com.tplink.design.text.TPTextViewDrawable) r14
            if (r14 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_tips_2
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.text.TPTextViewDrawable r15 = (com.tplink.design.text.TPTextViewDrawable) r15
            if (r15 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_tips_3
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.text.TPTextViewDrawable r16 = (com.tplink.design.text.TPTextViewDrawable) r16
            if (r16 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_tips_install_guide
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.button.TPUnderlineButton r17 = (com.tplink.design.button.TPUnderlineButton) r17
            if (r17 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_tips_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.remove_title_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            com.tplink.design.text.TPTextView r19 = (com.tplink.design.text.TPTextView) r19
            if (r19 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.scan_view
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            android.widget.ImageView r20 = (android.widget.ImageView) r20
            if (r20 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.scroll_view
            android.view.View r2 = t1.d.a(r0, r1)
            r21 = r2
            androidx.core.widget.NestedScrollView r21 = (androidx.core.widget.NestedScrollView) r21
            if (r21 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.text_btn
            android.view.View r2 = t1.d.a(r0, r1)
            r22 = r2
            com.tplink.design.button.TPUnderlineButton r22 = (com.tplink.design.button.TPUnderlineButton) r22
            if (r22 == 0) goto L_0x00e5
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00e5
            a7.g r23 = a7.g.a(r2)
            i8.a r1 = new i8.a
            r3 = r1
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r1
        L_0x00e5:
            android.content.res.Resources r0 = r24.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.a.a(android.view.View):i8.a");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.activity_kid_shield_device_remove_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47971a;
    }
}
