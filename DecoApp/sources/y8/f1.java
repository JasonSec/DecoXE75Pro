package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class f1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f52872a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52873b;

    private f1(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView) {
        this.f52872a = frameLayout;
        this.f52873b = imageView;
    }

    @NonNull
    public static f1 a(@NonNull View view) {
        int i10 = c.d.illustration_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            return new f1((FrameLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_onboarding_ocr_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f52872a;
    }
}
