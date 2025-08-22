package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f33999a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f34000b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f34001c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f34002d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f34003e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f34004f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f34005g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f34006h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f34007i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f34008j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f34009k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f34010l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f34011m;

    private v(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField6, @NonNull TPTextField tPTextField7, @NonNull TPTextField tPTextField8) {
        this.f33999a = linearLayout;
        this.f34000b = tPConstraintCardView;
        this.f34001c = tPTextField;
        this.f34002d = tPTextField2;
        this.f34003e = tPTextField3;
        this.f34004f = tPTextField4;
        this.f34005g = tPTextField5;
        this.f34006h = tPConstraintCardView2;
        this.f34007i = tPConstraintCardView3;
        this.f34008j = tPTwoLineItemView;
        this.f34009k = tPTextField6;
        this.f34010l = tPTextField7;
        this.f34011m = tPTextField8;
    }

    @NonNull
    public static v a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.l2tp_pptp_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.l2tp_pptp_default_gateway_input;
            TPTextField tPTextField = (TPTextField) d.a(view2, i10);
            if (tPTextField != null) {
                i10 = c.b.l2tp_pptp_f_dns_input;
                TPTextField tPTextField2 = (TPTextField) d.a(view2, i10);
                if (tPTextField2 != null) {
                    i10 = c.b.l2tp_pptp_ip_input;
                    TPTextField tPTextField3 = (TPTextField) d.a(view2, i10);
                    if (tPTextField3 != null) {
                        i10 = c.b.l2tp_pptp_password_input;
                        TPTextField tPTextField4 = (TPTextField) d.a(view2, i10);
                        if (tPTextField4 != null) {
                            i10 = c.b.l2tp_pptp_s_dns_input;
                            TPTextField tPTextField5 = (TPTextField) d.a(view2, i10);
                            if (tPTextField5 != null) {
                                i10 = c.b.l2tp_pptp_secondary_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                if (tPConstraintCardView2 != null) {
                                    i10 = c.b.l2tp_pptp_secondary_connect_type_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = c.b.l2tp_pptp_secondary_connect_type_item;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView != null) {
                                            i10 = c.b.l2tp_pptp_subnet_mask_input;
                                            TPTextField tPTextField6 = (TPTextField) d.a(view2, i10);
                                            if (tPTextField6 != null) {
                                                i10 = c.b.l2tp_pptp_username_input;
                                                TPTextField tPTextField7 = (TPTextField) d.a(view2, i10);
                                                if (tPTextField7 != null) {
                                                    i10 = c.b.l2tp_pptp_vpn_input;
                                                    TPTextField tPTextField8 = (TPTextField) d.a(view2, i10);
                                                    if (tPTextField8 != null) {
                                                        return new v((LinearLayout) view2, tPConstraintCardView, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5, tPConstraintCardView2, tPConstraintCardView3, tPTwoLineItemView, tPTextField6, tPTextField7, tPTextField8);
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
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_layout_wan_setting_l2tp_pptp, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f33999a;
    }
}
