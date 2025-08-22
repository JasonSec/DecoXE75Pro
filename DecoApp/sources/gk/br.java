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

public final class br implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80821a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f80822b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80823c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f80824d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f80825e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f80826f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f80827g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f80828h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f80829i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f80830j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f80831k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f80832l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f80833m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPSingleLineItemView f80834n;

    private br(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTextField tPTextField4, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f80821a = nestedScrollView;
        this.f80822b = tPTwoLineItemView;
        this.f80823c = tPConstraintCardView;
        this.f80824d = button;
        this.f80825e = tPConstraintCardView2;
        this.f80826f = tPTextField;
        this.f80827g = tPConstraintCardView3;
        this.f80828h = tPSingleLineItemView;
        this.f80829i = tPTextField2;
        this.f80830j = tPTextField3;
        this.f80831k = tPTwoLineItemView2;
        this.f80832l = tPTextField4;
        this.f80833m = textView;
        this.f80834n = tPSingleLineItemView2;
    }

    @NonNull
    public static br a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.open_vpn_server_client_access_tw;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.open_vpn_server_client_access_tw);
        if (tPTwoLineItemView != null) {
            i10 = R.id.open_vpn_server_config_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.open_vpn_server_config_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.open_vpn_server_delete_btn;
                Button button = (Button) d.a(view2, R.id.open_vpn_server_delete_btn);
                if (button != null) {
                    i10 = R.id.open_vpn_server_description_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.open_vpn_server_description_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.open_vpn_server_description_tf;
                        TPTextField tPTextField = (TPTextField) d.a(view2, R.id.open_vpn_server_description_tf);
                        if (tPTextField != null) {
                            i10 = R.id.open_vpn_server_export_card;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.open_vpn_server_export_card);
                            if (tPConstraintCardView3 != null) {
                                i10 = R.id.open_vpn_server_export_sw;
                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.open_vpn_server_export_sw);
                                if (tPSingleLineItemView != null) {
                                    i10 = R.id.open_vpn_server_netmask_tf;
                                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.open_vpn_server_netmask_tf);
                                    if (tPTextField2 != null) {
                                        i10 = R.id.open_vpn_server_port_tf;
                                        TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.open_vpn_server_port_tf);
                                        if (tPTextField3 != null) {
                                            i10 = R.id.open_vpn_server_service_type_tw;
                                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.open_vpn_server_service_type_tw);
                                            if (tPTwoLineItemView2 != null) {
                                                i10 = R.id.open_vpn_server_subnet_tf;
                                                TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.open_vpn_server_subnet_tf);
                                                if (tPTextField4 != null) {
                                                    i10 = R.id.open_vpn_server_tv;
                                                    TextView textView = (TextView) d.a(view2, R.id.open_vpn_server_tv);
                                                    if (textView != null) {
                                                        i10 = R.id.vpn_server_open_enable_sw;
                                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.vpn_server_open_enable_sw);
                                                        if (tPSingleLineItemView2 != null) {
                                                            return new br((NestedScrollView) view2, tPTwoLineItemView, tPConstraintCardView, button, tPConstraintCardView2, tPTextField, tPConstraintCardView3, tPSingleLineItemView, tPTextField2, tPTextField3, tPTwoLineItemView2, tPTextField4, textView, tPSingleLineItemView2);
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
    public static br c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static br d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_open_vpn_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80821a;
    }
}
