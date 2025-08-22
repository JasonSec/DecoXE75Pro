package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import t1.c;
import t1.d;

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53001a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53002b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f53003c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f53004d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f53005e;

    private k0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ViewPager2 viewPager2) {
        this.f53001a = constraintLayout;
        this.f53002b = imageView;
        this.f53003c = tPUnderlineButton;
        this.f53004d = viewPager2PageIndicator;
        this.f53005e = viewPager2;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = c.d.back_action_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.link_button_tv;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
            if (tPUnderlineButton != null) {
                i10 = c.d.page_indicator_layout;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, i10);
                if (viewPager2PageIndicator != null) {
                    i10 = c.d.view_pager;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                    if (viewPager2 != null) {
                        return new k0((ConstraintLayout) view, imageView, tPUnderlineButton, viewPager2PageIndicator, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_outdoor_guide_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53001a;
    }
}
