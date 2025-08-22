package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.indicator.ViewPager2PageIndicator;
import t1.c;
import t1.d;

public final class m1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47418a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f47419b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f47420c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ViewPager2 f47421d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2PageIndicator f47422e;

    private m1(@NonNull NestedScrollView nestedScrollView, @NonNull ImageButton imageButton, @NonNull Button button, @NonNull ViewPager2 viewPager2, @NonNull ViewPager2PageIndicator viewPager2PageIndicator) {
        this.f47418a = nestedScrollView;
        this.f47419b = imageButton;
        this.f47420c = button;
        this.f47421d = viewPager2;
        this.f47422e = viewPager2PageIndicator;
    }

    @NonNull
    public static m1 a(@NonNull View view) {
        int i10 = c.d.next_btn;
        ImageButton imageButton = (ImageButton) d.a(view, i10);
        if (imageButton != null) {
            i10 = c.d.start_free_trail_btn;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.d.upgrade_feature_viewpager;
                ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                if (viewPager2 != null) {
                    i10 = c.d.viewpager_indicator;
                    ViewPager2PageIndicator viewPager2PageIndicator = (ViewPager2PageIndicator) d.a(view, i10);
                    if (viewPager2PageIndicator != null) {
                        return new m1((NestedScrollView) view, imageButton, button, viewPager2, viewPager2PageIndicator);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_hs_sheet_parent_control_subscribe_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47418a;
    }
}
