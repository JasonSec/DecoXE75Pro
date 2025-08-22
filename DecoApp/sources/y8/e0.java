package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;

public final class e0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52834a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f52835b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52836c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f52837d;

    private e0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull g gVar) {
        this.f52834a = constraintLayout;
        this.f52835b = button;
        this.f52836c = textView;
        this.f52837d = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.e0 a(@androidx.annotation.NonNull android.view.View r4) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.guide_btn
            android.view.View r1 = t1.d.a(r4, r0)
            android.widget.Button r1 = (android.widget.Button) r1
            if (r1 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.title_tv
            android.view.View r2 = t1.d.a(r4, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L_0x0028
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r3 = t1.d.a(r4, r0)
            if (r3 == 0) goto L_0x0028
            a7.g r0 = a7.g.a(r3)
            y8.e0 r3 = new y8.e0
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
        throw new UnsupportedOperationException("Method not decompiled: y8.e0.a(android.view.View):y8.e0");
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_tss_app_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52834a;
    }
}
