package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class h1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66438a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f66439b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f66440c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f66441d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f66442e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f66443f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f66444g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final View f66445h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f66446i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f66447j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f66448k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f66449l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f66450m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66451n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66452o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f66453p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f66454q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final View f66455r;

    private h1(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull MaterialDivider materialDivider, @NonNull View view, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ConstraintLayout constraintLayout2, @NonNull View view2, @NonNull Group group, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull View view3) {
        this.f66438a = constraintLayout;
        this.f66439b = tPConstraintCardView;
        this.f66440c = materialDivider;
        this.f66441d = view;
        this.f66442e = imageView;
        this.f66443f = imageView2;
        this.f66444g = constraintLayout2;
        this.f66445h = view2;
        this.f66446i = group;
        this.f66447j = textView;
        this.f66448k = textView2;
        this.f66449l = textView3;
        this.f66450m = textView4;
        this.f66451n = textView5;
        this.f66452o = textView6;
        this.f66453p = textView7;
        this.f66454q = textView8;
        this.f66455r = view3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a9, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.upload_speed_bar;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.download_speed_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.h1 a(@androidx.annotation.NonNull android.view.View r22) {
        /*
            r0 = r22
            int r1 = com.tplink.lib.networktoolsbox.c.i.card_view
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            com.tplink.design.card.TPConstraintCardView r5 = (com.tplink.design.card.TPConstraintCardView) r5
            if (r5 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.divider
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.divider.MaterialDivider r6 = (com.tplink.design.divider.MaterialDivider) r6
            if (r6 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.download_speed_bar
            android.view.View r7 = t1.d.a(r0, r1)
            if (r7 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.iv_delete
            android.view.View r2 = t1.d.a(r0, r1)
            r8 = r2
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            if (r8 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.iv_triangle
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x00b9
            r10 = r0
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            int r1 = com.tplink.lib.networktoolsbox.c.i.section_divider
            android.view.View r11 = t1.d.a(r0, r1)
            if (r11 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.ssid_group
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            androidx.constraintlayout.widget.Group r12 = (androidx.constraintlayout.widget.Group) r12
            if (r12 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_download
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            android.widget.TextView r13 = (android.widget.TextView) r13
            if (r13 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_download_detail
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_ping
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_ping_detail
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_ssid
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_time
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_upload
            android.view.View r2 = t1.d.a(r0, r1)
            r19 = r2
            android.widget.TextView r19 = (android.widget.TextView) r19
            if (r19 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_upload_detail
            android.view.View r2 = t1.d.a(r0, r1)
            r20 = r2
            android.widget.TextView r20 = (android.widget.TextView) r20
            if (r20 == 0) goto L_0x00b9
            int r1 = com.tplink.lib.networktoolsbox.c.i.upload_speed_bar
            android.view.View r21 = t1.d.a(r0, r1)
            if (r21 == 0) goto L_0x00b9
            ic.h1 r0 = new ic.h1
            r3 = r0
            r4 = r10
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
        L_0x00b9:
            android.content.res.Resources r0 = r22.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.h1.a(android.view.View):ic.h1");
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_speed_test_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66438a;
    }
}
