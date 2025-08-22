package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import t1.c;
import yc.b;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f53624a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53625b;

    private f(@NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.f53624a = imageView;
        this.f53625b = imageView2;
    }

    @NonNull
    public static f a(@NonNull View view) {
        if (view != null) {
            ImageView imageView = (ImageView) view;
            return new f(imageView, imageView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.layout_banner_recycler, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImageView getRoot() {
        return this.f53624a;
    }
}
