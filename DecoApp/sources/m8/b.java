package m8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.report.c;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48685a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f48686b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f48687c;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull g gVar) {
        this.f48685a = constraintLayout;
        this.f48686b = tPSingleLineItemView;
        this.f48687c = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = com.tplink.apps.feature.report.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static m8.b a(@androidx.annotation.NonNull android.view.View r3) {
        /*
            int r0 = com.tplink.apps.feature.report.c.e.report_switch
            android.view.View r1 = t1.d.a(r3, r0)
            com.tplink.design.list.TPSingleLineItemView r1 = (com.tplink.design.list.TPSingleLineItemView) r1
            if (r1 == 0) goto L_0x001e
            int r0 = com.tplink.apps.feature.report.c.e.toolbar
            android.view.View r2 = t1.d.a(r3, r0)
            if (r2 == 0) goto L_0x001e
            a7.g r0 = a7.g.a(r2)
            m8.b r2 = new m8.b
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
        throw new UnsupportedOperationException("Method not decompiled: m8.b.a(android.view.View):m8.b");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.activity_homecare_avira_report_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48685a;
    }
}
