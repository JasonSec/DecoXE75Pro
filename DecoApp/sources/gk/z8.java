package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.tplink.design.extentions.WindowInsetsConstraintLayout;
import com.tplink.design.extentions.WindowInsetsFrameLayout;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.dropdown.TPDropDownView;
import t1.c;
import t1.d;

public final class z8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final WindowInsetsConstraintLayout f86854a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86855b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final BottomNavigationView f86856c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final WindowInsetsConstraintLayout f86857d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPDropDownView f86858e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final WindowInsetsFrameLayout f86859f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final FrameLayout f86860g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final View f86861h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final View f86862i;

    private z8(@NonNull WindowInsetsConstraintLayout windowInsetsConstraintLayout, @NonNull ImageView imageView, @NonNull BottomNavigationView bottomNavigationView, @NonNull WindowInsetsConstraintLayout windowInsetsConstraintLayout2, @NonNull TPDropDownView tPDropDownView, @NonNull WindowInsetsFrameLayout windowInsetsFrameLayout, @NonNull FrameLayout frameLayout, @NonNull View view, @NonNull View view2) {
        this.f86854a = windowInsetsConstraintLayout;
        this.f86855b = imageView;
        this.f86856c = bottomNavigationView;
        this.f86857d = windowInsetsConstraintLayout2;
        this.f86858e = tPDropDownView;
        this.f86859f = windowInsetsFrameLayout;
        this.f86860g = frameLayout;
        this.f86861h = view;
        this.f86862i = view2;
    }

    @NonNull
    public static z8 a(@NonNull View view) {
        int i10 = R.id.close_icon;
        ImageView imageView = (ImageView) d.a(view, R.id.close_icon);
        if (imageView != null) {
            i10 = R.id.dashboard_bottom_tab;
            BottomNavigationView bottomNavigationView = (BottomNavigationView) d.a(view, R.id.dashboard_bottom_tab);
            if (bottomNavigationView != null) {
                WindowInsetsConstraintLayout windowInsetsConstraintLayout = (WindowInsetsConstraintLayout) view;
                i10 = R.id.dashboard_drop_down_view;
                TPDropDownView tPDropDownView = (TPDropDownView) d.a(view, R.id.dashboard_drop_down_view);
                if (tPDropDownView != null) {
                    i10 = R.id.dashboard_network_content;
                    WindowInsetsFrameLayout windowInsetsFrameLayout = (WindowInsetsFrameLayout) d.a(view, R.id.dashboard_network_content);
                    if (windowInsetsFrameLayout != null) {
                        i10 = R.id.fl_guide_tip_container;
                        FrameLayout frameLayout = (FrameLayout) d.a(view, R.id.fl_guide_tip_container);
                        if (frameLayout != null) {
                            i10 = R.id.network_mask;
                            View a10 = d.a(view, R.id.network_mask);
                            if (a10 != null) {
                                i10 = R.id.toolbar_bg;
                                View a11 = d.a(view, R.id.toolbar_bg);
                                if (a11 != null) {
                                    return new z8(windowInsetsConstraintLayout, imageView, bottomNavigationView, windowInsetsConstraintLayout, tPDropDownView, windowInsetsFrameLayout, frameLayout, a10, a11);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_dashboard, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public WindowInsetsConstraintLayout getRoot() {
        return this.f86854a;
    }
}
