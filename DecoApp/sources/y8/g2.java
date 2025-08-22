package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class g2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52903a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f52904b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f52905c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2PageIndicator f52906d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f52907e;

    private g2(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull ViewPager2PageIndicator viewPager2PageIndicator, @NonNull ViewPager2 viewPager2) {
        this.f52903a = constraintLayout;
        this.f52904b = button;
        this.f52905c = tPTextView;
        this.f52906d = viewPager2PageIndicator;
        this.f52907e = viewPager2;
    }

    @NonNull
    public static g2 a(@NonNull View view) {
        int i10 = c.d.add_this_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.content_title;
            TPTextView tPTextView = (TPTextView) d.a(view, i10);
            if (tPTextView != null) {
                i10 = c.d.indicator;
                ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, i10);
                if (viewPager2PageIndicator != null) {
                    i10 = c.d.view_pager;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                    if (viewPager2 != null) {
                        return new g2((ConstraintLayout) view, button, tPTextView, viewPager2PageIndicator, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_iot_tss_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52903a;
    }
}
