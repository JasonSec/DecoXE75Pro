package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ku implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83304a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83305b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83306c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f83307d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f83308e;

    private ku(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ViewPager2 viewPager2) {
        this.f83304a = constraintLayout;
        this.f83305b = imageView;
        this.f83306c = imageView2;
        this.f83307d = viewPager2PageIndicator;
        this.f83308e = viewPager2;
    }

    @NonNull
    public static ku a(@NonNull View view) {
        int i10 = R.id.center_background_image_view;
        ImageView imageView = (ImageView) d.a(view, R.id.center_background_image_view);
        if (imageView != null) {
            i10 = R.id.center_foreground_image_view;
            ImageView imageView2 = (ImageView) d.a(view, R.id.center_foreground_image_view);
            if (imageView2 != null) {
                i10 = R.id.place_guide_indicator;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.place_guide_indicator);
                if (viewPager2PageIndicator != null) {
                    i10 = R.id.place_guide_view_page;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.place_guide_view_page);
                    if (viewPager2 != null) {
                        return new ku((ConstraintLayout) view, imageView, imageView2, viewPager2PageIndicator, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ku c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ku d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.view_stub_onboarding_guide_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83304a;
    }
}
