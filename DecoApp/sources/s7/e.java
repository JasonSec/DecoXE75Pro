package s7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34845a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f34846b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f34847c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f34848d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f34849e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f34850f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f34851g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f34852h;

    private e(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull g gVar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f34845a = constraintLayout;
        this.f34846b = tPConstraintCardView;
        this.f34847c = tPTwoLineItemView;
        this.f34848d = tPTwoLineItemView2;
        this.f34849e = gVar;
        this.f34850f = textView;
        this.f34851g = textView2;
        this.f34852h = textView3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.ip.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static s7.e a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.ip.c.b.cv_main
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.ip.c.b.item_rx
            android.view.View r1 = t1.d.a(r11, r0)
            r5 = r1
            com.tplink.design.list.TPTwoLineItemView r5 = (com.tplink.design.list.TPTwoLineItemView) r5
            if (r5 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.ip.c.b.item_tx
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            com.tplink.design.list.TPTwoLineItemView r6 = (com.tplink.design.list.TPTwoLineItemView) r6
            if (r6 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.ip.c.b.toolbar
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0058
            a7.g r7 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.ip.c.b.tv_lan_note
            android.view.View r1 = t1.d.a(r11, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.ip.c.b.tv_note
            android.view.View r1 = t1.d.a(r11, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.ip.c.b.tv_remote_control
            android.view.View r1 = t1.d.a(r11, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0058
            s7.e r0 = new s7.e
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
        throw new UnsupportedOperationException("Method not decompiled: s7.e.a(android.view.View):s7.e");
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_lan_flow_control, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34845a;
    }
}
