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

public final class ii implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82704a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82705b;

    private ii(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView) {
        this.f82704a = constraintLayout;
        this.f82705b = imageView;
    }

    @NonNull
    public static ii a(@NonNull View view) {
        ImageView imageView = (ImageView) d.a(view, R.id.vpn_widget_guide_iv);
        if (imageView != null) {
            return new ii((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.vpn_widget_guide_iv)));
    }

    @NonNull
    public static ii c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ii d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_vpn_widget_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82704a;
    }
}
