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
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class aa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80472a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80473b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f80474c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TabLayout f80475d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ViewPager2 f80476e;

    private aa(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.f80472a = constraintLayout;
        this.f80473b = tPConstraintCardView;
        this.f80474c = tPTwoLineItemView;
        this.f80475d = tabLayout;
        this.f80476e = viewPager2;
    }

    @NonNull
    public static aa a(@NonNull View view) {
        int i10 = R.id.wan_isp_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.wan_isp_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.wan_isp_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.wan_isp_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.wan_isp_tab_layout;
                TabLayout tabLayout = (TabLayout) d.a(view, R.id.wan_isp_tab_layout);
                if (tabLayout != null) {
                    i10 = R.id.wan_isp_viewpager;
                    ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.wan_isp_viewpager);
                    if (viewPager2 != null) {
                        return new aa((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, tabLayout, viewPager2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static aa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static aa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_internet_connection_wan_isp, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80472a;
    }
}
