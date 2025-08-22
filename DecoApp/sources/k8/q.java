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
import com.tplink.design.card.TPConstraintCardView;
import t1.c;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48583a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f48584b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48585c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f48586d;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f48583a = constraintLayout;
        this.f48584b = tPConstraintCardView;
        this.f48585c = recyclerView;
        this.f48586d = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k8.q a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.scene_icon_card
            android.view.View r1 = t1.d.a(r4, r0)
            com.tplink.design.card.TPConstraintCardView r1 = (com.tplink.design.card.TPConstraintCardView) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.scene_icon_rv
            android.view.View r2 = t1.d.a(r4, r0)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            a7.g r0 = a7.g.a(r3)
            k8.q r3 = new k8.q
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
        throw new UnsupportedOperationException("Method not decompiled: k8.q.a(android.view.View):k8.q");
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_scene_icon_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48583a;
    }
}
