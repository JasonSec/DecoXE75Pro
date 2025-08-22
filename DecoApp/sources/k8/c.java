package k8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48399a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48400b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f48401c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f48402d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f48403e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48404f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f48405g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48406h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48407i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f48408j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48409k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextView f48410l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f48411m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f48412n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextViewDrawable f48413o;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull g gVar, @NonNull TextView textView4, @NonNull TPTextView tPTextView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextViewDrawable tPTextViewDrawable2) {
        this.f48399a = constraintLayout;
        this.f48400b = button;
        this.f48401c = tPTextField;
        this.f48402d = tPConstraintCardView;
        this.f48403e = tPTextViewDrawable;
        this.f48404f = textView;
        this.f48405g = tPConstraintCardView2;
        this.f48406h = textView2;
        this.f48407i = textView3;
        this.f48408j = gVar;
        this.f48409k = textView4;
        this.f48410l = tPTextView;
        this.f48411m = tPTextField2;
        this.f48412n = tPConstraintCardView3;
        this.f48413o = tPTextViewDrawable2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005a, code lost:
        r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k8.c a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.btn_next
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.download_input
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.text.TPTextField r6 = (com.tplink.design.text.TPTextField) r6
            if (r6 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.download_input_card
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.tplink.design.card.TPConstraintCardView r7 = (com.tplink.design.card.TPConstraintCardView) r7
            if (r7 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.download_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.text.TPTextViewDrawable r8 = (com.tplink.design.text.TPTextViewDrawable) r8
            if (r8 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.notice_isp
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.speed_test_ccv
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.card.TPConstraintCardView r10 = (com.tplink.design.card.TPConstraintCardView) r10
            if (r10 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.speed_test_tips_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.speed_test_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00aa
            a7.g r13 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.total_bandwidth_content
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.total_bandwidth_title
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.text.TPTextView r15 = (com.tplink.design.text.TPTextView) r15
            if (r15 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.upload_input
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            com.tplink.design.text.TPTextField r16 = (com.tplink.design.text.TPTextField) r16
            if (r16 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.upload_input_card
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.card.TPConstraintCardView r17 = (com.tplink.design.card.TPConstraintCardView) r17
            if (r17 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.qos.dpi.c.C0337c.upload_tip
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.text.TPTextViewDrawable r18 = (com.tplink.design.text.TPTextViewDrawable) r18
            if (r18 == 0) goto L_0x00aa
            k8.c r1 = new k8.c
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r1
        L_0x00aa:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.c.a(android.view.View):k8.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_bandwidth_set, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48399a;
    }
}
