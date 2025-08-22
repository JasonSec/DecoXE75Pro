package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanLayout;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class x4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f86346a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f86347b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final OcrScanLayout f86348c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final PreviewView f86349d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f86350e;

    private x4(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull OcrScanLayout ocrScanLayout, @NonNull PreviewView previewView, @NonNull g gVar) {
        this.f86346a = immersiveCoordinatorLayout;
        this.f86347b = tPUnderlineButton;
        this.f86348c = ocrScanLayout;
        this.f86349d = previewView;
        this.f86350e = gVar;
    }

    @NonNull
    public static x4 a(@NonNull View view) {
        int i10 = R.id.manually_set_up_btn;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.manually_set_up_btn);
        if (tPUnderlineButton != null) {
            i10 = R.id.ocr_scan_osl;
            OcrScanLayout ocrScanLayout = (OcrScanLayout) d.a(view, R.id.ocr_scan_osl);
            if (ocrScanLayout != null) {
                i10 = R.id.preview_view;
                PreviewView previewView = (PreviewView) d.a(view, R.id.preview_view);
                if (previewView != null) {
                    i10 = R.id.toolbar;
                    View a10 = d.a(view, R.id.toolbar);
                    if (a10 != null) {
                        return new x4((ImmersiveCoordinatorLayout) view, tPUnderlineButton, ocrScanLayout, previewView, g.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_onboarding_ocr, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f86346a;
    }
}
