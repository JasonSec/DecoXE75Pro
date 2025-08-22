package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.tablayout.TPTabLayout;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48182a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48183b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTabLayout f48184c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f48185d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f48186e;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTabLayout tPTabLayout, @NonNull TPTextView tPTextView, @NonNull ViewPager2 viewPager2) {
        this.f48182a = constraintLayout;
        this.f48183b = button;
        this.f48184c = tPTabLayout;
        this.f48185d = tPTextView;
        this.f48186e = viewPager2;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.C0331c.btn_access_allow;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0331c.location_authorize_tab_layout;
            TPTabLayout tPTabLayout = (TPTabLayout) d.a(view, i10);
            if (tPTabLayout != null) {
                i10 = c.C0331c.location_authorize_title;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    i10 = c.C0331c.location_authorize_viewpager;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
                    if (viewPager2 != null) {
                        return new w((ConstraintLayout) view, button, tPTabLayout, tPTextView, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_kid_shield_location_access_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48182a;
    }
}
