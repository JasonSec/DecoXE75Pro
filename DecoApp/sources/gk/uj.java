package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class uj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f85732a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85733b;

    private uj(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView) {
        this.f85732a = relativeLayout;
        this.f85733b = imageView;
    }

    @NonNull
    public static uj a(@NonNull View view) {
        ImageView imageView = (ImageView) d.a(view, R.id.click_view_float);
        if (imageView != null) {
            return new uj((RelativeLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.click_view_float)));
    }

    @NonNull
    public static uj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static uj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_float_window, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f85732a;
    }
}
