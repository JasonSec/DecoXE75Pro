package v8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52115a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52116b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f52117c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52118d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f52119e;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull g gVar) {
        this.f52115a = constraintLayout;
        this.f52116b = tPConstraintCardView;
        this.f52117c = tPSingleLineItemView;
        this.f52118d = textView;
        this.f52119e = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.b a(@androidx.annotation.NonNull android.view.View r8) {
        /*
            int r0 = com.tplink.apps.feature.smart.management.c.e.mesh_ccv
            android.view.View r1 = t1.d.a(r8, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.smart.management.c.e.mesh_lv
            android.view.View r1 = t1.d.a(r8, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.smart.management.c.e.mesh_tips_tv
            android.view.View r1 = t1.d.a(r8, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0037
            int r0 = com.tplink.apps.feature.smart.management.c.e.toolbar
            android.view.View r1 = t1.d.a(r8, r0)
            if (r1 == 0) goto L_0x0037
            a7.g r7 = a7.g.a(r1)
            v8.b r0 = new v8.b
            r3 = r8
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: v8.b.a(android.view.View):v8.b");
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_client_mesh_technology, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52115a;
    }
}
