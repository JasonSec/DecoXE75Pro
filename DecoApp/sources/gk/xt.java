package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86517a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86518b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86519c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f86520d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f86521e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f86522f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f86523g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f86524h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f86525i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f86526j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f86527k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f86528l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f86529m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f86530n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f86531o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f86532p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f86533q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f86534r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f86535s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ConstraintLayout f86536t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPSingleLineItemView f86537u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPConstraintCardView f86538v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTextField f86539w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPTextField f86540x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPSingleLineItemView f86541y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPSingleLineItemView f86542z;

    private xt(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTextField tPTextField4, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView7, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView8, @NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView9, @NonNull TPTextField tPTextField5, @NonNull TPTextField tPTextField6, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4) {
        this.f86517a = nestedScrollView;
        this.f86518b = tPTwoLineItemView;
        this.f86519c = tPConstraintCardView;
        this.f86520d = tPSingleLineItemView;
        this.f86521e = tPTextField;
        this.f86522f = group;
        this.f86523g = tPConstraintCardView2;
        this.f86524h = tPTextField2;
        this.f86525i = tPConstraintCardView3;
        this.f86526j = tPTextField3;
        this.f86527k = tPConstraintCardView4;
        this.f86528l = tPTextField4;
        this.f86529m = tPConstraintCardView5;
        this.f86530n = tPTwoLineItemView2;
        this.f86531o = tPConstraintCardView6;
        this.f86532p = tPTwoLineItemView3;
        this.f86533q = tPConstraintCardView7;
        this.f86534r = tPTwoLineItemView4;
        this.f86535s = tPConstraintCardView8;
        this.f86536t = constraintLayout;
        this.f86537u = tPSingleLineItemView2;
        this.f86538v = tPConstraintCardView9;
        this.f86539w = tPTextField5;
        this.f86540x = tPTextField6;
        this.f86541y = tPSingleLineItemView3;
        this.f86542z = tPSingleLineItemView4;
    }

    @NonNull
    public static xt a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.get_ipv6_address_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.get_ipv6_address_item);
        if (tPTwoLineItemView != null) {
            i10 = R.id.ipv6_6rd_auto_config_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.ipv6_6rd_auto_config_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.ipv6_6rd_auto_config_item;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.ipv6_6rd_auto_config_item);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.ipv6_6rd_ipv4_mask_length_input;
                    TPTextField tPTextField = (TPTextField) d.a(view2, R.id.ipv6_6rd_ipv4_mask_length_input);
                    if (tPTextField != null) {
                        i10 = R.id.ipv6_6rd_manual_group;
                        Group group = (Group) d.a(view2, R.id.ipv6_6rd_manual_group);
                        if (group != null) {
                            i10 = R.id.ipv6_6rd_prefix_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.ipv6_6rd_prefix_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.ipv6_6rd_prefix_input;
                                TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.ipv6_6rd_prefix_input);
                                if (tPTextField2 != null) {
                                    i10 = R.id.ipv6_6rd_prefix_length_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.ipv6_6rd_prefix_length_card);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.ipv6_6rd_prefix_length_input;
                                        TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.ipv6_6rd_prefix_length_input);
                                        if (tPTextField3 != null) {
                                            i10 = R.id.ipv6_6rd_relay_ipv4_card;
                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.ipv6_6rd_relay_ipv4_card);
                                            if (tPConstraintCardView4 != null) {
                                                i10 = R.id.ipv6_6rd_relay_ipv4_input;
                                                TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.ipv6_6rd_relay_ipv4_input);
                                                if (tPTextField4 != null) {
                                                    i10 = R.id.ipv6_address_card;
                                                    TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.ipv6_address_card);
                                                    if (tPConstraintCardView5 != null) {
                                                        i10 = R.id.ipv6_assigned_type_item;
                                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.ipv6_assigned_type_item);
                                                        if (tPTwoLineItemView2 != null) {
                                                            i10 = R.id.ipv6_connection_type_card;
                                                            TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, R.id.ipv6_connection_type_card);
                                                            if (tPConstraintCardView6 != null) {
                                                                i10 = R.id.ipv6_connection_type_item;
                                                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.ipv6_connection_type_item);
                                                                if (tPTwoLineItemView3 != null) {
                                                                    i10 = R.id.ipv6_dns_address_card;
                                                                    TPConstraintCardView tPConstraintCardView7 = (TPConstraintCardView) d.a(view2, R.id.ipv6_dns_address_card);
                                                                    if (tPConstraintCardView7 != null) {
                                                                        i10 = R.id.ipv6_dns_address_item;
                                                                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.ipv6_dns_address_item);
                                                                        if (tPTwoLineItemView4 != null) {
                                                                            i10 = R.id.ipv6_enable_card;
                                                                            TPConstraintCardView tPConstraintCardView8 = (TPConstraintCardView) d.a(view2, R.id.ipv6_enable_card);
                                                                            if (tPConstraintCardView8 != null) {
                                                                                i10 = R.id.ipv6_enable_cl;
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.ipv6_enable_cl);
                                                                                if (constraintLayout != null) {
                                                                                    i10 = R.id.ipv6_enable_item;
                                                                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.ipv6_enable_item);
                                                                                    if (tPSingleLineItemView2 != null) {
                                                                                        i10 = R.id.ipv6_pppoe_account_card;
                                                                                        TPConstraintCardView tPConstraintCardView9 = (TPConstraintCardView) d.a(view2, R.id.ipv6_pppoe_account_card);
                                                                                        if (tPConstraintCardView9 != null) {
                                                                                            i10 = R.id.ipv6_pppoe_password_input;
                                                                                            TPTextField tPTextField5 = (TPTextField) d.a(view2, R.id.ipv6_pppoe_password_input);
                                                                                            if (tPTextField5 != null) {
                                                                                                i10 = R.id.ipv6_pppoe_username_input;
                                                                                                TPTextField tPTextField6 = (TPTextField) d.a(view2, R.id.ipv6_pppoe_username_input);
                                                                                                if (tPTextField6 != null) {
                                                                                                    i10 = R.id.ipv6_share_ipv4_session_item;
                                                                                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.ipv6_share_ipv4_session_item);
                                                                                                    if (tPSingleLineItemView3 != null) {
                                                                                                        i10 = R.id.prefix_delegation_item;
                                                                                                        TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.prefix_delegation_item);
                                                                                                        if (tPSingleLineItemView4 != null) {
                                                                                                            return new xt((NestedScrollView) view2, tPTwoLineItemView, tPConstraintCardView, tPSingleLineItemView, tPTextField, group, tPConstraintCardView2, tPTextField2, tPConstraintCardView3, tPTextField3, tPConstraintCardView4, tPTextField4, tPConstraintCardView5, tPTwoLineItemView2, tPConstraintCardView6, tPTwoLineItemView3, tPConstraintCardView7, tPTwoLineItemView4, tPConstraintCardView8, constraintLayout, tPSingleLineItemView2, tPConstraintCardView9, tPTextField5, tPTextField6, tPSingleLineItemView3, tPSingleLineItemView4);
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
    public static xt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wan_ipv6_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86517a;
    }
}
