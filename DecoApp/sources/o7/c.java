package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f33844a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f33845b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33846c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33847d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33848e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f33849f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f33850g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f33851h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f33852i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f33853j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f33854k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f33855l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f33856m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f33857n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Group f33858o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f33859p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPSingleLineItemView f33860q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f33861r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f33862s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f33863t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f33864u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPConstraintCardView f33865v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPSingleLineItemView f33866w;

    private c(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView3) {
        this.f33844a = nestedScrollView;
        this.f33845b = tPTwoLineItemView;
        this.f33846c = tPTwoLineItemView2;
        this.f33847d = textView;
        this.f33848e = tPTwoLineItemView3;
        this.f33849f = tPTwoLineItemView4;
        this.f33850g = tPConstraintCardView;
        this.f33851h = tPSingleLineItemView;
        this.f33852i = tPTwoLineItemView5;
        this.f33853j = tPConstraintCardView2;
        this.f33854k = tPTwoLineItemView6;
        this.f33855l = tPTwoLineItemView7;
        this.f33856m = tPTwoLineItemView8;
        this.f33857n = tPTwoLineItemView9;
        this.f33858o = group;
        this.f33859p = tPTwoLineItemView10;
        this.f33860q = tPSingleLineItemView2;
        this.f33861r = tPConstraintCardView3;
        this.f33862s = imageView;
        this.f33863t = textView2;
        this.f33864u = textView3;
        this.f33865v = tPConstraintCardView4;
        this.f33866w = tPSingleLineItemView3;
    }

    @NonNull
    public static c a(@NonNull View view) {
        View view2 = view;
        int i10 = c.b.advanced_connection_type_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.b.advanced_default_gateway_item;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
            if (tPTwoLineItemView2 != null) {
                i10 = c.b.advanced_ipv4_disable_tip_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.b.advanced_ipv4_first_dns_item;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                    if (tPTwoLineItemView3 != null) {
                        i10 = c.b.advanced_ipv4_ip_item;
                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                        if (tPTwoLineItemView4 != null) {
                            i10 = c.b.advanced_ipv4_ping_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                            if (tPConstraintCardView != null) {
                                i10 = c.b.advanced_ipv4_ping_item;
                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                                if (tPSingleLineItemView != null) {
                                    i10 = c.b.advanced_ipv4_second_dns_item;
                                    TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                    if (tPTwoLineItemView5 != null) {
                                        i10 = c.b.advanced_ipv4_server_detail;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = c.b.advanced_ipv4_subnet_item;
                                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView6 != null) {
                                                i10 = c.b.advanced_ipv4_vpn_dns_item;
                                                TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                                if (tPTwoLineItemView7 != null) {
                                                    i10 = c.b.advanced_ipv4_vpn_ip_item;
                                                    TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView8 != null) {
                                                        i10 = c.b.advanced_ipv4_vpn_sec_conn_item;
                                                        TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) d.a(view2, i10);
                                                        if (tPTwoLineItemView9 != null) {
                                                            i10 = c.b.advanced_ipv4_vpn_server_group;
                                                            Group group = (Group) d.a(view2, i10);
                                                            if (group != null) {
                                                                i10 = c.b.advanced_ipv4_vpn_server_item;
                                                                TPTwoLineItemView tPTwoLineItemView10 = (TPTwoLineItemView) d.a(view2, i10);
                                                                if (tPTwoLineItemView10 != null) {
                                                                    i10 = c.b.advanced_wan_item;
                                                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
                                                                    if (tPSingleLineItemView2 != null) {
                                                                        i10 = c.b.internet_backup_card;
                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                                        if (tPConstraintCardView3 != null) {
                                                                            i10 = c.b.internet_backup_iv;
                                                                            ImageView imageView = (ImageView) d.a(view2, i10);
                                                                            if (imageView != null) {
                                                                                i10 = c.b.internet_backup_tip;
                                                                                TextView textView2 = (TextView) d.a(view2, i10);
                                                                                if (textView2 != null) {
                                                                                    i10 = c.b.internet_backup_title;
                                                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                                                    if (textView3 != null) {
                                                                                        i10 = c.b.internet_setting_cv;
                                                                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                                                                                        if (tPConstraintCardView4 != null) {
                                                                                            i10 = c.b.internet_setting_item;
                                                                                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, i10);
                                                                                            if (tPSingleLineItemView3 != null) {
                                                                                                return new c((NestedScrollView) view2, tPTwoLineItemView, tPTwoLineItemView2, textView, tPTwoLineItemView3, tPTwoLineItemView4, tPConstraintCardView, tPSingleLineItemView, tPTwoLineItemView5, tPConstraintCardView2, tPTwoLineItemView6, tPTwoLineItemView7, tPTwoLineItemView8, tPTwoLineItemView9, group, tPTwoLineItemView10, tPSingleLineItemView2, tPConstraintCardView3, imageView, textView2, textView3, tPConstraintCardView4, tPSingleLineItemView3);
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
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_internet_ipv4_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f33844a;
    }
}
