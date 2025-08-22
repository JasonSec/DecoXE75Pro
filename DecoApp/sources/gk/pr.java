package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84513a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84514b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84515c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84516d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f84517e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f84518f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f84519g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f84520h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f84521i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f84522j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f84523k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f84524l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84525m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPSingleLineItemView f84526n;

    private pr(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTextField tPTextField, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView3) {
        this.f84513a = nestedScrollView;
        this.f84514b = tPConstraintCardView;
        this.f84515c = textView;
        this.f84516d = tPTwoLineItemView;
        this.f84517e = tPSingleLineItemView;
        this.f84518f = tPSingleLineItemView2;
        this.f84519g = tPConstraintCardView2;
        this.f84520h = tPConstraintCardView3;
        this.f84521i = tPTwoLineItemView2;
        this.f84522j = button;
        this.f84523k = tPConstraintCardView4;
        this.f84524l = tPTextField;
        this.f84525m = textView2;
        this.f84526n = tPSingleLineItemView3;
    }

    @NonNull
    public static pr a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.pptp_account_list_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.pptp_account_list_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.pptp_account_list_tv;
            TextView textView = (TextView) d.a(view2, R.id.pptp_account_list_tv);
            if (textView != null) {
                i10 = R.id.pptp_account_list_tw;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.pptp_account_list_tw);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.pptp_allow_bios_sw;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.pptp_allow_bios_sw);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.pptp_allow_unencrypted_sw;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.pptp_allow_unencrypted_sw);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.pptp_vpn_server_allow_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.pptp_vpn_server_allow_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.pptp_vpn_server_client_ip_address_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.pptp_vpn_server_client_ip_address_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.pptp_vpn_server_client_ip_address_tw;
                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.pptp_vpn_server_client_ip_address_tw);
                                    if (tPTwoLineItemView2 != null) {
                                        i10 = R.id.pptp_vpn_server_delete_btn;
                                        Button button = (Button) d.a(view2, R.id.pptp_vpn_server_delete_btn);
                                        if (button != null) {
                                            i10 = R.id.pptp_vpn_server_description_card;
                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.pptp_vpn_server_description_card);
                                            if (tPConstraintCardView4 != null) {
                                                i10 = R.id.pptp_vpn_server_description_tf;
                                                TPTextField tPTextField = (TPTextField) d.a(view2, R.id.pptp_vpn_server_description_tf);
                                                if (tPTextField != null) {
                                                    i10 = R.id.pptp_vpn_server_tv;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.pptp_vpn_server_tv);
                                                    if (textView2 != null) {
                                                        i10 = R.id.vpn_server_pptp_enable_sw;
                                                        TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.vpn_server_pptp_enable_sw);
                                                        if (tPSingleLineItemView3 != null) {
                                                            return new pr((NestedScrollView) view2, tPConstraintCardView, textView, tPTwoLineItemView, tPSingleLineItemView, tPSingleLineItemView2, tPConstraintCardView2, tPConstraintCardView3, tPTwoLineItemView2, button, tPConstraintCardView4, tPTextField, textView2, tPSingleLineItemView3);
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
    public static pr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_pptp_vpn_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84513a;
    }
}
