package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47706a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f47707b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47708c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f47709d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f47710e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47711f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f47712g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f47713h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f47714i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f47715j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f47716k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f47717l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f47718m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f47719n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f47720o;

    private x(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull g gVar, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f47706a = linearLayout;
        this.f47707b = fragmentContainerView;
        this.f47708c = tPSingleLineItemView;
        this.f47709d = materialCardView;
        this.f47710e = tPSingleLineItemView2;
        this.f47711f = textView;
        this.f47712g = tPSingleLineItemView3;
        this.f47713h = tPSingleLineItemView4;
        this.f47714i = recyclerView;
        this.f47715j = tPSingleLineItemView5;
        this.f47716k = tPConstraintCardView;
        this.f47717l = gVar;
        this.f47718m = textView2;
        this.f47719n = tPTextView;
        this.f47720o = tPConstraintCardView2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.x a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.advanced_ll
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            androidx.fragment.app.FragmentContainerView r5 = (androidx.fragment.app.FragmentContainerView) r5
            if (r5 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.item_weekday_set
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.list.TPSingleLineItemView r6 = (com.tplink.design.list.TPSingleLineItemView) r6
            if (r6 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.limit_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            com.google.android.material.card.MaterialCardView r7 = (com.google.android.material.card.MaterialCardView) r7
            if (r7 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_custom_item
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            com.tplink.design.list.TPSingleLineItemView r8 = (com.tplink.design.list.TPSingleLineItemView) r8
            if (r8 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_description_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_every_day_item
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            com.tplink.design.list.TPSingleLineItemView r10 = (com.tplink.design.list.TPSingleLineItemView) r10
            if (r10 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_off_item
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            com.tplink.design.list.TPSingleLineItemView r11 = (com.tplink.design.list.TPSingleLineItemView) r11
            if (r11 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_rv
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            androidx.recyclerview.widget.RecyclerView r12 = (androidx.recyclerview.widget.RecyclerView) r12
            if (r12 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_limit_weekday_item
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.list.TPSingleLineItemView r13 = (com.tplink.design.list.TPSingleLineItemView) r13
            if (r13 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.time_mode_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.card.TPConstraintCardView r14 = (com.tplink.design.card.TPConstraintCardView) r14
            if (r14 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            if (r2 == 0) goto L_0x00aa
            a7.g r15 = a7.g.a(r2)
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_content_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.text.TPTextView r17 = (com.tplink.design.text.TPTextView) r17
            if (r17 == 0) goto L_0x00aa
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.d.weekday_set_cv
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.card.TPConstraintCardView r18 = (com.tplink.design.card.TPConstraintCardView) r18
            if (r18 == 0) goto L_0x00aa
            g8.x r1 = new g8.x
            r4 = r0
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r1
        L_0x00aa:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.x.a(android.view.View):g8.x");
    }

    @NonNull
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_time_limit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47706a;
    }
}
