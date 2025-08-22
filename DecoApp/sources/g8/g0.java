package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47280a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f47281b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47282c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final w0 f47283d;

    private g0(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull w0 w0Var) {
        this.f47280a = linearLayout;
        this.f47281b = tPConstraintCardView;
        this.f47282c = tPSingleLineItemView;
        this.f47283d = w0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.layout_count_down;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.g0 a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.family_time_cv
            android.view.View r1 = t1.d.a(r4, r0)
            com.tplink.design.card.TPConstraintCardView r1 = (com.tplink.design.card.TPConstraintCardView) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.family_time_lv
            android.view.View r2 = t1.d.a(r4, r0)
            com.tplink.design.list.TPSingleLineItemView r2 = (com.tplink.design.list.TPSingleLineItemView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.layout_count_down
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            g8.w0 r0 = g8.w0.a(r3)
            g8.g0 r3 = new g8.g0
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
        throw new UnsupportedOperationException("Method not decompiled: g8.g0.a(android.view.View):g8.g0");
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_family_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47280a;
    }
}
