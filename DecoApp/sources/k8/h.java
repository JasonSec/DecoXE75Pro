package k8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import t1.c;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48447a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48448b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48449c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48450d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f48451e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48452f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48453g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f48454h;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull g gVar) {
        this.f48447a = constraintLayout;
        this.f48448b = tPIndeterminateProgressButton;
        this.f48449c = textView;
        this.f48450d = textView2;
        this.f48451e = imageView;
        this.f48452f = textView3;
        this.f48453g = textView4;
        this.f48454h = gVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static k8.h a(@androidx.annotation.NonNull android.view.View r11) {
        /*
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.btn_enable
            android.view.View r1 = t1.d.a(r11, r0)
            r4 = r1
            com.tplink.design.button.TPIndeterminateProgressButton r4 = (com.tplink.design.button.TPIndeterminateProgressButton) r4
            if (r4 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.content_top_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r5 = r1
            android.widget.TextView r5 = (android.widget.TextView) r5
            if (r5 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.content_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.image_introduction
            android.view.View r1 = t1.d.a(r11, r0)
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.manager_note_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.title_tv
            android.view.View r1 = t1.d.a(r11, r0)
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r9 == 0) goto L_0x0058
            int r0 = com.tplink.apps.feature.qos.dpi.c.C0337c.toolbar
            android.view.View r1 = t1.d.a(r11, r0)
            if (r1 == 0) goto L_0x0058
            a7.g r10 = a7.g.a(r1)
            k8.h r0 = new k8.h
            r3 = r11
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L_0x0058:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.h.a(android.view.View):k8.h");
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_introduction, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48447a;
    }
}
