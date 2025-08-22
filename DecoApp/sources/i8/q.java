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

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48115a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48116b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48117c;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.f48115a = constraintLayout;
        this.f48116b = imageView;
        this.f48117c = imageView2;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.C0331c.avatar_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0331c.marker_iv;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                return new q((ConstraintLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.layout_map_marker, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48115a;
    }
}
