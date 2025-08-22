package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53073a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f53074b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53075c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f53076d;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull RelativeLayout relativeLayout, @NonNull TextView textView, @NonNull g gVar) {
        this.f53073a = constraintLayout;
        this.f53074b = relativeLayout;
        this.f53075c = textView;
        this.f53076d = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.n a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.add_pag_view
            android.view.View r1 = t1.d.a(r4, r0)
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.bottom_tip
            android.view.View r2 = t1.d.a(r4, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            a7.g r0 = a7.g.a(r3)
            y8.n r3 = new y8.n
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
        throw new UnsupportedOperationException("Method not decompiled: y8.n.a(android.view.View):y8.n");
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53073a;
    }
}
