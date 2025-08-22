package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import com.tplink.design.webview.TPSecurityWebView;
import t1.c;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f22360a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ProgressBar f22361b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f22362c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSecurityWebView f22363d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f22364e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f22365f;

    private a(@NonNull LinearLayout linearLayout, @NonNull ProgressBar progressBar, @NonNull g gVar, @NonNull TPSecurityWebView tPSecurityWebView, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout) {
        this.f22360a = linearLayout;
        this.f22361b = progressBar;
        this.f22362c = gVar;
        this.f22363d = tPSecurityWebView;
        this.f22364e = imageView;
        this.f22365f = relativeLayout;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = com.tplink.apps.design.c.g.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static a7.a a(@androidx.annotation.NonNull android.view.View r9) {
        /*
            int r0 = com.tplink.apps.design.c.g.progressbar
            android.view.View r1 = t1.d.a(r9, r0)
            r4 = r1
            android.widget.ProgressBar r4 = (android.widget.ProgressBar) r4
            if (r4 == 0) goto L_0x0042
            int r0 = com.tplink.apps.design.c.g.toolbar
            android.view.View r1 = t1.d.a(r9, r0)
            if (r1 == 0) goto L_0x0042
            a7.g r5 = a7.g.a(r1)
            int r0 = com.tplink.apps.design.c.g.webview
            android.view.View r1 = t1.d.a(r9, r0)
            r6 = r1
            com.tplink.design.webview.TPSecurityWebView r6 = (com.tplink.design.webview.TPSecurityWebView) r6
            if (r6 == 0) goto L_0x0042
            int r0 = com.tplink.apps.design.c.g.webview_failed_image
            android.view.View r1 = t1.d.a(r9, r0)
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x0042
            int r0 = com.tplink.apps.design.c.g.webview_load_failed_layout
            android.view.View r1 = t1.d.a(r9, r0)
            r8 = r1
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8
            if (r8 == 0) goto L_0x0042
            a7.a r0 = new a7.a
            r3 = r9
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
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
        throw new UnsupportedOperationException("Method not decompiled: a7.a.a(android.view.View):a7.a");
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_activity_common_web, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f22360a;
    }
}
