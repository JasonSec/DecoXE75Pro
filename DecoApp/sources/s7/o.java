package s7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.ip.c;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34939a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f34940b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f34941c;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f34939a = constraintLayout;
        this.f34940b = imageView;
        this.f34941c = textView;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.b.icon;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.b.title;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new o((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_layout_pop_menu_hook, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34939a;
    }
}
