package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ul implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85737a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85738b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f85739c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f85740d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f85741e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f85742f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f85743g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85744h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f85745i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f85746j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f85747k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f85748l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f85749m;

    private ul(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField6, @NonNull TPTextField tPTextField7, @NonNull TPTextField tPTextField8) {
        this.f85737a = linearLayout;
        this.f85738b = tPConstraintCardView;
        this.f85739c = tPTextField;
        this.f85740d = tPTextField2;
        this.f85741e = tPTextField3;
        this.f85742f = tPTextField4;
        this.f85743g = tPTextField5;
        this.f85744h = tPConstraintCardView2;
        this.f85745i = tPConstraintCardView3;
        this.f85746j = tPTwoLineItemView;
        this.f85747k = tPTextField6;
        this.f85748l = tPTextField7;
        this.f85749m = tPTextField8;
    }

    @NonNull
    public static ul a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.l2tp_pptp_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.l2tp_pptp_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.l2tp_pptp_default_gateway_input;
            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.l2tp_pptp_default_gateway_input);
            if (tPTextField != null) {
                i10 = R.id.l2tp_pptp_f_dns_input;
                TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.l2tp_pptp_f_dns_input);
                if (tPTextField2 != null) {
                    i10 = R.id.l2tp_pptp_ip_input;
                    TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.l2tp_pptp_ip_input);
                    if (tPTextField3 != null) {
                        i10 = R.id.l2tp_pptp_password_input;
                        TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.l2tp_pptp_password_input);
                        if (tPTextField4 != null) {
                            i10 = R.id.l2tp_pptp_s_dns_input;
                            TPTextField tPTextField5 = (TPTextField) d.a(view2, R.id.l2tp_pptp_s_dns_input);
                            if (tPTextField5 != null) {
                                i10 = R.id.l2tp_pptp_secondary_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.l2tp_pptp_secondary_card);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.l2tp_pptp_secondary_connect_type_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.l2tp_pptp_secondary_connect_type_card);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.l2tp_pptp_secondary_connect_type_item;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.l2tp_pptp_secondary_connect_type_item);
                                        if (tPTwoLineItemView != null) {
                                            i10 = R.id.l2tp_pptp_subnet_mask_input;
                                            TPTextField tPTextField6 = (TPTextField) d.a(view2, R.id.l2tp_pptp_subnet_mask_input);
                                            if (tPTextField6 != null) {
                                                i10 = R.id.l2tp_pptp_username_input;
                                                TPTextField tPTextField7 = (TPTextField) d.a(view2, R.id.l2tp_pptp_username_input);
                                                if (tPTextField7 != null) {
                                                    i10 = R.id.l2tp_pptp_vpn_input;
                                                    TPTextField tPTextField8 = (TPTextField) d.a(view2, R.id.l2tp_pptp_vpn_input);
                                                    if (tPTextField8 != null) {
                                                        return new ul((LinearLayout) view2, tPConstraintCardView, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5, tPConstraintCardView2, tPConstraintCardView3, tPTwoLineItemView, tPTextField6, tPTextField7, tPTextField8);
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
    public static ul c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ul d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_wan_setting_l2tp_pptp, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85737a;
    }
}
