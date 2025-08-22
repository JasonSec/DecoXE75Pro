package s7;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f34950a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f34951b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f34952c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f34953d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f34954e;

    private r(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPTextField tPTextField, @NonNull g gVar) {
        this.f34950a = linearLayout;
        this.f34951b = tPConstraintCardView;
        this.f34952c = recyclerView;
        this.f34953d = tPTextField;
        this.f34954e = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.ip.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static s7.r a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = com.tplink.apps.feature.ip.c.b.cv_edit
            android.view.View r1 = t1.d.a(r8, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.ip.c.b.rv_subnet_mask
            android.view.View r1 = t1.d.a(r8, r0)
            r5 = r1
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.ip.c.b.tf_subnet_mask
            android.view.View r1 = t1.d.a(r8, r0)
            r6 = r1
            com.tplink.design.text.TPTextField r6 = (com.tplink.design.text.TPTextField) r6
            if (r6 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.ip.c.b.toolbar
            android.view.View r1 = t1.d.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            a7.g r7 = a7.g.a(r1)
            s7.r r0 = new s7.r
            r3 = r8
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: s7.r.a(android.view.View):s7.r");
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_sheet_lan_settings_subnet_mask, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f34950a;
    }
}
