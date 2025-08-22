package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class g1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47284a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f47285b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f47286c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f47287d;

    private g1(@NonNull LinearLayout linearLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f47284a = linearLayout;
        this.f47285b = tPBlankView;
        this.f47286c = recyclerView;
        this.f47287d = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.g1 a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.history_blank_view
            android.view.View r1 = t1.d.a(r4, r0)
            com.tplink.design.blank.TPBlankView r1 = (com.tplink.design.blank.TPBlankView) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.history_rv
            android.view.View r2 = t1.d.a(r4, r0)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            a7.g r0 = a7.g.a(r3)
            g8.g1 r3 = new g8.g1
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
        throw new UnsupportedOperationException("Method not decompiled: g8.g1.a(android.view.View):g8.g1");
    }

    @NonNull
    public static g1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_hs_activity_parent_control_insights_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47284a;
    }
}
