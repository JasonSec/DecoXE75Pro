package j8;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.feature.parentalcontrols.scaffold.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import com.tplink.design.tablayout.TPTabLayout;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f48235a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTabLayout f48236b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ViewPager2 f48237c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f48238d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPImmersiveCoordinatorLayout f48239e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final h f48240f;

    private b(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull TPTabLayout tPTabLayout, @NonNull ViewPager2 viewPager2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout2, @NonNull h hVar) {
        this.f48235a = tPImmersiveCoordinatorLayout;
        this.f48236b = tPTabLayout;
        this.f48237c = viewPager2;
        this.f48238d = tPConstraintCardView;
        this.f48239e = tPImmersiveCoordinatorLayout2;
        this.f48240f = hVar;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.b.avira_tab_layout;
        TPTabLayout tPTabLayout = (TPTabLayout) d.a(view, i10);
        if (tPTabLayout != null) {
            i10 = c.b.avira_viewpager;
            ViewPager2 viewPager2 = (ViewPager2) d.a(view, i10);
            if (viewPager2 != null) {
                i10 = c.b.banner_container_fl;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout = (TPImmersiveCoordinatorLayout) view;
                    i10 = c.b.parental_control_top_bar;
                    View a10 = d.a(view, i10);
                    if (a10 != null) {
                        return new b(tPImmersiveCoordinatorLayout, tPTabLayout, viewPager2, tPConstraintCardView, tPImmersiveCoordinatorLayout, h.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0335c.fragment_parent_control_scaffold, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f48235a;
    }
}
