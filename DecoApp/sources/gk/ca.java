package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ca implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80975a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f80976b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80977c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f80978d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final sl f80979e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f80980f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f80981g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final rl f80982h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f80983i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f80984j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f80985k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f80986l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final tl f80987m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f80988n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f80989o;

    private ca(@NonNull NestedScrollView nestedScrollView, @NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull sl slVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull rl rlVar, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull tl tlVar, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTwoLineItemView tPTwoLineItemView5) {
        this.f80975a = nestedScrollView;
        this.f80976b = linearLayout;
        this.f80977c = tPConstraintCardView;
        this.f80978d = tPTwoLineItemView;
        this.f80979e = slVar;
        this.f80980f = tPConstraintCardView2;
        this.f80981g = tPTwoLineItemView2;
        this.f80982h = rlVar;
        this.f80983i = tPConstraintCardView3;
        this.f80984j = tPTwoLineItemView3;
        this.f80985k = tPConstraintCardView4;
        this.f80986l = tPTwoLineItemView4;
        this.f80987m = tlVar;
        this.f80988n = tPConstraintCardView5;
        this.f80989o = tPTwoLineItemView5;
    }

    @NonNull
    public static ca a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.advanced_ipv6_detail;
        LinearLayout linearLayout = (LinearLayout) d.a(view2, R.id.advanced_ipv6_detail);
        if (linearLayout != null) {
            i10 = R.id.advanced_ipv6_enable_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.advanced_ipv6_enable_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.advanced_ipv6_enable_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.advanced_ipv6_enable_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.dynamic_ip_layout;
                    View a10 = d.a(view2, R.id.dynamic_ip_layout);
                    if (a10 != null) {
                        sl a11 = sl.a(a10);
                        i10 = R.id.internet_connection_type_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.internet_connection_type_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.internet_connection_type_item;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.internet_connection_type_item);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.ipv6_6rd_layout;
                                View a12 = d.a(view2, R.id.ipv6_6rd_layout);
                                if (a12 != null) {
                                    rl a13 = rl.a(a12);
                                    i10 = R.id.ipv6_assigned_type_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.ipv6_assigned_type_card);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.ipv6_assigned_type_item;
                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.ipv6_assigned_type_item);
                                        if (tPTwoLineItemView3 != null) {
                                            i10 = R.id.ipv6_dns_address_card;
                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.ipv6_dns_address_card);
                                            if (tPConstraintCardView4 != null) {
                                                i10 = R.id.ipv6_dns_address_item;
                                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.ipv6_dns_address_item);
                                                if (tPTwoLineItemView4 != null) {
                                                    i10 = R.id.pppoe_layout;
                                                    View a14 = d.a(view2, R.id.pppoe_layout);
                                                    if (a14 != null) {
                                                        tl a15 = tl.a(a14);
                                                        i10 = R.id.vlan_cv;
                                                        TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.vlan_cv);
                                                        if (tPConstraintCardView5 != null) {
                                                            i10 = R.id.vlan_item;
                                                            TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.vlan_item);
                                                            if (tPTwoLineItemView5 != null) {
                                                                return new ca((NestedScrollView) view2, linearLayout, tPConstraintCardView, tPTwoLineItemView, a11, tPConstraintCardView2, tPTwoLineItemView2, a13, tPConstraintCardView3, tPTwoLineItemView3, tPConstraintCardView4, tPTwoLineItemView4, a15, tPConstraintCardView5, tPTwoLineItemView5);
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
    public static ca c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ca d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ipv6_connection_type_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80975a;
    }
}
