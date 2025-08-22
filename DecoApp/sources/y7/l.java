package y7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35414a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f35415b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f35416c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f35417d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f35418e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f35419f;

    private l(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPBlankView tPBlankView, @NonNull g gVar) {
        this.f35414a = constraintLayout;
        this.f35415b = recyclerView;
        this.f35416c = tPSingleLineItemView;
        this.f35417d = textView;
        this.f35418e = tPBlankView;
        this.f35419f = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.nat.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y7.l a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.nat.c.b.ip_mac_binding_list_rv
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.ip_mac_binding_sw
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.ip_mac_binding_tip_tv
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.loading_bv
            android.view.View r1 = t1.d.a(r9, r0)
            r7 = r1
            com.tplink.design.blank.TPBlankView r7 = (com.tplink.design.blank.TPBlankView) r7
            if (r7 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.nat.c.b.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r8 = a7.g.a(r1)
            y7.l r0 = new y7.l
            r3 = r9
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r0
        L_0x0042:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.l.a(android.view.View):y7.l");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_fragment_ip_mac_binding, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35414a;
    }
}
