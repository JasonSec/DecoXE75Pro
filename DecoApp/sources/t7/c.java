package t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f34967a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f34968b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f34969c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f34970d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f34971e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f34972f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f34973g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f34974h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f34975i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f34976j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f34977k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f34978l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f34979m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f34980n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f34981o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f34982p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Group f34983q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f34984r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f34985s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f34986t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final Group f34987u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPTwoLineItemView f34988v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTwoLineItemView f34989w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPSingleLineItemView f34990x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPConstraintCardView f34991y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPSingleLineItemView f34992z;

    private c(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull Group group, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull Group group2, @NonNull TPTwoLineItemView tPTwoLineItemView11, @NonNull TPTwoLineItemView tPTwoLineItemView12, @NonNull TPTwoLineItemView tPTwoLineItemView13, @NonNull Group group3, @NonNull TPTwoLineItemView tPTwoLineItemView14, @NonNull TPTwoLineItemView tPTwoLineItemView15, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView3) {
        this.f34967a = nestedScrollView;
        this.f34968b = tPTwoLineItemView;
        this.f34969c = tPTwoLineItemView2;
        this.f34970d = tPTwoLineItemView3;
        this.f34971e = group;
        this.f34972f = textView;
        this.f34973g = tPTwoLineItemView4;
        this.f34974h = tPTwoLineItemView5;
        this.f34975i = tPConstraintCardView;
        this.f34976j = tPSingleLineItemView;
        this.f34977k = tPTwoLineItemView6;
        this.f34978l = tPConstraintCardView2;
        this.f34979m = tPTwoLineItemView7;
        this.f34980n = tPTwoLineItemView8;
        this.f34981o = tPTwoLineItemView9;
        this.f34982p = tPTwoLineItemView10;
        this.f34983q = group2;
        this.f34984r = tPTwoLineItemView11;
        this.f34985s = tPTwoLineItemView12;
        this.f34986t = tPTwoLineItemView13;
        this.f34987u = group3;
        this.f34988v = tPTwoLineItemView14;
        this.f34989w = tPTwoLineItemView15;
        this.f34990x = tPSingleLineItemView2;
        this.f34991y = tPConstraintCardView3;
        this.f34992z = tPSingleLineItemView3;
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
                i10 = c.a.advanced_dhcp_opt_60_item;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView3 != null) {
                    i10 = c.a.advanced_internet_group;
                    Group group = (Group) d.a(view2, i10);
                    if (group != null) {
                        i10 = c.a.advanced_ipv4_disable_tip_tv;
                        TextView textView = (TextView) d.a(view2, i10);
                        if (textView != null) {
                            i10 = c.a.advanced_ipv4_first_dns_item;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView4 != null) {
                                i10 = c.a.advanced_ipv4_ip_item;
                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView5 != null) {
                                    i10 = c.a.advanced_ipv4_ping_card;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView != null) {
                                        i10 = c.a.advanced_ipv4_ping_item;
                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                                        if (tPSingleLineItemView != null) {
                                            i10 = c.a.advanced_ipv4_second_dns_item;
                                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView6 != null) {
                                                i10 = c.a.advanced_ipv4_server_detail;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = c.a.advanced_ipv4_subnet_item;
                                                    TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView7 != null) {
                                                        i10 = c.a.advanced_ipv4_vpn_dns_item;
                                                        TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) d.a(view2, i10);
                                                        if (tPTwoLineItemView8 != null) {
                                                            i10 = c.a.advanced_ipv4_vpn_ip_item;
                                                            TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) d.a(view2, i10);
                                                            if (tPTwoLineItemView9 != null) {
                                                                i10 = c.a.advanced_ipv4_vpn_sec_conn_item;
                                                                TPTwoLineItemView tPTwoLineItemView10 = (TPTwoLineItemView) d.a(view2, i10);
                                                                if (tPTwoLineItemView10 != null) {
                                                                    i10 = c.a.advanced_ipv4_vpn_server_group;
                                                                    Group group2 = (Group) d.a(view2, i10);
                                                                    if (group2 != null) {
                                                                        i10 = c.a.advanced_ipv4_vpn_server_item;
                                                                        TPTwoLineItemView tPTwoLineItemView11 = (TPTwoLineItemView) d.a(view2, i10);
                                                                        if (tPTwoLineItemView11 != null) {
                                                                            i10 = c.a.advanced_lan_port_item;
                                                                            TPTwoLineItemView tPTwoLineItemView12 = (TPTwoLineItemView) d.a(view2, i10);
                                                                            if (tPTwoLineItemView12 != null) {
                                                                                i10 = c.a.advanced_profile_name_item;
                                                                                TPTwoLineItemView tPTwoLineItemView13 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                if (tPTwoLineItemView13 != null) {
                                                                                    i10 = c.a.advanced_vlan_group;
                                                                                    Group group3 = (Group) d.a(view2, i10);
                                                                                    if (group3 != null) {
                                                                                        i10 = c.a.advanced_vlan_id_item;
                                                                                        TPTwoLineItemView tPTwoLineItemView14 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                        if (tPTwoLineItemView14 != null) {
                                                                                            i10 = c.a.advanced_vlan_priority_item;
                                                                                            TPTwoLineItemView tPTwoLineItemView15 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                            if (tPTwoLineItemView15 != null) {
                                                                                                i10 = c.a.advanced_wan_item;
                                                                                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
                                                                                                if (tPSingleLineItemView2 != null) {
                                                                                                    i10 = c.a.internet_setting_cv;
                                                                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                                                                    if (tPConstraintCardView3 != null) {
                                                                                                        i10 = c.a.internet_setting_item;
                                                                                                        TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, i10);
                                                                                                        if (tPSingleLineItemView3 != null) {
                                                                                                            return new c((NestedScrollView) view2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, group, textView, tPTwoLineItemView4, tPTwoLineItemView5, tPConstraintCardView, tPSingleLineItemView, tPTwoLineItemView6, tPConstraintCardView2, tPTwoLineItemView7, tPTwoLineItemView8, tPTwoLineItemView9, tPTwoLineItemView10, group2, tPTwoLineItemView11, tPTwoLineItemView12, tPTwoLineItemView13, group3, tPTwoLineItemView14, tPTwoLineItemView15, tPSingleLineItemView2, tPConstraintCardView3, tPSingleLineItemView3);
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
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_iptv_connection_ipv4, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f34967a;
    }
}
