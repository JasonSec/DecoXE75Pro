package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.report.c;
import com.tplink.design.layout.TPView;
import com.tplink.design.tablayout.TPTabLayout;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f48671a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f48672b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f48673c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPView f48674d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final CollapsingToolbarLayout f48675e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f48676f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ViewPager2 f48677g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final GridLayout f48678h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48679i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48680j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48681k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final CoordinatorLayout f48682l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTabLayout f48683m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final MaterialToolbar f48684n;

    private a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull Button button, @NonNull TPView tPView, @NonNull CollapsingToolbarLayout collapsingToolbarLayout, @NonNull ConstraintLayout constraintLayout, @NonNull ViewPager2 viewPager2, @NonNull GridLayout gridLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull CoordinatorLayout coordinatorLayout2, @NonNull TPTabLayout tPTabLayout, @NonNull MaterialToolbar materialToolbar) {
        this.f48671a = coordinatorLayout;
        this.f48672b = appBarLayout;
        this.f48673c = button;
        this.f48674d = tPView;
        this.f48675e = collapsingToolbarLayout;
        this.f48676f = constraintLayout;
        this.f48677g = viewPager2;
        this.f48678h = gridLayout;
        this.f48679i = textView;
        this.f48680j = textView2;
        this.f48681k = textView3;
        this.f48682l = coordinatorLayout2;
        this.f48683m = tPTabLayout;
        this.f48684n = materialToolbar;
    }

    @NonNull
    public static a a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
        if (appBarLayout != null) {
            i10 = c.e.btn_monthly_week_transform;
            Button button = (Button) d.a(view2, i10);
            if (button != null) {
                i10 = c.e.collapsing_bg_iv;
                TPView tPView = (TPView) d.a(view2, i10);
                if (tPView != null) {
                    i10 = c.e.collapsing_layout;
                    CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) d.a(view2, i10);
                    if (collapsingToolbarLayout != null) {
                        i10 = c.e.date_layout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                        if (constraintLayout != null) {
                            i10 = c.e.fragment_homecare_report;
                            ViewPager2 viewPager2 = (ViewPager2) d.a(view2, i10);
                            if (viewPager2 != null) {
                                i10 = c.e.gl_date;
                                GridLayout gridLayout = (GridLayout) d.a(view2, i10);
                                if (gridLayout != null) {
                                    i10 = c.e.monthly_period_select;
                                    TextView textView = (TextView) d.a(view2, i10);
                                    if (textView != null) {
                                        i10 = c.e.monthly_period_select_top;
                                        TextView textView2 = (TextView) d.a(view2, i10);
                                        if (textView2 != null) {
                                            i10 = c.e.report_tv;
                                            TextView textView3 = (TextView) d.a(view2, i10);
                                            if (textView3 != null) {
                                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view2;
                                                i10 = c.e.tab;
                                                TPTabLayout tPTabLayout = (TPTabLayout) d.a(view2, i10);
                                                if (tPTabLayout != null) {
                                                    i10 = c.e.toolbar;
                                                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view2, i10);
                                                    if (materialToolbar != null) {
                                                        return new a(coordinatorLayout, appBarLayout, button, tPView, collapsingToolbarLayout, constraintLayout, viewPager2, gridLayout, textView, textView2, textView3, coordinatorLayout, tPTabLayout, materialToolbar);
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.activity_home_care_avira_report, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f48671a;
    }
}
