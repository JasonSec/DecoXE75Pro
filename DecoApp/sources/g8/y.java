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

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47726a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f47727b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47728c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f47729d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47730e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f47731f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f47732g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f47733h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f47734i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f47735j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f47736k;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group, @NonNull TextView textView, @NonNull Group group2, @NonNull TextView textView2, @NonNull g gVar, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView) {
        this.f47726a = constraintLayout;
        this.f47727b = barrier;
        this.f47728c = tPSingleLineItemView;
        this.f47729d = group;
        this.f47730e = textView;
        this.f47731f = group2;
        this.f47732g = textView2;
        this.f47733h = gVar;
        this.f47734i = tPTextView;
        this.f47735j = tPConstraintCardView;
        this.f47736k = imageView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static g8.y a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.barrier
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            androidx.constraintlayout.widget.Barrier r4 = (androidx.constraintlayout.widget.Barrier) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.enable_sw
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.tplink.design.list.TPSingleLineItemView r5 = (com.tplink.design.list.TPSingleLineItemView) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.free_group
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            androidx.constraintlayout.widget.Group r6 = (androidx.constraintlayout.widget.Group) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.free_hint_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.pro_group
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            androidx.constraintlayout.widget.Group r8 = (androidx.constraintlayout.widget.Group) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.pro_hint_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.toolbar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.g r10 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.upgrade_tv
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            com.tplink.design.text.TPTextView r11 = (com.tplink.design.text.TPTextView) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.youtube_restricted_card
            android.view.View r1 = t1.d.a(r14, r0)
            r12 = r1
            com.tplink.design.card.TPConstraintCardView r12 = (com.tplink.design.card.TPConstraintCardView) r12
            if (r12 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.athome.c.d.youtube_restricted_iv
            android.view.View r1 = t1.d.a(r14, r0)
            r13 = r1
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            if (r13 == 0) goto L_0x0079
            g8.y r0 = new g8.y
            r3 = r14
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L_0x0079:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g8.y.a(android.view.View):g8.y");
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_youtube_restricted, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47726a;
    }
}
