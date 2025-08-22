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

public final class zo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86941a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ViewPager2 f86942b;

    private zo(@NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2) {
        this.f86941a = constraintLayout;
        this.f86942b = viewPager2;
    }

    @NonNull
    public static zo a(@NonNull View view) {
        ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.update_viewpager);
        if (viewPager2 != null) {
            return new zo((ConstraintLayout) view, viewPager2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.update_viewpager)));
    }

    @NonNull
    public static zo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_firmware_auto_upgrade_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86941a;
    }
}
