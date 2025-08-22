package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.advanced.ecomode.c;
import t1.c;
import t1.d;

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33420a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f33421b;

    private k0(@NonNull NestedScrollView nestedScrollView, @NonNull ViewPager2 viewPager2) {
        this.f33420a = nestedScrollView;
        this.f33421b = viewPager2;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = c.e.eco_guide_viewpager;
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
        if (viewPager2 != null) {
            return new k0((NestedScrollView) view, viewPager2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_sheet_eco_mode_general_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33420a;
    }
}
