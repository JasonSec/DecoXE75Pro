package k8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48434a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f48435b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f48436c;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull g gVar) {
        this.f48434a = constraintLayout;
        this.f48435b = tPBlankView;
        this.f48436c = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k8.f a(@androidx.annotation.NonNull android.view.View r3) {
        /*
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.loading_blank
            android.view.View r1 = t1.d.a(r3, r0)
            com.tplink.design.blank.TPBlankView r1 = (com.tplink.design.blank.TPBlankView) r1
            if (r1 == 0) goto L_0x001e
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar
            android.view.View r2 = t1.d.a(r3, r0)
            if (r2 == 0) goto L_0x001e
            a7.g r0 = a7.g.a(r2)
            k8.f r2 = new k8.f
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2.<init>(r3, r1, r0)
            return r2
        L_0x001e:
            android.content.res.Resources r3 = r3.getResources()
            java.lang.String r3 = r3.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.f.a(android.view.View):k8.f");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_blank, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48434a;
    }
}
