package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f52562a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final m0 f52563b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final o0 f52564c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final q0 f52565d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final s0 f52566e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LinearLayout f52567f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final u0 f52568g;

    private y(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull m0 m0Var, @NonNull o0 o0Var, @NonNull q0 q0Var, @NonNull s0 s0Var, @NonNull LinearLayout linearLayout, @NonNull u0 u0Var) {
        this.f52562a = tPConstraintCardView;
        this.f52563b = m0Var;
        this.f52564c = o0Var;
        this.f52565d = q0Var;
        this.f52566e = s0Var;
        this.f52567f = linearLayout;
        this.f52568g = u0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003b, code lost:
        r0 = com.tplink.apps.feature.smart.management.c.e.switch_layout;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v8.y a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.smart.management.c.e.light_layout
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x0051
            v8.m0 r4 = v8.m0.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.lock_layout
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x0051
            v8.o0 r5 = v8.o0.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.occupancy_tag_layout
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x0051
            v8.q0 r6 = v8.q0.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.sensor_layout
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x0051
            v8.s0 r7 = v8.s0.a(r1)
            int r0 = com.tplink.apps.feature.smart.management.c.e.smart_device_card_ll
            android.view.View r1 = t1.d.a(r10, r0)
            r8 = r1
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            if (r8 == 0) goto L_0x0051
            int r0 = com.tplink.apps.feature.smart.management.c.e.switch_layout
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x0051
            v8.u0 r9 = v8.u0.a(r1)
            v8.y r0 = new v8.y
            r3 = r10
            com.tplink.design.card.TPConstraintCardView r3 = (com.tplink.design.card.TPConstraintCardView) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        L_0x0051:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v8.y.a(android.view.View):v8.y");
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_smart_client_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f52562a;
    }
}
