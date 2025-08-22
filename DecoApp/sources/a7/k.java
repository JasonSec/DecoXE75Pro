package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.design.c;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f22391a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f22392b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f22393c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f22394d;

    private k(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3) {
        this.f22391a = linearLayout;
        this.f22392b = imageView;
        this.f22393c = imageView2;
        this.f22394d = imageView3;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = c.g.strength_left;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.g.strength_middle;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                i10 = c.g.strength_right;
                ImageView imageView3 = (ImageView) d.a(view, i10);
                if (imageView3 != null) {
                    return new k((LinearLayout) view, imageView, imageView2, imageView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_view_signal_intensity, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f22391a;
    }
}
