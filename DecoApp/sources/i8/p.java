package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48113a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48114b;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView) {
        this.f48113a = constraintLayout;
        this.f48114b = imageView;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.C0331c.map_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            return new p((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.layout_kid_shield_location_card_maker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48113a;
    }
}
