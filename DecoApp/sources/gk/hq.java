package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82499a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82500b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f82501c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final pk f82502d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f82503e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f82504f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialCardView f82505g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f82506h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialCardView f82507i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f82508j;

    private hq(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull pk pkVar, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull MaterialCardView materialCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f82499a = nestedScrollView;
        this.f82500b = textView;
        this.f82501c = linearLayout;
        this.f82502d = pkVar;
        this.f82503e = materialCardView;
        this.f82504f = tPTwoLineItemView;
        this.f82505g = materialCardView2;
        this.f82506h = tPSingleLineItemView;
        this.f82507i = materialCardView3;
        this.f82508j = tPTwoLineItemView2;
    }

    @NonNull
    public static hq a(@NonNull View view) {
        int i10 = R.id.description_tv;
        TextView textView = (TextView) d.a(view, R.id.description_tv);
        if (textView != null) {
            i10 = R.id.vlan_detail_layout;
            LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.vlan_detail_layout);
            if (linearLayout != null) {
                i10 = R.id.vlan_id_priority_layout_v3;
                View a10 = d.a(view, R.id.vlan_id_priority_layout_v3);
                if (a10 != null) {
                    pk a11 = pk.a(a10);
                    i10 = R.id.vlan_mode_cv;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.vlan_mode_cv);
                    if (materialCardView != null) {
                        i10 = R.id.vlan_mode_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.vlan_mode_item);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.vlan_switch_cv;
                            MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, R.id.vlan_switch_cv);
                            if (materialCardView2 != null) {
                                i10 = R.id.vlan_switch_item;
                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.vlan_switch_item);
                                if (tPSingleLineItemView != null) {
                                    i10 = R.id.wan_isp_vlan_cv;
                                    MaterialCardView materialCardView3 = (MaterialCardView) d.a(view, R.id.wan_isp_vlan_cv);
                                    if (materialCardView3 != null) {
                                        i10 = R.id.wan_isp_vlan_id;
                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.wan_isp_vlan_id);
                                        if (tPTwoLineItemView2 != null) {
                                            return new hq((NestedScrollView) view, textView, linearLayout, a11, materialCardView, tPTwoLineItemView, materialCardView2, tPSingleLineItemView, materialCardView3, tPTwoLineItemView2);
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
    public static hq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_wan_isp_vlan_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82499a;
    }
}
