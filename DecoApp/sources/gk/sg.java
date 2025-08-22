package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85295a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85296b;

    private sg(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView) {
        this.f85295a = constraintLayout;
        this.f85296b = imageView;
    }

    @NonNull
    public static sg a(@NonNull View view) {
        ImageView imageView = (ImageView) d.a(view, R.id.icon_image);
        if (imageView != null) {
            return new sg((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.icon_image)));
    }

    @NonNull
    public static sg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_qos_network_service_icon, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85295a;
    }
}
