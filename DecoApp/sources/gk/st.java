package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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

public final class st implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85350a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85351b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85352c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f85353d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f85354e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85355f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f85356g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f85357h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f85358i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f85359j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f85360k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f85361l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f85362m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextField f85363n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f85364o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextField f85365p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTextField f85366q;

    private st(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4) {
        this.f85350a = nestedScrollView;
        this.f85351b = tPConstraintCardView;
        this.f85352c = tPSingleLineItemView;
        this.f85353d = constraintLayout;
        this.f85354e = button;
        this.f85355f = tPTwoLineItemView;
        this.f85356g = tPTwoLineItemView2;
        this.f85357h = tPTwoLineItemView3;
        this.f85358i = tPConstraintCardView2;
        this.f85359j = tPConstraintCardView3;
        this.f85360k = tPTextField;
        this.f85361l = tPConstraintCardView4;
        this.f85362m = tPConstraintCardView5;
        this.f85363n = tPTextField2;
        this.f85364o = tPConstraintCardView6;
        this.f85365p = tPTextField3;
        this.f85366q = tPTextField4;
    }

    @NonNull
    public static st a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.config_file_content_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.config_file_content_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.config_file_content_sw;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.config_file_content_sw);
            if (tPSingleLineItemView != null) {
                i10 = R.id.detail_config;
                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.detail_config);
                if (constraintLayout != null) {
                    i10 = R.id.edit_server_delete_btn;
                    Button button = (Button) d.a(view2, R.id.edit_server_delete_btn);
                    if (button != null) {
                        i10 = R.id.l2tp_psk_tw;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.l2tp_psk_tw);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.open_config_file_tw;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.open_config_file_tw);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.pptp_encryption_tw;
                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.pptp_encryption_tw);
                                if (tPTwoLineItemView3 != null) {
                                    i10 = R.id.server_account_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.server_account_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.server_description_card;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.server_description_card);
                                        if (tPConstraintCardView3 != null) {
                                            i10 = R.id.server_description_tf;
                                            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.server_description_tf);
                                            if (tPTextField != null) {
                                                i10 = R.id.server_l2tp_card;
                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.server_l2tp_card);
                                                if (tPConstraintCardView4 != null) {
                                                    i10 = R.id.server_open_card;
                                                    TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.server_open_card);
                                                    if (tPConstraintCardView5 != null) {
                                                        i10 = R.id.server_password_tf;
                                                        TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.server_password_tf);
                                                        if (tPTextField2 != null) {
                                                            i10 = R.id.server_pptp_card;
                                                            TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, R.id.server_pptp_card);
                                                            if (tPConstraintCardView6 != null) {
                                                                i10 = R.id.server_username_tf;
                                                                TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.server_username_tf);
                                                                if (tPTextField3 != null) {
                                                                    i10 = R.id.server_vpn_server_tf;
                                                                    TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.server_vpn_server_tf);
                                                                    if (tPTextField4 != null) {
                                                                        return new st((NestedScrollView) view2, tPConstraintCardView, tPSingleLineItemView, constraintLayout, button, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView2, tPConstraintCardView3, tPTextField, tPConstraintCardView4, tPConstraintCardView5, tPTextField2, tPConstraintCardView6, tPTextField3, tPTextField4);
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
    public static st c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static st d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85350a;
    }
}
