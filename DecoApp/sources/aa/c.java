package aa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.voip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f35526a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f35527b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f35528c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f35529d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f35530e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f35531f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f35532g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f35533h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f35534i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f35535j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35536k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f35537l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f35538m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f35539n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f35540o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPSingleLineItemView f35541p;

    private c(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f35526a = nestedScrollView;
        this.f35527b = tPTwoLineItemView;
        this.f35528c = tPTwoLineItemView2;
        this.f35529d = tPTwoLineItemView3;
        this.f35530e = tPTwoLineItemView4;
        this.f35531f = tPConstraintCardView;
        this.f35532g = tPSingleLineItemView;
        this.f35533h = tPTwoLineItemView5;
        this.f35534i = tPConstraintCardView2;
        this.f35535j = tPTwoLineItemView6;
        this.f35536k = tPTwoLineItemView7;
        this.f35537l = tPTwoLineItemView8;
        this.f35538m = tPTwoLineItemView9;
        this.f35539n = group;
        this.f35540o = tPTwoLineItemView10;
        this.f35541p = tPSingleLineItemView2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        View view2 = view;
        int i10 = c.a.advanced_connection_type_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.a.advanced_default_gateway_item;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
            if (tPTwoLineItemView2 != null) {
                i10 = c.a.advanced_ipv4_first_dns_item;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView3 != null) {
                    i10 = c.a.advanced_ipv4_ip_item;
                    TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                    if (tPTwoLineItemView4 != null) {
                        i10 = c.a.advanced_ipv4_ping_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.a.advanced_ipv4_ping_item;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                            if (tPSingleLineItemView != null) {
                                i10 = c.a.advanced_ipv4_second_dns_item;
                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView5 != null) {
                                    i10 = c.a.advanced_ipv4_server_detail;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = c.a.advanced_ipv4_subnet_item;
                                        TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView6 != null) {
                                            i10 = c.a.advanced_ipv4_vpn_dns_item;
                                            TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView7 != null) {
                                                i10 = c.a.advanced_ipv4_vpn_ip_item;
                                                TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) d.a(view2, i10);
                                                if (tPTwoLineItemView8 != null) {
                                                    i10 = c.a.advanced_ipv4_vpn_sec_conn_item;
                                                    TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView9 != null) {
                                                        i10 = c.a.advanced_ipv4_vpn_server_group;
                                                        Group group = (Group) d.a(view2, i10);
                                                        if (group != null) {
                                                            i10 = c.a.advanced_ipv4_vpn_server_item;
                                                            TPTwoLineItemView tPTwoLineItemView10 = (TPTwoLineItemView) d.a(view2, i10);
                                                            if (tPTwoLineItemView10 != null) {
                                                                i10 = c.a.advanced_wan_item;
                                                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
                                                                if (tPSingleLineItemView2 != null) {
                                                                    return new c((NestedScrollView) view2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPConstraintCardView, tPSingleLineItemView, tPTwoLineItemView5, tPConstraintCardView2, tPTwoLineItemView6, tPTwoLineItemView7, tPTwoLineItemView8, tPTwoLineItemView9, group, tPTwoLineItemView10, tPSingleLineItemView2);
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
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_voip_connection_ipv4, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f35526a;
    }
}
