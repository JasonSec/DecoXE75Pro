package y8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.design.widget.OcrScanView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import t1.c;

public final class o0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f53107a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f53108b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final PreviewView f53109c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53110d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final OcrScanView f53111e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f53112f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ShapeableImageView f53113g;

    private o0(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull PreviewView previewView, @NonNull TextView textView, @NonNull OcrScanView ocrScanView, @NonNull g gVar, @NonNull ShapeableImageView shapeableImageView) {
        this.f53107a = tPImmersiveCoordinatorLayout;
        this.f53108b = tPUnderlineButton;
        this.f53109c = previewView;
        this.f53110d = textView;
        this.f53111e = ocrScanView;
        this.f53112f = gVar;
        this.f53113g = shapeableImageView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static y8.o0 a(@androidx.annotation.NonNull android.view.View r10) {
        /*
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.manually_set_up_btn
            android.view.View r1 = t1.d.a(r10, r0)
            r4 = r1
            com.tplink.design.button.TPUnderlineButton r4 = (com.tplink.design.button.TPUnderlineButton) r4
            if (r4 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.preview_view
            android.view.View r1 = t1.d.a(r10, r0)
            r5 = r1
            androidx.camera.view.PreviewView r5 = (androidx.camera.view.PreviewView) r5
            if (r5 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.san_tip_tv
            android.view.View r1 = t1.d.a(r10, r0)
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            if (r6 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.scan_ly
            android.view.View r1 = t1.d.a(r10, r0)
            r7 = r1
            com.tplink.apps.design.widget.OcrScanView r7 = (com.tplink.apps.design.widget.OcrScanView) r7
            if (r7 == 0) goto L_0x004d
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.toolbar
            android.view.View r1 = t1.d.a(r10, r0)
            if (r1 == 0) goto L_0x004d
            a7.g r8 = a7.g.a(r1)
            int r0 = com.tplink.apps.feature.smart.onboarding.c.d.torch_iv
            android.view.View r1 = t1.d.a(r10, r0)
            r9 = r1
            com.google.android.material.imageview.ShapeableImageView r9 = (com.google.android.material.imageview.ShapeableImageView) r9
            if (r9 == 0) goto L_0x004d
            y8.o0 r0 = new y8.o0
            r3 = r10
            com.tplink.design.layout.TPImmersiveCoordinatorLayout r3 = (com.tplink.design.layout.TPImmersiveCoordinatorLayout) r3
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r0
        L_0x004d:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r0)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y8.o0.a(android.view.View):y8.o0");
    }

    @NonNull
    public static o0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_matter_payload_scan, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f53107a;
    }
}
