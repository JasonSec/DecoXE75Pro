package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ba implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80697a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80698b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f80699c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final pl f80700d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ql f80701e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f80702f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f80703g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f80704h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f80705i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f80706j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ul f80707k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f80708l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f80709m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final vl f80710n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ul f80711o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final wl f80712p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f80713q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f80714r;

    private ba(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ConstraintLayout constraintLayout, @NonNull pl plVar, @NonNull ql qlVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull ul ulVar, @NonNull TPTextField tPTextField, @NonNull TextView textView2, @NonNull vl vlVar, @NonNull ul ulVar2, @NonNull wl wlVar, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f80697a = nestedScrollView;
        this.f80698b = tPConstraintCardView;
        this.f80699c = constraintLayout;
        this.f80700d = plVar;
        this.f80701e = qlVar;
        this.f80702f = tPConstraintCardView2;
        this.f80703g = tPTwoLineItemView;
        this.f80704h = tPConstraintCardView3;
        this.f80705i = tPSingleLineItemView;
        this.f80706j = textView;
        this.f80707k = ulVar;
        this.f80708l = tPTextField;
        this.f80709m = textView2;
        this.f80710n = vlVar;
        this.f80711o = ulVar2;
        this.f80712p = wlVar;
        this.f80713q = tPConstraintCardView4;
        this.f80714r = tPTwoLineItemView2;
    }

    @NonNull
    public static ba a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cc_mtu_size;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.cc_mtu_size);
        if (tPConstraintCardView != null) {
            i10 = R.id.cl_mtu_size;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.cl_mtu_size);
            if (constraintLayout != null) {
                i10 = R.id.ds_lite_layout;
                View a10 = d.a(view2, R.id.ds_lite_layout);
                if (a10 != null) {
                    pl a11 = pl.a(a10);
                    i10 = R.id.dynamic_ip_layout;
                    View a12 = d.a(view2, R.id.dynamic_ip_layout);
                    if (a12 != null) {
                        ql a13 = ql.a(a12);
                        i10 = R.id.internet_connection_type_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.internet_connection_type_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.internet_connection_type_item;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.internet_connection_type_item);
                            if (tPTwoLineItemView != null) {
                                i10 = R.id.isp_pppoe_advanced_setting_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.isp_pppoe_advanced_setting_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.isp_pppoe_advanced_setting_item;
                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.isp_pppoe_advanced_setting_item);
                                    if (tPSingleLineItemView != null) {
                                        i10 = R.id.isp_pppoe_advanced_tip_tv;
                                        TextView textView = (TextView) d.a(view2, R.id.isp_pppoe_advanced_tip_tv);
                                        if (textView != null) {
                                            i10 = R.id.l2tp_ppt_layout;
                                            View a14 = d.a(view2, R.id.l2tp_ppt_layout);
                                            if (a14 != null) {
                                                ul a15 = ul.a(a14);
                                                i10 = R.id.mtu_size;
                                                TPTextField tPTextField = (TPTextField) d.a(view2, R.id.mtu_size);
                                                if (tPTextField != null) {
                                                    i10 = R.id.mtu_size_tip;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.mtu_size_tip);
                                                    if (textView2 != null) {
                                                        i10 = R.id.pppoe_layout;
                                                        View a16 = d.a(view2, R.id.pppoe_layout);
                                                        if (a16 != null) {
                                                            vl a17 = vl.a(a16);
                                                            i10 = R.id.pptp_layout;
                                                            View a18 = d.a(view2, R.id.pptp_layout);
                                                            if (a18 != null) {
                                                                ul a19 = ul.a(a18);
                                                                i10 = R.id.static_ip_layout;
                                                                View a20 = d.a(view2, R.id.static_ip_layout);
                                                                if (a20 != null) {
                                                                    wl a21 = wl.a(a20);
                                                                    i10 = R.id.vlan_cv;
                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.vlan_cv);
                                                                    if (tPConstraintCardView4 != null) {
                                                                        i10 = R.id.vlan_item;
                                                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.vlan_item);
                                                                        if (tPTwoLineItemView2 != null) {
                                                                            return new ba((NestedScrollView) view2, tPConstraintCardView, constraintLayout, a11, a13, tPConstraintCardView2, tPTwoLineItemView, tPConstraintCardView3, tPSingleLineItemView, textView, a15, tPTextField, textView2, a17, a19, a21, tPConstraintCardView4, tPTwoLineItemView2);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ba c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ba d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ipv4_connection_type_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80697a;
    }
}
