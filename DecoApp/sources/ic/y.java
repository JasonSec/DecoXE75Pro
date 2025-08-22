package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66913a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66914b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66915c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66916d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f66917e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final View f66918f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final View f66919g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f66920h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66921i;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull ImageView imageView, @NonNull TextView textView4) {
        this.f66913a = constraintLayout;
        this.f66914b = textView;
        this.f66915c = textView2;
        this.f66916d = textView3;
        this.f66917e = view;
        this.f66918f = view2;
        this.f66919g = view3;
        this.f66920h = imageView;
        this.f66921i = textView4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        r0 = com.tplink.lib.networktoolsbox.c.i.divider3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        r0 = com.tplink.lib.networktoolsbox.c.i.divider1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0029, code lost:
        r0 = com.tplink.lib.networktoolsbox.c.i.divider2;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.y a(@androidx.annotation.NonNull android.view.View r12) {
        /*
            int r0 = com.tplink.lib.networktoolsbox.c.i.btn_continue
            android.view.View r1 = t1.d.a(r12, r0)
            r4 = r1
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L_0x0059
            int r0 = com.tplink.lib.networktoolsbox.c.i.btn_enable
            android.view.View r1 = t1.d.a(r12, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0059
            int r0 = com.tplink.lib.networktoolsbox.c.i.btn_never_ask
            android.view.View r1 = t1.d.a(r12, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0059
            int r0 = com.tplink.lib.networktoolsbox.c.i.divider1
            android.view.View r7 = t1.d.a(r12, r0)
            if (r7 == 0) goto L_0x0059
            int r0 = com.tplink.lib.networktoolsbox.c.i.divider2
            android.view.View r8 = t1.d.a(r12, r0)
            if (r8 == 0) goto L_0x0059
            int r0 = com.tplink.lib.networktoolsbox.c.i.divider3
            android.view.View r9 = t1.d.a(r12, r0)
            if (r9 == 0) goto L_0x0059
            int r0 = com.tplink.lib.networktoolsbox.c.i.iv_icon
            android.view.View r1 = t1.d.a(r12, r0)
            r10 = r1
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            if (r10 == 0) goto L_0x0059
            int r0 = com.tplink.lib.networktoolsbox.c.i.tv_content
            android.view.View r1 = t1.d.a(r12, r0)
            r11 = r1
            android.widget.TextView r11 = (android.widget.TextView) r11
            if (r11 == 0) goto L_0x0059
            ic.y r0 = new ic.y
            r3 = r12
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L_0x0059:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.y.a(android.view.View):ic.y");
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_dialog_permisstion_request, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66913a;
    }
}
