package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ha implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82385a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f82386b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f82387c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f82388d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f82389e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f82390f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ik f82391g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f82392h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f82393i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final lk f82394j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f82395k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f82396l;

    private ha(@NonNull NestedScrollView nestedScrollView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ConstraintLayout constraintLayout, @NonNull ik ikVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull lk lkVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f82385a = nestedScrollView;
        this.f82386b = materialCardView;
        this.f82387c = tPSingleLineItemView;
        this.f82388d = materialCardView2;
        this.f82389e = tPTwoLineItemView;
        this.f82390f = constraintLayout;
        this.f82391g = ikVar;
        this.f82392h = tPConstraintCardView;
        this.f82393i = tPSingleLineItemView2;
        this.f82394j = lkVar;
        this.f82395k = tPConstraintCardView2;
        this.f82396l = tPTwoLineItemView2;
    }

    @NonNull
    public static ha a(@NonNull View view) {
        int i10 = R.id.advanced_setting_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.advanced_setting_cv);
        if (materialCardView != null) {
            i10 = R.id.advanced_setting_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.advanced_setting_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.connection_type_cv;
                MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, R.id.connection_type_cv);
                if (materialCardView2 != null) {
                    i10 = R.id.connection_type_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.connection_type_item);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.detail_cl;
                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.detail_cl);
                        if (constraintLayout != null) {
                            i10 = R.id.dslite_content_layout;
                            View a10 = d.a(view, R.id.dslite_content_layout);
                            if (a10 != null) {
                                ik a11 = ik.a(a10);
                                i10 = R.id.ipv6_enable_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ipv6_enable_card);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.ipv6_enable_item;
                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.ipv6_enable_item);
                                    if (tPSingleLineItemView2 != null) {
                                        i10 = R.id.pppoe_content_layout;
                                        View a12 = d.a(view, R.id.pppoe_content_layout);
                                        if (a12 != null) {
                                            lk a13 = lk.a(a12);
                                            i10 = R.id.vlan_cv;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.vlan_cv);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.vlan_item;
                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.vlan_item);
                                                if (tPTwoLineItemView2 != null) {
                                                    return new ha((NestedScrollView) view, materialCardView, tPSingleLineItemView, materialCardView2, tPTwoLineItemView, constraintLayout, a11, tPConstraintCardView, tPSingleLineItemView2, a13, tPConstraintCardView2, tPTwoLineItemView2);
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
    public static ha c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ha d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_ewan_router_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82385a;
    }
}
