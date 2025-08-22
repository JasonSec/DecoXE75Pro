package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.NestedScrollableHost;
import t1.c;
import t1.d;

public final class s8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85227a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85228b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85229c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TabLayout f85230d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f85231e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final NestedScrollableHost f85232f;

    private s8(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, @NonNull NestedScrollableHost nestedScrollableHost) {
        this.f85227a = constraintLayout;
        this.f85228b = tPConstraintCardView;
        this.f85229c = tPSingleLineItemView;
        this.f85230d = tabLayout;
        this.f85231e = viewPager2;
        this.f85232f = nestedScrollableHost;
    }

    @NonNull
    public static s8 a(@NonNull View view) {
        int i10 = R.id.cellular_wan_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.cellular_wan_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.cellular_wan_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.cellular_wan_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.cellular_wan_tab_layout;
                TabLayout tabLayout = (TabLayout) d.a(view, R.id.cellular_wan_tab_layout);
                if (tabLayout != null) {
                    i10 = R.id.cellular_wan_viewpager;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.cellular_wan_viewpager);
                    if (viewPager2 != null) {
                        i10 = R.id.viewpager_container;
                        NestedScrollableHost nestedScrollableHost = (NestedScrollableHost) d.a(view, R.id.viewpager_container);
                        if (nestedScrollableHost != null) {
                            return new s8((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tabLayout, viewPager2, nestedScrollableHost);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_cellular_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85227a;
    }
}
