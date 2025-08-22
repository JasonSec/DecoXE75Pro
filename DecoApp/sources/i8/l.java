package i8;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f48080a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f48081b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f48082c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f48083d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48084e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48085f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48086g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48087h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f48088i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48089j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final h f48090k;

    private l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TextView textView5, @NonNull h hVar) {
        this.f48080a = coordinatorLayout;
        this.f48081b = tPUnderlineButton;
        this.f48082c = tPUnderlineButton2;
        this.f48083d = button;
        this.f48084e = textView;
        this.f48085f = textView2;
        this.f48086g = textView3;
        this.f48087h = textView4;
        this.f48088i = imageView;
        this.f48089j = textView5;
        this.f48090k = hVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0063, code lost:
        r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.top_bar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static i8.l a(@androidx.annotation.NonNull android.view.View r14) {
        /*
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.btn_advanced_feature
            android.view.View r1 = t1.d.a(r14, r0)
            r4 = r1
            com.tplink.design.button.TPUnderlineButton r4 = (com.tplink.design.button.TPUnderlineButton) r4
            if (r4 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.btn_bottom_link
            android.view.View r1 = t1.d.a(r14, r0)
            r5 = r1
            com.tplink.design.button.TPUnderlineButton r5 = (com.tplink.design.button.TPUnderlineButton) r5
            if (r5 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.btn_install
            android.view.View r1 = t1.d.a(r14, r0)
            r6 = r1
            android.widget.Button r6 = (android.widget.Button) r6
            if (r6 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.content_advanced_feature
            android.view.View r1 = t1.d.a(r14, r0)
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.image_tip_1
            android.view.View r1 = t1.d.a(r14, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.image_tip_2
            android.view.View r1 = t1.d.a(r14, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.image_tip_3
            android.view.View r1 = t1.d.a(r14, r0)
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            if (r10 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.image_view
            android.view.View r1 = t1.d.a(r14, r0)
            r11 = r1
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            if (r11 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.note_download_app
            android.view.View r1 = t1.d.a(r14, r0)
            r12 = r1
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto L_0x0079
            int r0 = com.tplink.apps.feature.parentalcontrols.onthego.c.C0331c.top_bar
            android.view.View r1 = t1.d.a(r14, r0)
            if (r1 == 0) goto L_0x0079
            a7.h r13 = a7.h.a(r1)
            i8.l r0 = new i8.l
            r3 = r14
            androidx.coordinatorlayout.widget.CoordinatorLayout r3 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: i8.l.a(android.view.View):i8.l");
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_manage_app_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f48080a;
    }
}
