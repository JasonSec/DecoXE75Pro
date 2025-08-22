package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class k8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83146a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f83147b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2PageIndicator f83148c;

    private k8(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2, @NonNull ViewPager2PageIndicator viewPager2PageIndicator) {
        this.f83146a = constraintLayout;
        this.f83147b = viewPager2;
        this.f83148c = viewPager2PageIndicator;
    }

    @NonNull
    public static k8 a(@NonNull View view) {
        int i10 = R.id.antivirus_viewpager;
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.antivirus_viewpager);
        if (viewPager2 != null) {
            i10 = R.id.page_indicator;
            ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, R.id.page_indicator);
            if (viewPager2PageIndicator != null) {
                return new k8((ConstraintLayout) view, viewPager2, viewPager2PageIndicator);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_antivirus_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83146a;
    }
}
