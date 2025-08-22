package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47423a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f47424b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final FragmentContainerView f47425c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47426d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f47427e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f47428f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f47429g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f47430h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f47431i;

    private n(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull FragmentContainerView fragmentContainerView, @NonNull TextView textView, @NonNull MaterialCardView materialCardView2, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar, @NonNull TPTextView tPTextView) {
        this.f47423a = linearLayout;
        this.f47424b = materialCardView;
        this.f47425c = fragmentContainerView;
        this.f47426d = textView;
        this.f47427e = materialCardView2;
        this.f47428f = recyclerView;
        this.f47429g = tPSingleLineItemView;
        this.f47430h = gVar;
        this.f47431i = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.n a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.add_allow_cv
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            com.google.android.material.card.MaterialCardView r4 = (com.google.android.material.card.MaterialCardView) r4
            if (r4 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.advanced_ll
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            androidx.fragment.app.FragmentContainerView r5 = (androidx.fragment.app.FragmentContainerView) r5
            if (r5 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.allow_description_tv
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_cv
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            com.google.android.material.card.MaterialCardView r7 = (com.google.android.material.card.MaterialCardView) r7
            if (r7 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.category_rv
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            if (r8 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.item_add_allow
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            com.tplink.design.list.TPSingleLineItemView r9 = (com.tplink.design.list.TPSingleLineItemView) r9
            if (r9 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r12, r0)
            if (r1 == 0) goto L_0x0063
            a7.g r10 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r1 = t1.d.a(r12, r0)
            r11 = r1
            com.tplink.design.text.TPTextView r11 = (com.tplink.design.text.TPTextView) r11
            if (r11 == 0) goto L_0x0063
            g8.n r0 = new g8.n
            r3 = r12
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L_0x0063:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.n.a(android.view.View):g8.n");
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_dpi_always_allowed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47423a;
    }
}
