package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66567a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f66568b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f66569c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f66570d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f66571e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f66572f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ProgressBar f66573g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f66574h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f66575i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final CardView f66576j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPMaterialToolBar f66577k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPUnderlineButton f66578l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f66579m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f66580n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f66581o;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextField tPTextField, @NonNull Group group, @NonNull View view, @NonNull ImageView imageView, @NonNull ProgressBar progressBar, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull CardView cardView, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2) {
        this.f66567a = constraintLayout;
        this.f66568b = button;
        this.f66569c = tPTextField;
        this.f66570d = group;
        this.f66571e = view;
        this.f66572f = imageView;
        this.f66573g = progressBar;
        this.f66574h = recyclerView;
        this.f66575i = constraintLayout2;
        this.f66576j = cardView;
        this.f66577k = tPMaterialToolBar;
        this.f66578l = tPUnderlineButton;
        this.f66579m = textView;
        this.f66580n = tPTextView;
        this.f66581o = tPTextView2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        r1 = com.tplink.lib.networktoolsbox.c.i.host_divider;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static ic.n a(@androidx.annotation.NonNull android.view.View r19) {
        /*
            r0 = r19
            int r1 = com.tplink.lib.networktoolsbox.c.i.btn_scan
            android.view.View r2 = t1.d.a(r0, r1)
            r5 = r2
            android.widget.Button r5 = (android.widget.Button) r5
            if (r5 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.et_target_host
            android.view.View r2 = t1.d.a(r0, r1)
            r6 = r2
            com.tplink.design.text.TPTextField r6 = (com.tplink.design.text.TPTextField) r6
            if (r6 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.group_scanning_info
            android.view.View r2 = t1.d.a(r0, r1)
            r7 = r2
            androidx.constraintlayout.widget.Group r7 = (androidx.constraintlayout.widget.Group) r7
            if (r7 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.host_divider
            android.view.View r8 = t1.d.a(r0, r1)
            if (r8 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.iv_no_result
            android.view.View r2 = t1.d.a(r0, r1)
            r9 = r2
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            if (r9 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.pb_scan
            android.view.View r2 = t1.d.a(r0, r1)
            r10 = r2
            android.widget.ProgressBar r10 = (android.widget.ProgressBar) r10
            if (r10 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.recyclerview_scan_port
            android.view.View r2 = t1.d.a(r0, r1)
            r11 = r2
            androidx.recyclerview.widget.RecyclerView r11 = (androidx.recyclerview.widget.RecyclerView) r11
            if (r11 == 0) goto L_0x009c
            r12 = r0
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            int r1 = com.tplink.lib.networktoolsbox.c.i.target_host_layout
            android.view.View r2 = t1.d.a(r0, r1)
            r13 = r2
            androidx.cardview.widget.CardView r13 = (androidx.cardview.widget.CardView) r13
            if (r13 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.toolbar
            android.view.View r2 = t1.d.a(r0, r1)
            r14 = r2
            com.tplink.design.topbar.TPMaterialToolBar r14 = (com.tplink.design.topbar.TPMaterialToolBar) r14
            if (r14 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_scan_current_device
            android.view.View r2 = t1.d.a(r0, r1)
            r15 = r2
            com.tplink.design.button.TPUnderlineButton r15 = (com.tplink.design.button.TPUnderlineButton) r15
            if (r15 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_scanning_detail_info
            android.view.View r2 = t1.d.a(r0, r1)
            r16 = r2
            android.widget.TextView r16 = (android.widget.TextView) r16
            if (r16 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_scanning_host
            android.view.View r2 = t1.d.a(r0, r1)
            r17 = r2
            com.tplink.design.text.TPTextView r17 = (com.tplink.design.text.TPTextView) r17
            if (r17 == 0) goto L_0x009c
            int r1 = com.tplink.lib.networktoolsbox.c.i.tv_title
            android.view.View r2 = t1.d.a(r0, r1)
            r18 = r2
            com.tplink.design.text.TPTextView r18 = (com.tplink.design.text.TPTextView) r18
            if (r18 == 0) goto L_0x009c
            ic.n r0 = new ic.n
            r3 = r0
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r0
        L_0x009c:
            android.content.res.Resources r0 = r19.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ic.n.a(android.view.View):ic.n");
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_port_checker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66567a;
    }
}
