package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class du implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81437a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81438b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f81439c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f81440d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f81441e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f81442f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f81443g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f81444h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f81445i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81446j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f81447k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f81448l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f81449m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f81450n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f81451o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPConstraintCardView f81452p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTextField f81453q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPSingleLineItemView f81454r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f81455s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTextField f81456t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPConstraintCardView f81457u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPTwoLineItemView f81458v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTwoLineItemView f81459w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPTwoLineItemView f81460x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPTextField f81461y;

    private du(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull Button button2, @NonNull TPTextField tPTextField, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull Button button3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTextField tPTextField2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTextField tPTextField3, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTextField tPTextField4) {
        this.f81437a = nestedScrollView;
        this.f81438b = button;
        this.f81439c = group;
        this.f81440d = tPSingleLineItemView;
        this.f81441e = group2;
        this.f81442f = tPSingleLineItemView2;
        this.f81443g = button2;
        this.f81444h = tPTextField;
        this.f81445i = recyclerView;
        this.f81446j = textView;
        this.f81447k = button3;
        this.f81448l = tPConstraintCardView;
        this.f81449m = tPConstraintCardView2;
        this.f81450n = tPTwoLineItemView;
        this.f81451o = tPConstraintCardView3;
        this.f81452p = tPConstraintCardView4;
        this.f81453q = tPTextField2;
        this.f81454r = tPSingleLineItemView3;
        this.f81455s = tPConstraintCardView5;
        this.f81456t = tPTextField3;
        this.f81457u = tPConstraintCardView6;
        this.f81458v = tPTwoLineItemView2;
        this.f81459w = tPTwoLineItemView3;
        this.f81460x = tPTwoLineItemView4;
        this.f81461y = tPTextField4;
    }

    @NonNull
    public static du a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.add_peer_btn;
        Button button = (Button) d.a(view2, R.id.add_peer_btn);
        if (button != null) {
            i10 = R.id.advanced_group;
            Group group = (Group) d.a(view2, R.id.advanced_group);
            if (group != null) {
                i10 = R.id.advanced_tw;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.advanced_tw);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.config_group;
                    Group group2 = (Group) d.a(view2, R.id.config_group);
                    if (group2 != null) {
                        i10 = R.id.dns_switch;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.dns_switch);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.edit_server_delete_btn;
                            Button button2 = (Button) d.a(view2, R.id.edit_server_delete_btn);
                            if (button2 != null) {
                                i10 = R.id.keep_alive_tf;
                                TPTextField tPTextField = (TPTextField) d.a(view2, R.id.keep_alive_tf);
                                if (tPTextField != null) {
                                    i10 = R.id.peer_list_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.peer_list_rv);
                                    if (recyclerView != null) {
                                        i10 = R.id.peer_list_tv;
                                        TextView textView = (TextView) d.a(view2, R.id.peer_list_tv);
                                        if (textView != null) {
                                            i10 = R.id.renew_key_btn;
                                            Button button3 = (Button) d.a(view2, R.id.renew_key_btn);
                                            if (button3 != null) {
                                                i10 = R.id.server_advanced_card;
                                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.server_advanced_card);
                                                if (tPConstraintCardView != null) {
                                                    i10 = R.id.server_advanced_config_card;
                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.server_advanced_config_card);
                                                    if (tPConstraintCardView2 != null) {
                                                        i10 = R.id.server_client_access_tw;
                                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.server_client_access_tw);
                                                        if (tPTwoLineItemView != null) {
                                                            i10 = R.id.server_config_card;
                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.server_config_card);
                                                            if (tPConstraintCardView3 != null) {
                                                                i10 = R.id.server_description_card;
                                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.server_description_card);
                                                                if (tPConstraintCardView4 != null) {
                                                                    i10 = R.id.server_description_tf;
                                                                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.server_description_tf);
                                                                    if (tPTextField2 != null) {
                                                                        i10 = R.id.server_enable_sw;
                                                                        TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.server_enable_sw);
                                                                        if (tPSingleLineItemView3 != null) {
                                                                            i10 = R.id.server_key_card;
                                                                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.server_key_card);
                                                                            if (tPConstraintCardView5 != null) {
                                                                                i10 = R.id.server_listen_port_tf;
                                                                                TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.server_listen_port_tf);
                                                                                if (tPTextField3 != null) {
                                                                                    i10 = R.id.server_peer_list_card;
                                                                                    TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, R.id.server_peer_list_card);
                                                                                    if (tPConstraintCardView6 != null) {
                                                                                        i10 = R.id.server_peer_list_tw;
                                                                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.server_peer_list_tw);
                                                                                        if (tPTwoLineItemView2 != null) {
                                                                                            i10 = R.id.server_private_key_tw;
                                                                                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.server_private_key_tw);
                                                                                            if (tPTwoLineItemView3 != null) {
                                                                                                i10 = R.id.server_public_key_tw;
                                                                                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.server_public_key_tw);
                                                                                                if (tPTwoLineItemView4 != null) {
                                                                                                    i10 = R.id.server_tunnel_ip_tf;
                                                                                                    TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.server_tunnel_ip_tf);
                                                                                                    if (tPTextField4 != null) {
                                                                                                        return new du((NestedScrollView) view2, button, group, tPSingleLineItemView, group2, tPSingleLineItemView2, button2, tPTextField, recyclerView, textView, button3, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPConstraintCardView3, tPConstraintCardView4, tPTextField2, tPSingleLineItemView3, tPConstraintCardView5, tPTextField3, tPConstraintCardView6, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTextField4);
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
    public static du c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static du d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wire_guard_vpn_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81437a;
    }
}
