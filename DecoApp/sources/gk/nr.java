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

public final class nr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83967a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f83968b;

    private nr(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2) {
        this.f83967a = constraintLayout;
        this.f83968b = viewPager2;
    }

    @NonNull
    public static nr a(@NonNull View view) {
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.guide_viewpager);
        if (viewPager2 != null) {
            return new nr((ConstraintLayout) view, viewPager2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.guide_viewpager)));
    }

    @NonNull
    public static nr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_port_forwarding_select_internal_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83967a;
    }
}
