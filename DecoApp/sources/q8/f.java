package q8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.indicator.TPLoadingIndicator;
import t1.c;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51662a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPLoadingIndicator f51663b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f51664c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f51665d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f51666e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f51667f;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPBlankView tPBlankView, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f51662a = constraintLayout;
        this.f51663b = tPLoadingIndicator;
        this.f51664c = tPBlankView;
        this.f51665d = constraintLayout2;
        this.f51666e = recyclerView;
        this.f51667f = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        r0 = com.tplink.apps.feature.security.norton.c.C0342c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static q8.f a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.security.norton.c.C0342c.loading_info_indicator
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            com.tplink.design.indicator.TPLoadingIndicator r4 = (com.tplink.design.indicator.TPLoadingIndicator) r4
            if (r4 == 0) goto L_0x0038
            int r0 = com.tplink.apps.feature.security.norton.c.C0342c.no_history_blank_view
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            com.tplink.design.blank.TPBlankView r5 = (com.tplink.design.blank.TPBlankView) r5
            if (r5 == 0) goto L_0x0038
            r6 = r9
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            int r0 = com.tplink.apps.feature.security.norton.c.C0342c.rv_history_list
            android.view.View r1 = t1.d.a(r9, r0)
            r7 = r1
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            if (r7 == 0) goto L_0x0038
            int r0 = com.tplink.apps.feature.security.norton.c.C0342c.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0038
            a7.g r8 = a7.g.a(r1)
            q8.f r9 = new q8.f
            r2 = r9
            r3 = r6
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r9
        L_0x0038:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.f.a(android.view.View):q8.f");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_fragment_norton_history_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51662a;
    }
}
