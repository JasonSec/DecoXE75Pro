package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.view.AutoSwitchViewPager2PageIndicator;
import t1.c;
import t1.d;

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49288a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f49289b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f49290c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final AutoSwitchViewPager2PageIndicator f49291d;

    private c0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ViewPager2 viewPager2, @NonNull AutoSwitchViewPager2PageIndicator autoSwitchViewPager2PageIndicator) {
        this.f49288a = constraintLayout;
        this.f49289b = button;
        this.f49290c = viewPager2;
        this.f49291d = autoSwitchViewPager2PageIndicator;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        int i10 = c.C0341c.subscribe_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0341c.unsubscribe_vp;
            ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
            if (viewPager2 != null) {
                i10 = c.C0341c.unsubscribe_vp_indicator;
                AutoSwitchViewPager2PageIndicator autoSwitchViewPager2PageIndicator = (AutoSwitchViewPager2PageIndicator) d.a(view, i10);
                if (autoSwitchViewPager2PageIndicator != null) {
                    return new c0((ConstraintLayout) view, button, viewPager2, autoSwitchViewPager2PageIndicator);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.view_stub_security_pager_group, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49288a;
    }
}
