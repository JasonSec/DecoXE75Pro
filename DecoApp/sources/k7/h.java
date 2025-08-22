package k7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33711a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33712b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f33713c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f33714d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f33715e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f33716f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f33717g;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull g gVar) {
        this.f33711a = constraintLayout;
        this.f33712b = tPConstraintCardView;
        this.f33713c = tPConstraintCardView2;
        this.f33714d = constraintLayout2;
        this.f33715e = tPSingleLineItemView;
        this.f33716f = tPSingleLineItemView2;
        this.f33717g = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002f, code lost:
        r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k7.h a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.cv_activated
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0043
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.cv_disable_protection
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x0043
            r6 = r10
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.sl_activated
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x0043
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.sl_disable_protection
            android.view.View r1 = t1.d.a(r10, r0)
            r8 = r1
            com.tplink.design.list.TPSingleLineItemView r8 = (com.tplink.design.list.TPSingleLineItemView) r8
            if (r8 == 0) goto L_0x0043
            int r0 = com.tplink.apps.feature.advanced.more.c.C0293c.toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x0043
            a7.g r9 = a7.g.a(r1)
            k7.h r10 = new k7.h
            r2 = r10
            r3 = r6
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r10
        L_0x0043:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k7.h.a(android.view.View):k7.h");
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_fragment_firewall_spi_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33711a;
    }
}
