package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class d1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66361a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f66362b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f66363c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f66364d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f66365e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final View f66366f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f66367g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f66368h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66369i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f66370j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f66371k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f66372l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f66373m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66374n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66375o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f66376p;

    private d1(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull View view4, @NonNull View view5, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f66361a = constraintLayout;
        this.f66362b = view;
        this.f66363c = view2;
        this.f66364d = view3;
        this.f66365e = view4;
        this.f66366f = view5;
        this.f66367g = constraintLayout2;
        this.f66368h = textView;
        this.f66369i = textView2;
        this.f66370j = textView3;
        this.f66371k = tPTextView;
        this.f66372l = textView4;
        this.f66373m = textView5;
        this.f66374n = textView6;
        this.f66375o = textView7;
        this.f66376p = textView8;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.line;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0012, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.line_bottom;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001a, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.line_same;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.line_top;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.d1 a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.lib.networktoolsbox.c.i.container
            android.view.View r4 = t1.d.a(r0, r1)
            if (r4 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.line
            android.view.View r5 = t1.d.a(r0, r1)
            if (r5 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.line_bottom
            android.view.View r6 = t1.d.a(r0, r1)
            if (r6 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.line_same
            android.view.View r7 = t1.d.a(r0, r1)
            if (r7 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.line_top
            android.view.View r8 = t1.d.a(r0, r1)
            if (r8 == 0) goto L_0x009b
            r9 = r0
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_avg_ping
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_avg_ping_value
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_ip
            android.view.View r2 = t1.d.a(r0, r1)
            r12 = r2
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_ip_type
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            com.tplink.design.text.TPTextView r13 = (com.tplink.design.text.TPTextView) r13
            if (r13 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_month
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            android.widget.TextView r14 = (android.widget.TextView) r14
            if (r14 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_packet_lost
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            android.widget.TextView r15 = (android.widget.TextView) r15
            if (r15 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_packet_lost_value
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_time
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            android.widget.TextView r17 = (android.widget.TextView) r17
            if (r17 == 0) goto L_0x009b
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_year
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            android.widget.TextView r18 = (android.widget.TextView) r18
            if (r18 == 0) goto L_0x009b
            ic.d1 r0 = new ic.d1
            r2 = r0
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r0
        L_0x009b:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.d1.a(android.view.View):ic.d1");
    }

    @NonNull
    public static d1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_ping_test_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66361a;
    }
}
