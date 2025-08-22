package s7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34908a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f34909b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final NestedScrollView f34910c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f34911d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewStub f34912e;

    private j(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull NestedScrollView nestedScrollView, @NonNull g gVar, @NonNull ViewStub viewStub) {
        this.f34908a = constraintLayout;
        this.f34909b = tPTwoLineItemView;
        this.f34910c = nestedScrollView;
        this.f34911d = gVar;
        this.f34912e = viewStub;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0016, code lost:
        r0 = com.tplink.apps.feature.ip.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static s7.j a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = com.tplink.apps.feature.ip.c.b.item_connection_type
            android.view.View r1 = t1.d.a(r8, r0)
            r4 = r1
            com.tplink.design.list.TPTwoLineItemView r4 = (com.tplink.design.list.TPTwoLineItemView) r4
            if (r4 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.ip.c.b.sv_main
            android.view.View r1 = t1.d.a(r8, r0)
            r5 = r1
            androidx.core.widget.NestedScrollView r5 = (androidx.core.widget.NestedScrollView) r5
            if (r5 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.ip.c.b.toolbar
            android.view.View r1 = t1.d.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            a7.g r6 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.ip.c.b.viewstub_staticip
            android.view.View r1 = t1.d.a(r8, r0)
            r7 = r1
            android.view.ViewStub r7 = (android.view.ViewStub) r7
            if (r7 == 0) goto L_0x0037
            s7.j r0 = new s7.j
            r3 = r8
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        L_0x0037:
            android.content.res.Resources r8 = r8.getResources()
            java.lang.String r8 = r8.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r8 = r1.concat(r8)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.j.a(android.view.View):s7.j");
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_lan_setting_ap_mode_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34908a;
    }
}
