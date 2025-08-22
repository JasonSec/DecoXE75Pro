package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85108a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85109b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85110c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f85111d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f85112e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f85113f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f85114g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85115h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f85116i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPIndicatorTextField f85117j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f85118k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f85119l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextField f85120m;

    private rt(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Button button, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPIndicatorTextField tPIndicatorTextField, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTextField tPTextField4) {
        this.f85108a = nestedScrollView;
        this.f85109b = tPConstraintCardView;
        this.f85110c = tPConstraintCardView2;
        this.f85111d = button;
        this.f85112e = tPTextField;
        this.f85113f = tPTextField2;
        this.f85114g = tPTextField3;
        this.f85115h = tPConstraintCardView3;
        this.f85116i = tPSingleLineItemView;
        this.f85117j = tPIndicatorTextField;
        this.f85118k = tPConstraintCardView4;
        this.f85119l = tPSingleLineItemView2;
        this.f85120m = tPTextField4;
    }

    @NonNull
    public static rt a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.account_config_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.account_config_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.account_info_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.account_info_card);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.account_list_delete_btn;
                Button button = (Button) d.a(view2, R.id.account_list_delete_btn);
                if (button != null) {
                    i10 = R.id.address_tf;
                    TPTextField tPTextField = (TPTextField) d.a(view2, R.id.address_tf);
                    if (tPTextField != null) {
                        i10 = R.id.allowed_ips_client_tf;
                        TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.allowed_ips_client_tf);
                        if (tPTextField2 != null) {
                            i10 = R.id.allowed_ips_server_tf;
                            TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.allowed_ips_server_tf);
                            if (tPTextField3 != null) {
                                i10 = R.id.function_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.function_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.function_renew;
                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.function_renew);
                                    if (tPSingleLineItemView != null) {
                                        i10 = R.id.password_tf;
                                        TPIndicatorTextField tPIndicatorTextField = (TPIndicatorTextField) d.a(view2, R.id.password_tf);
                                        if (tPIndicatorTextField != null) {
                                            i10 = R.id.pre_shared_key_card;
                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.pre_shared_key_card);
                                            if (tPConstraintCardView4 != null) {
                                                i10 = R.id.pre_shared_key_card_sw;
                                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.pre_shared_key_card_sw);
                                                if (tPSingleLineItemView2 != null) {
                                                    i10 = R.id.username_tf;
                                                    TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.username_tf);
                                                    if (tPTextField4 != null) {
                                                        return new rt((NestedScrollView) view2, tPConstraintCardView, tPConstraintCardView2, button, tPTextField, tPTextField2, tPTextField3, tPConstraintCardView3, tPSingleLineItemView, tPIndicatorTextField, tPConstraintCardView4, tPSingleLineItemView2, tPTextField4);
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
    public static rt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_server_account_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85108a;
    }
}
