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

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53306a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f53307b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53308c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53309d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f53310e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f53311f;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull Button button, @NonNull g gVar) {
        this.f53306a = constraintLayout;
        this.f53307b = textView;
        this.f53308c = textView2;
        this.f53309d = textView3;
        this.f53310e = button;
        this.f53311f = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.x a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.contact_us_tv
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_no_found_content
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_no_found_title
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.scan_again_button
            android.view.View r1 = t1.d.a(r9, r0)
            r7 = r1
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r8 = a7.g.a(r1)
            y8.x r0 = new y8.x
            r3 = r9
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r0
        L_0x0042:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.x.a(android.view.View):y8.x");
    }

    @NonNull
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_not_found, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53306a;
    }
}
