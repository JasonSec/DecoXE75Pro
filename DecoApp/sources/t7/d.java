package t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f34993a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f34994b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f34995c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f34996d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f34997e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f34998f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f34999g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f35000h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f35001i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f35002j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f35003k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f35004l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f35005m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f35006n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f35007o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f35008p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f35009q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f35010r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPSingleLineItemView f35011s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPSingleLineItemView f35012t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPConstraintCardView f35013u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPSingleLineItemView f35014v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final LinearLayout f35015w;

    private d(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group2, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull LinearLayout linearLayout) {
        this.f34993a = nestedScrollView;
        this.f34994b = tPTwoLineItemView;
        this.f34995c = tPTwoLineItemView2;
        this.f34996d = group;
        this.f34997e = tPTwoLineItemView3;
        this.f34998f = tPTwoLineItemView4;
        this.f34999g = tPTwoLineItemView5;
        this.f35000h = textView;
        this.f35001i = tPConstraintCardView;
        this.f35002j = tPSingleLineItemView;
        this.f35003k = group2;
        this.f35004l = tPTwoLineItemView6;
        this.f35005m = tPConstraintCardView2;
        this.f35006n = tPTwoLineItemView7;
        this.f35007o = tPConstraintCardView3;
        this.f35008p = tPTwoLineItemView8;
        this.f35009q = tPTwoLineItemView9;
        this.f35010r = tPTwoLineItemView10;
        this.f35011s = tPSingleLineItemView2;
        this.f35012t = tPSingleLineItemView3;
        this.f35013u = tPConstraintCardView4;
        this.f35014v = tPSingleLineItemView4;
        this.f35015w = linearLayout;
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
                                i10 = c.a.advanced_ipv6_configure_tip_tv;
                                TextView textView = (TextView) t1.d.a(view2, i10);
                                if (textView != null) {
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
                                                                                    i10 = c.a.internet_setting_cv;
                                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) t1.d.a(view2, i10);
                                                                                    if (tPConstraintCardView4 != null) {
                                                                                        i10 = c.a.internet_setting_item;
                                                                                        TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) t1.d.a(view2, i10);
                                                                                        if (tPSingleLineItemView4 != null) {
                                                                                            i10 = c.a.ipv6_detail_info_ll;
                                                                                            LinearLayout linearLayout = (LinearLayout) t1.d.a(view2, i10);
                                                                                            if (linearLayout != null) {
                                                                                                return new d((NestedScrollView) view2, tPTwoLineItemView, tPTwoLineItemView2, group, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, textView, tPConstraintCardView, tPSingleLineItemView, group2, tPTwoLineItemView6, tPConstraintCardView2, tPTwoLineItemView7, tPConstraintCardView3, tPTwoLineItemView8, tPTwoLineItemView9, tPTwoLineItemView10, tPSingleLineItemView2, tPSingleLineItemView3, tPConstraintCardView4, tPSingleLineItemView4, linearLayout);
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
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_iptv_connection_ipv6, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f34993a;
    }
}
