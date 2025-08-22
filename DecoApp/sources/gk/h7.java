package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanView;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class h7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f82349a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final PreviewView f82350b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final OcrScanView f82351c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f82352d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ShapeableImageView f82353e;

    private h7(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull PreviewView previewView, @NonNull OcrScanView ocrScanView, @NonNull g gVar, @NonNull ShapeableImageView shapeableImageView) {
        this.f82349a = immersiveCoordinatorLayout;
        this.f82350b = previewView;
        this.f82351c = ocrScanView;
        this.f82352d = gVar;
        this.f82353e = shapeableImageView;
    }

    @NonNull
    public static h7 a(@NonNull View view) {
        int i10 = R.id.preview_view;
        PreviewView previewView = (PreviewView) d.a(view, R.id.preview_view);
        if (previewView != null) {
            i10 = R.id.scan_ly;
            OcrScanView ocrScanView = (OcrScanView) d.a(view, R.id.scan_ly);
            if (ocrScanView != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    g a11 = g.a(a10);
                    i10 = R.id.torch_iv;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, R.id.torch_iv);
                    if (shapeableImageView != null) {
                        return new h7((ImmersiveCoordinatorLayout) view, previewView, ocrScanView, a11, shapeableImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_vpn_scan, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f82349a;
    }
}
