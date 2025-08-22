package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47507a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f47508b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47509c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f47510d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f47511e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f47512f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialCardView f47513g;

    private q(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar, @NonNull MaterialCardView materialCardView2) {
        this.f47507a = linearLayout;
        this.f47508b = materialCardView;
        this.f47509c = textView;
        this.f47510d = recyclerView;
        this.f47511e = tPSingleLineItemView;
        this.f47512f = gVar;
        this.f47513g = materialCardView2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.q a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.filter_cv
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            com.google.android.material.card.MaterialCardView r4 = (com.google.android.material.card.MaterialCardView) r4
            if (r4 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.filter_description_tv
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.filter_rv
            android.view.View r1 = t1.d.a(r10, r0)
            r6 = r1
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            if (r6 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.item_allow_list
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            com.tplink.design.list.TPSingleLineItemView r7 = (com.tplink.design.list.TPSingleLineItemView) r7
            if (r7 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x004d
            a7.g r8 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.white_list_cv
            android.view.View r1 = t1.d.a(r10, r0)
            r9 = r1
            com.google.android.material.card.MaterialCardView r9 = (com.google.android.material.card.MaterialCardView) r9
            if (r9 == 0) goto L_0x004d
            g8.q r0 = new g8.q
            r3 = r10
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        L_0x004d:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.q.a(android.view.View):g8.q");
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_filter_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47507a;
    }
}
