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
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import t1.c;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53249a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f53250b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f53251c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53252d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f53253e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f53254f;

    private u(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull Button button, @NonNull g gVar) {
        this.f53249a = constraintLayout;
        this.f53250b = tPConstraintCardView;
        this.f53251c = tPTextField;
        this.f53252d = textView;
        this.f53253e = button;
        this.f53254f = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.u a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.client_type_ccv
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            com.tplink.design.card.TPConstraintCardView r4 = (com.tplink.design.card.TPConstraintCardView) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.edit_device_name
            android.view.View r1 = t1.d.a(r9, r0)
            r5 = r1
            com.tplink.design.text.TPTextField r5 = (com.tplink.design.text.TPTextField) r5
            if (r5 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.edit_device_name_title
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.save_button
            android.view.View r1 = t1.d.a(r9, r0)
            r7 = r1
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x0042
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r8 = a7.g.a(r1)
            y8.u r0 = new y8.u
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
        throw new UnsupportedOperationException("Method not decompiled: y8.u.a(android.view.View):y8.u");
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_name_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53249a;
    }
}
