package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.apps.feature.smart.smartaction.c;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51332a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TabLayout f51333b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f51334c;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.f51332a = constraintLayout;
        this.f51333b = tabLayout;
        this.f51334c = viewPager2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = c.C0358c.smart_tab_layout;
        TabLayout tabLayout = (TabLayout) d.a(view, i10);
        if (tabLayout != null) {
            i10 = c.C0358c.smart_viewpager;
            ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
            if (viewPager2 != null) {
                return new a((ConstraintLayout) view, tabLayout, viewPager2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_activity_smart_action, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51332a;
    }
}
