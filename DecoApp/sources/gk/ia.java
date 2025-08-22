package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ia implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82636a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f82637b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f82638c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f82639d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82640e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f82641f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TabLayout f82642g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ViewPager2 f82643h;

    private ia(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2) {
        this.f82636a = constraintLayout;
        this.f82637b = materialCardView;
        this.f82638c = tPTwoLineItemView;
        this.f82639d = button;
        this.f82640e = textView;
        this.f82641f = tPTextView;
        this.f82642g = tabLayout;
        this.f82643h = viewPager2;
    }

    @NonNull
    public static ia a(@NonNull View view) {
        int i10 = R.id.isp_profile_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.isp_profile_cv);
        if (materialCardView != null) {
            i10 = R.id.isp_profile_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.isp_profile_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.next_btn;
                Button button = (Button) d.a(view, R.id.next_btn);
                if (button != null) {
                    i10 = R.id.tips_tv;
                    TextView textView = (TextView) d.a(view, R.id.tips_tv);
                    if (textView != null) {
                        i10 = R.id.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                        if (tPTextView != null) {
                            i10 = R.id.wan_isp_tab_layout;
                            TabLayout tabLayout = (TabLayout) d.a(view, R.id.wan_isp_tab_layout);
                            if (tabLayout != null) {
                                i10 = R.id.wan_isp_tab_viewpager;
                                ViewPager2 viewPager2 = (ViewPager2) d.a(view, R.id.wan_isp_tab_viewpager);
                                if (viewPager2 != null) {
                                    return new ia((ConstraintLayout) view, materialCardView, tPTwoLineItemView, button, textView, tPTextView, tabLayout, viewPager2);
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
    public static ia c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ia d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_ewan_setting_router, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82636a;
    }
}
