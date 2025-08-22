package g8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import t1.c;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47681a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f47682b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47683c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f47684d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47685e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47686f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f47687g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f47688h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f47689i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f47690j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f47691k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextView f47692l;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Group group2, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull g gVar, @NonNull TPTextView tPTextView) {
        this.f47681a = constraintLayout;
        this.f47682b = barrier;
        this.f47683c = tPSingleLineItemView;
        this.f47684d = group;
        this.f47685e = textView;
        this.f47686f = textView2;
        this.f47687g = group2;
        this.f47688h = textView3;
        this.f47689i = tPConstraintCardView;
        this.f47690j = imageView;
        this.f47691k = gVar;
        this.f47692l = tPTextView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0063, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.w a(@androidx.annotation.NonNull android.view.View r15) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.barrier
            android.view.View r1 = t1.d.a(r15, r0)
            r4 = r1
            androidx.constraintlayout.widget.Barrier r4 = (androidx.constraintlayout.widget.Barrier) r4
            if (r4 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.enable_sw
            android.view.View r1 = t1.d.a(r15, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.free_group
            android.view.View r1 = t1.d.a(r15, r0)
            r6 = r1
            androidx.constraintlayout.widget.Group r6 = (androidx.constraintlayout.widget.Group) r6
            if (r6 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.free_hint_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.note_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.pro_group
            android.view.View r1 = t1.d.a(r15, r0)
            r9 = r1
            androidx.constraintlayout.widget.Group r9 = (androidx.constraintlayout.widget.Group) r9
            if (r9 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.pro_hint_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.safe_search_card
            android.view.View r1 = t1.d.a(r15, r0)
            r11 = r1
            com.tplink.design.card.TPConstraintCardView r11 = (com.tplink.design.card.TPConstraintCardView) r11
            if (r11 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.safe_search_iv
            android.view.View r1 = t1.d.a(r15, r0)
            r12 = r1
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            if (r12 == 0) goto L_0x0084
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r15, r0)
            if (r1 == 0) goto L_0x0084
            a7.g r13 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r1 = t1.d.a(r15, r0)
            r14 = r1
            com.tplink.design.text.TPTextView r14 = (com.tplink.design.text.TPTextView) r14
            if (r14 == 0) goto L_0x0084
            g8.w r0 = new g8.w
            r3 = r15
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L_0x0084:
            android.content.res.Resources r15 = r15.getResources()
            java.lang.String r15 = r15.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.w.a(android.view.View):g8.w");
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_safe_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47681a;
    }
}
