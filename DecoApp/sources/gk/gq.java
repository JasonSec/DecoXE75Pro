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

public final class gq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82215a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82216b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f82217c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ok f82218d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final pk f82219e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialCardView f82220f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f82221g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialCardView f82222h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f82223i;

    private gq(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull ok okVar, @NonNull pk pkVar, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull MaterialCardView materialCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f82215a = nestedScrollView;
        this.f82216b = textView;
        this.f82217c = linearLayout;
        this.f82218d = okVar;
        this.f82219e = pkVar;
        this.f82220f = materialCardView;
        this.f82221g = tPTwoLineItemView;
        this.f82222h = materialCardView2;
        this.f82223i = tPSingleLineItemView;
    }

    @NonNull
    public static gq a(@NonNull View view) {
        int i10 = R.id.description_tv;
        TextView textView = (TextView) d.a(view, R.id.description_tv);
        if (textView != null) {
            i10 = R.id.vlan_detail_layout;
            LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.vlan_detail_layout);
            if (linearLayout != null) {
                i10 = R.id.vlan_id_priority_layout_v2;
                View a10 = d.a(view, R.id.vlan_id_priority_layout_v2);
                if (a10 != null) {
                    ok a11 = ok.a(a10);
                    i10 = R.id.vlan_id_priority_layout_v3;
                    View a12 = d.a(view, R.id.vlan_id_priority_layout_v3);
                    if (a12 != null) {
                        pk a13 = pk.a(a12);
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
                                        return new gq((NestedScrollView) view, textView, linearLayout, a11, a13, materialCardView, tPTwoLineItemView, materialCardView2, tPSingleLineItemView);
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
    public static gq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_vlan_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82215a;
    }
}
