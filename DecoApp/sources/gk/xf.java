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

public final class xf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f86430a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86431b;

    private xf(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView) {
        this.f86430a = frameLayout;
        this.f86431b = imageView;
    }

    @NonNull
    public static xf a(@NonNull View view) {
        ImageView imageView = (ImageView) d.a(view, R.id.location_guide_item);
        if (imageView != null) {
            return new xf((FrameLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.location_guide_item)));
    }

    @NonNull
    public static xf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_location_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f86430a;
    }
}
