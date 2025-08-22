package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86863a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f86864b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TabLayout f86865c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Barrier f86866d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TabLayout f86867e;

    private z9(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2, @NonNull TabLayout tabLayout, @NonNull Barrier barrier, @NonNull TabLayout tabLayout2) {
        this.f86863a = constraintLayout;
        this.f86864b = viewPager2;
        this.f86865c = tabLayout;
        this.f86866d = barrier;
        this.f86867e = tabLayout2;
    }

    @NonNull
    public static z9 a(@NonNull View view) {
        int i10 = R.id.internet_connection_viewpager;
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.internet_connection_viewpager);
        if (viewPager2 != null) {
            i10 = R.id.rounded_tab_layout;
            TabLayout tabLayout = (TabLayout) d.a(view, R.id.rounded_tab_layout);
            if (tabLayout != null) {
                i10 = R.id.tab_barrier;
                Barrier barrier = (Barrier) d.a(view, R.id.tab_barrier);
                if (barrier != null) {
                    i10 = R.id.tab_layout;
                    TabLayout tabLayout2 = (TabLayout) d.a(view, R.id.tab_layout);
                    if (tabLayout2 != null) {
                        return new z9((ConstraintLayout) view, viewPager2, tabLayout, barrier, tabLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_internet_connection, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86863a;
    }
}
