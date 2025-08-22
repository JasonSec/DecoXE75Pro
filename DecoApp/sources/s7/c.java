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

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f34815a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f34816b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f34817c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f34818d;

    private c(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f34815a = linearLayout;
        this.f34816b = tPConstraintCardView;
        this.f34817c = recyclerView;
        this.f34818d = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.ip.c.b.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static s7.c a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.ip.c.b.dhcp_mode_cv
            android.view.View r1 = t1.d.a(r4, r0)
            com.tplink.design.card.TPConstraintCardView r1 = (com.tplink.design.card.TPConstraintCardView) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.ip.c.b.mode_rv
            android.view.View r2 = t1.d.a(r4, r0)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.ip.c.b.toolbar
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            a7.g r0 = a7.g.a(r3)
            s7.c r3 = new s7.c
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3.<init>(r4, r1, r2, r0)
            return r3
        L_0x0028:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s7.c.a(android.view.View):s7.c");
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_dhcp_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f34815a;
    }
}
