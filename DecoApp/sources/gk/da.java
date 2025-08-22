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

public final class da implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81269a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81270b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81271c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f81272d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f81273e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f81274f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f81275g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f81276h;

    private da(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull g gVar) {
        this.f81269a = constraintLayout;
        this.f81270b = button;
        this.f81271c = textView;
        this.f81272d = tPTextView;
        this.f81273e = imageView;
        this.f81274f = imageView2;
        this.f81275g = imageView3;
        this.f81276h = gVar;
    }

    @NonNull
    public static da a(@NonNull View view) {
        int i10 = R.id.btn_primary;
        Button button = (Button) d.a(view, R.id.btn_primary);
        if (button != null) {
            i10 = R.id.error_tip;
            TextView textView = (TextView) d.a(view, R.id.error_tip);
            if (textView != null) {
                i10 = R.id.error_title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.error_title);
                if (tPTextView != null) {
                    i10 = R.id.image_bg;
                    ImageView imageView = (ImageView) d.a(view, R.id.image_bg);
                    if (imageView != null) {
                        i10 = R.id.image_device;
                        ImageView imageView2 = (ImageView) d.a(view, R.id.image_device);
                        if (imageView2 != null) {
                            i10 = R.id.image_error;
                            ImageView imageView3 = (ImageView) d.a(view, R.id.image_error);
                            if (imageView3 != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new da((ConstraintLayout) view, button, textView, tPTextView, imageView, imageView2, imageView3, g.a(a10));
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static da c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static da d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_isp_onboarding_error, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81269a;
    }
}
