package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class x0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f53312a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53313b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f53314c;

    private x0(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.f53312a = relativeLayout;
        this.f53313b = imageView;
        this.f53314c = imageView2;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        int i10 = c.d.select;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.space_icon_iv;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                return new x0((RelativeLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_add_space_icon, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f53312a;
    }
}
