package o8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49231a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f49232b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f49233c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f49234d;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f49231a = constraintLayout;
        this.f49232b = tPBlankView;
        this.f49233c = recyclerView;
        this.f49234d = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o8.a a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.allow_list_bv
            android.view.View r1 = t1.d.a(r4, r0)
            com.tplink.design.blank.TPBlankView r1 = (com.tplink.design.blank.TPBlankView) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.allow_list_rv
            android.view.View r2 = t1.d.a(r4, r0)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.security.homeshield.c.C0341c.toolbar
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            a7.g r0 = a7.g.a(r3)
            o8.a r3 = new o8.a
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
        throw new UnsupportedOperationException("Method not decompiled: o8.a.a(android.view.View):o8.a");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.activity_antivirus_allow_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49231a;
    }
}
