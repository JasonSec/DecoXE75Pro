package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84842a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f84843b;

    private qs(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2) {
        this.f84842a = constraintLayout;
        this.f84843b = viewPager2;
    }

    @NonNull
    public static qs a(@NonNull View view) {
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.select_server_viewpager);
        if (viewPager2 != null) {
            return new qs((ConstraintLayout) view, viewPager2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.select_server_viewpager)));
    }

    @NonNull
    public static qs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_speed_test_select_server_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84842a;
    }
}
