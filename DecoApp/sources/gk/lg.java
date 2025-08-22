package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f83495a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83496b;

    private lg(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView) {
        this.f83495a = frameLayout;
        this.f83496b = imageView;
    }

    @NonNull
    public static lg a(@NonNull View view) {
        ImageView imageView = (ImageView) d.a(view, R.id.illustration_iv);
        if (imageView != null) {
            return new lg((FrameLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.illustration_iv)));
    }

    @NonNull
    public static lg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_onboarding_ocr_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f83495a;
    }
}
