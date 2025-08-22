package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.design.c;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f22369a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f22370b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f22371c;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ViewPager2 viewPager2) {
        this.f22369a = constraintLayout;
        this.f22370b = imageView;
        this.f22371c = viewPager2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = c.g.back_action_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.g.view_pager;
            ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
            if (viewPager2 != null) {
                return new c((ConstraintLayout) view, imageView, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_fragment_view_pager_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f22369a;
    }
}
