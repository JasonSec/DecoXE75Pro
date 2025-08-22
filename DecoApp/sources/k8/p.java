package k8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPListSectionView;
import t1.c;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48579a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f48580b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f48581c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f48582d;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull g gVar) {
        this.f48579a = constraintLayout;
        this.f48580b = recyclerView;
        this.f48581c = tPListSectionView;
        this.f48582d = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k8.p a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.scene_rv
            android.view.View r1 = t1.d.a(r4, r0)
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.scene_subtitle
            android.view.View r2 = t1.d.a(r4, r0)
            com.tplink.design.list.TPListSectionView r2 = (com.tplink.design.list.TPListSectionView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            a7.g r0 = a7.g.a(r3)
            k8.p r3 = new k8.p
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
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
        throw new UnsupportedOperationException("Method not decompiled: k8.p.a(android.view.View):k8.p");
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_scene_acceleration, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48579a;
    }
}
