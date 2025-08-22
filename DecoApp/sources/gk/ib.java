package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ib implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82644a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82645b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f82646c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82647d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f82648e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f82649f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f82650g;

    private ib(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f82644a = constraintLayout;
        this.f82645b = button;
        this.f82646c = button2;
        this.f82647d = textView;
        this.f82648e = imageView;
        this.f82649f = tPTextView;
        this.f82650g = gVar;
    }

    @NonNull
    public static ib a(@NonNull View view) {
        int i10 = R.id.camera_scan_btn;
        Button button = (Button) d.a(view, R.id.camera_scan_btn);
        if (button != null) {
            i10 = R.id.manually_set_up_btn;
            Button button2 = (Button) d.a(view, R.id.manually_set_up_btn);
            if (button2 != null) {
                i10 = R.id.ocr_guide_description;
                TextView textView = (TextView) d.a(view, R.id.ocr_guide_description);
                if (textView != null) {
                    i10 = R.id.ocr_guide_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.ocr_guide_iv);
                    if (imageView != null) {
                        i10 = R.id.ocr_guide_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.ocr_guide_title);
                        if (tPTextView != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new ib((ConstraintLayout) view, button, button2, textView, imageView, tPTextView, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ib c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ib d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ocr_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82644a;
    }
}
