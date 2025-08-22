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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52761a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52762b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f52763c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f52764d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f52765e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52766f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f52767g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f52768h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f52769i;

    private c0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView2, @NonNull Button button, @NonNull g gVar) {
        this.f52761a = constraintLayout;
        this.f52762b = textView;
        this.f52763c = tPUnderlineButton;
        this.f52764d = tPConstraintCardView;
        this.f52765e = recyclerView;
        this.f52766f = tPConstraintCardView2;
        this.f52767g = recyclerView2;
        this.f52768h = button;
        this.f52769i = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004d, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.c0 a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.iot_device_placed_title
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.link_text_button
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            com.tplink.design.button.TPUnderlineButton r5 = (com.tplink.design.button.TPUnderlineButton) r5
            if (r5 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.location_custom_list_ccv
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            com.tplink.design.card.TPConstraintCardView r6 = (com.tplink.design.card.TPConstraintCardView) r6
            if (r6 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.location_custom_list_rv
            android.view.View r1 = t1.d.a(r12, r0)
            r7 = r1
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            if (r7 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.location_list_ccv
            android.view.View r1 = t1.d.a(r12, r0)
            r8 = r1
            com.tplink.design.card.TPConstraintCardView r8 = (com.tplink.design.card.TPConstraintCardView) r8
            if (r8 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.location_list_rv
            android.view.View r1 = t1.d.a(r12, r0)
            r9 = r1
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.save_button
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            android.widget.Button r10 = (android.widget.Button) r10
            if (r10 == 0) goto L_0x0063
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r12, r0)
            if (r1 == 0) goto L_0x0063
            a7.g r11 = a7.g.a(r1)
            y8.c0 r0 = new y8.c0
            r3 = r12
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L_0x0063:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.c0.a(android.view.View):y8.c0");
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_space_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52761a;
    }
}
