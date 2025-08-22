package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class r1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53198a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53199b;

    private r1(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView) {
        this.f53198a = constraintLayout;
        this.f53199b = imageView;
    }

    @NonNull
    public static r1 a(@NonNull View view) {
        int i10 = c.d.lock_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            return new r1((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_kwikset_lock_914_reset, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53198a;
    }
}
