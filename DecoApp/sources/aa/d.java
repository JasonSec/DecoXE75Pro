package aa;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.voip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f35542a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f35543b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f35544c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f35545d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f35546e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f35547f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f35548g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f35549h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f35550i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f35551j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f35552k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f35553l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f35554m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f35555n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f35556o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f35557p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f35558q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPSingleLineItemView f35559r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPSingleLineItemView f35560s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final LinearLayout f35561t;

    private d(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group2, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull LinearLayout linearLayout) {
        this.f35542a = nestedScrollView;
        this.f35543b = tPTwoLineItemView;
        this.f35544c = tPTwoLineItemView2;
        this.f35545d = group;
        this.f35546e = tPTwoLineItemView3;
        this.f35547f = tPTwoLineItemView4;
        this.f35548g = tPTwoLineItemView5;
        this.f35549h = tPConstraintCardView;
        this.f35550i = tPSingleLineItemView;
        this.f35551j = group2;
        this.f35552k = tPTwoLineItemView6;
        this.f35553l = tPConstraintCardView2;
        this.f35554m = tPTwoLineItemView7;
        this.f35555n = tPConstraintCardView3;
        this.f35556o = tPTwoLineItemView8;
        this.f35557p = tPTwoLineItemView9;
        this.f35558q = tPTwoLineItemView10;
        this.f35559r = tPSingleLineItemView2;
        this.f35560s = tPSingleLineItemView3;
        this.f35561t = linearLayout;
    }

    @NonNull
    public static d a(@NonNull View view) {
        View view2 = view;
        int i10 = c.a.advanced_connection_type_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) t1.d.a(view2, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.a.advanced_ipv6_6to4_gateway_item;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) t1.d.a(view2, i10);
            if (tPTwoLineItemView2 != null) {
                i10 = c.a.advanced_ipv6_6to4_info_group;
                Group group = (Group) t1.d.a(view2, i10);
                if (group != null) {
                    i10 = c.a.advanced_ipv6_6to4_ip_item;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) t1.d.a(view2, i10);
                    if (tPTwoLineItemView3 != null) {
                        i10 = c.a.advanced_ipv6_6to4_mask_item;
                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) t1.d.a(view2, i10);
                        if (tPTwoLineItemView4 != null) {
                            i10 = c.a.advanced_ipv6_6to4_tunnel_item;
                            TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) t1.d.a(view2, i10);
                            if (tPTwoLineItemView5 != null) {
                                i10 = c.a.advanced_ipv6_enable_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) t1.d.a(view2, i10);
                                if (tPConstraintCardView != null) {
                                    i10 = c.a.advanced_ipv6_enable_item;
                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) t1.d.a(view2, i10);
                                    if (tPSingleLineItemView != null) {
                                        i10 = c.a.advanced_ipv6_ip_info_group;
                                        Group group2 = (Group) t1.d.a(view2, i10);
                                        if (group2 != null) {
                                            i10 = c.a.advanced_ipv6_lan_address_prefix_item;
                                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) t1.d.a(view2, i10);
                                            if (tPTwoLineItemView6 != null) {
                                                i10 = c.a.advanced_ipv6_lan_detail;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) t1.d.a(view2, i10);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = c.a.advanced_ipv6_lan_ip_item;
                                                    TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) t1.d.a(view2, i10);
                                                    if (tPTwoLineItemView7 != null) {
                                                        i10 = c.a.advanced_ipv6_wan_detail;
                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) t1.d.a(view2, i10);
                                                        if (tPConstraintCardView3 != null) {
                                                            i10 = c.a.advanced_ipv6_wan_first_dns_item;
                                                            TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) t1.d.a(view2, i10);
                                                            if (tPTwoLineItemView8 != null) {
                                                                i10 = c.a.advanced_ipv6_wan_ip_item;
                                                                TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) t1.d.a(view2, i10);
                                                                if (tPTwoLineItemView9 != null) {
                                                                    i10 = c.a.advanced_ipv6_wan_second_dns_item;
                                                                    TPTwoLineItemView tPTwoLineItemView10 = (TPTwoLineItemView) t1.d.a(view2, i10);
                                                                    if (tPTwoLineItemView10 != null) {
                                                                        i10 = c.a.advanced_lan_item;
                                                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) t1.d.a(view2, i10);
                                                                        if (tPSingleLineItemView2 != null) {
                                                                            i10 = c.a.advanced_wan_item;
                                                                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) t1.d.a(view2, i10);
                                                                            if (tPSingleLineItemView3 != null) {
                                                                                i10 = c.a.ipv6_detail_info_ll;
                                                                                LinearLayout linearLayout = (LinearLayout) t1.d.a(view2, i10);
                                                                                if (linearLayout != null) {
                                                                                    return new d((NestedScrollView) view2, tPTwoLineItemView, tPTwoLineItemView2, group, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPConstraintCardView, tPSingleLineItemView, group2, tPTwoLineItemView6, tPConstraintCardView2, tPTwoLineItemView7, tPConstraintCardView3, tPTwoLineItemView8, tPTwoLineItemView9, tPTwoLineItemView10, tPSingleLineItemView2, tPSingleLineItemView3, linearLayout);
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
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_voip_connection_ipv6, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f35542a;
    }
}
