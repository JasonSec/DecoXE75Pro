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

public final class lp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83562a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83563b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83564c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f83565d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f83566e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f83567f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f83568g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f83569h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f83570i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f83571j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f83572k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f83573l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83574m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPSingleLineItemView f83575n;

    private lp(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f83562a = nestedScrollView;
        this.f83563b = tPConstraintCardView;
        this.f83564c = textView;
        this.f83565d = tPTwoLineItemView;
        this.f83566e = tPConstraintCardView2;
        this.f83567f = tPTwoLineItemView2;
        this.f83568g = button;
        this.f83569h = tPConstraintCardView3;
        this.f83570i = tPTextField;
        this.f83571j = tPTwoLineItemView3;
        this.f83572k = tPConstraintCardView4;
        this.f83573l = tPTwoLineItemView4;
        this.f83574m = textView2;
        this.f83575n = tPSingleLineItemView;
    }

    @NonNull
    public static lp a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.l2tp_account_list_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.l2tp_account_list_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.l2tp_account_list_tv;
            TextView textView = (TextView) d.a(view2, R.id.l2tp_account_list_tv);
            if (textView != null) {
                i10 = R.id.l2tp_account_list_tw;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.l2tp_account_list_tw);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.l2tp_vpn_server_client_ip_address_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.l2tp_vpn_server_client_ip_address_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.l2tp_vpn_server_client_ip_address_tw;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.l2tp_vpn_server_client_ip_address_tw);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.l2tp_vpn_server_delete_btn;
                            Button button = (Button) d.a(view2, R.id.l2tp_vpn_server_delete_btn);
                            if (button != null) {
                                i10 = R.id.l2tp_vpn_server_description_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.l2tp_vpn_server_description_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.l2tp_vpn_server_description_tf;
                                    TPTextField tPTextField = (TPTextField) d.a(view2, R.id.l2tp_vpn_server_description_tf);
                                    if (tPTextField != null) {
                                        i10 = R.id.l2tp_vpn_server_encryption_tw;
                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.l2tp_vpn_server_encryption_tw);
                                        if (tPTwoLineItemView3 != null) {
                                            i10 = R.id.l2tp_vpn_server_ipsec_card;
                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.l2tp_vpn_server_ipsec_card);
                                            if (tPConstraintCardView4 != null) {
                                                i10 = R.id.l2tp_vpn_server_key_tw;
                                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.l2tp_vpn_server_key_tw);
                                                if (tPTwoLineItemView4 != null) {
                                                    i10 = R.id.l2tp_vpn_server_tv;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.l2tp_vpn_server_tv);
                                                    if (textView2 != null) {
                                                        i10 = R.id.vpn_server_l2tp_enable_sw;
                                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.vpn_server_l2tp_enable_sw);
                                                        if (tPSingleLineItemView != null) {
                                                            return new lp((NestedScrollView) view2, tPConstraintCardView, textView, tPTwoLineItemView, tPConstraintCardView2, tPTwoLineItemView2, button, tPConstraintCardView3, tPTextField, tPTwoLineItemView3, tPConstraintCardView4, tPTwoLineItemView4, textView2, tPSingleLineItemView);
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
    public static lp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_l2tp_vpn_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83562a;
    }
}
