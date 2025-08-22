package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.tabs.TabLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ln implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83544a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f83545b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83546c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83547d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f83548e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f83549f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83550g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83551h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final NestedScrollView f83552i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TabLayout f83553j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f83554k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f83555l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Button f83556m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ViewPager2 f83557n;

    private ln(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull MaterialCardView materialCardView, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull TextView textView2, @NonNull NestedScrollView nestedScrollView, @NonNull TabLayout tabLayout, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Button button, @NonNull ViewPager2 viewPager2) {
        this.f83544a = constraintLayout;
        this.f83545b = tPSingleLineItemView;
        this.f83546c = tPConstraintCardView;
        this.f83547d = recyclerView;
        this.f83548e = materialCardView;
        this.f83549f = tPTextField;
        this.f83550g = textView;
        this.f83551h = textView2;
        this.f83552i = nestedScrollView;
        this.f83553j = tabLayout;
        this.f83554k = textView3;
        this.f83555l = textView4;
        this.f83556m = button;
        this.f83557n = viewPager2;
    }

    @NonNull
    public static ln a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.add_mac_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.add_mac_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.client_white_list_ccv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.client_white_list_ccv);
            if (tPConstraintCardView != null) {
                i10 = R.id.client_white_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.client_white_list_rv);
                if (recyclerView != null) {
                    i10 = R.id.custom_mac_card;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.custom_mac_card);
                    if (materialCardView != null) {
                        i10 = R.id.custom_mac_tv;
                        TPTextField tPTextField = (TPTextField) d.a(view2, R.id.custom_mac_tv);
                        if (tPTextField != null) {
                            i10 = R.id.enter_mac_tv;
                            TextView textView = (TextView) d.a(view2, R.id.enter_mac_tv);
                            if (textView != null) {
                                i10 = R.id.error_text;
                                TextView textView2 = (TextView) d.a(view2, R.id.error_text);
                                if (textView2 != null) {
                                    i10 = R.id.guide_nsv;
                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.guide_nsv);
                                    if (nestedScrollView != null) {
                                        i10 = R.id.tab_layout;
                                        TabLayout tabLayout = (TabLayout) d.a(view2, R.id.tab_layout);
                                        if (tabLayout != null) {
                                            i10 = R.id.turn_on_tip_tv;
                                            TextView textView3 = (TextView) d.a(view2, R.id.turn_on_tip_tv);
                                            if (textView3 != null) {
                                                i10 = R.id.turn_on_title_tv;
                                                TextView textView4 = (TextView) d.a(view2, R.id.turn_on_title_tv);
                                                if (textView4 != null) {
                                                    i10 = R.id.virtual_mac_off_btn;
                                                    Button button = (Button) d.a(view2, R.id.virtual_mac_off_btn);
                                                    if (button != null) {
                                                        i10 = R.id.white_list_custom_tab_viewpager;
                                                        ViewPager2 viewPager2 = (ViewPager2) d.a(view2, R.id.white_list_custom_tab_viewpager);
                                                        if (viewPager2 != null) {
                                                            return new ln((ConstraintLayout) view2, tPSingleLineItemView, tPConstraintCardView, recyclerView, materialCardView, tPTextField, textView, textView2, nestedScrollView, tabLayout, textView3, textView4, button, viewPager2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ln c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ln d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_white_list_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83544a;
    }
}
