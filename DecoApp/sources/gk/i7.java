package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class i7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82592a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f82593b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f82594c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f82595d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f82596e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f82597f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPBlankView f82598g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82599h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final NestedScrollView f82600i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82601j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RecyclerView f82602k;

    private i7(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull ek ekVar2, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView) {
        this.f82592a = constraintLayout;
        this.f82593b = ekVar;
        this.f82594c = ekVar2;
        this.f82595d = gVar;
        this.f82596e = tPConstraintCardView;
        this.f82597f = tPTwoLineItemView;
        this.f82598g = tPBlankView;
        this.f82599h = textView;
        this.f82600i = nestedScrollView;
        this.f82601j = textView2;
        this.f82602k = recyclerView;
    }

    @NonNull
    public static i7 a(@NonNull View view) {
        int i10 = R.id.manager_note_layout;
        View a10 = d.a(view, R.id.manager_note_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.manager_tip_layout;
            View a12 = d.a(view, R.id.manager_tip_layout);
            if (a12 != null) {
                ek a13 = ek.a(a12);
                i10 = R.id.toolbar;
                View a14 = d.a(view, R.id.toolbar);
                if (a14 != null) {
                    g a15 = g.a(a14);
                    i10 = R.id.vpn_server_address_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.vpn_server_address_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.vpn_server_address_tw;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.vpn_server_address_tw);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.vpn_server_blank_bv;
                            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.vpn_server_blank_bv);
                            if (tPBlankView != null) {
                                i10 = R.id.vpn_server_ddns_tv;
                                TextView textView = (TextView) d.a(view, R.id.vpn_server_ddns_tv);
                                if (textView != null) {
                                    i10 = R.id.vpn_server_sv;
                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.vpn_server_sv);
                                    if (nestedScrollView != null) {
                                        i10 = R.id.vpn_server_text_tv;
                                        TextView textView2 = (TextView) d.a(view, R.id.vpn_server_text_tv);
                                        if (textView2 != null) {
                                            i10 = R.id.vpn_servers_rv;
                                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vpn_servers_rv);
                                            if (recyclerView != null) {
                                                return new i7((ConstraintLayout) view, a11, a13, a15, tPConstraintCardView, tPTwoLineItemView, tPBlankView, textView, nestedScrollView, textView2, recyclerView);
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
    public static i7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_vpn_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82592a;
    }
}
