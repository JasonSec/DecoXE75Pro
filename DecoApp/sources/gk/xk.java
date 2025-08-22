package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrScanView;
import t1.c;
import t1.d;

public final class xk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f86457a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Space f86458b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86459c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final OcrScanView f86460d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ShapeableImageView f86461e;

    private xk(@NonNull View view, @NonNull Space space, @NonNull TextView textView, @NonNull OcrScanView ocrScanView, @NonNull ShapeableImageView shapeableImageView) {
        this.f86457a = view;
        this.f86458b = space;
        this.f86459c = textView;
        this.f86460d = ocrScanView;
        this.f86461e = shapeableImageView;
    }

    @NonNull
    public static xk a(@NonNull View view) {
        int i10 = R.id.anchor_view;
        Space space = (Space) d.a(view, R.id.anchor_view);
        if (space != null) {
            i10 = R.id.san_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.san_tip_tv);
            if (textView != null) {
                i10 = R.id.scan_ly;
                OcrScanView ocrScanView = (OcrScanView) d.a(view, R.id.scan_ly);
                if (ocrScanView != null) {
                    i10 = R.id.torch_iv;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view, R.id.torch_iv);
                    if (shapeableImageView != null) {
                        return new xk(view, space, textView, ocrScanView, shapeableImageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xk b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup != null) {
            layoutInflater.inflate(R.layout.layout_ocr_scan, viewGroup);
            return a(viewGroup);
        }
        throw new NullPointerException("parent");
    }

    @NonNull
    public View getRoot() {
        return this.f86457a;
    }
}
