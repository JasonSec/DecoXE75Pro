package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82172a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82173b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82174c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f82175d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82176e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82177f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f82178g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82179h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82180i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f82181j;

    private gi(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f82172a = constraintLayout;
        this.f82173b = tPConstraintCardView;
        this.f82174c = tPConstraintCardView2;
        this.f82175d = recyclerView;
        this.f82176e = textView;
        this.f82177f = textView2;
        this.f82178g = constraintLayout2;
        this.f82179h = textView3;
        this.f82180i = textView4;
        this.f82181j = tPTwoLineItemView;
    }

    @NonNull
    public static gi a(@NonNull View view) {
        int i10 = R.id.vpn_server_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.vpn_server_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.vpn_server_clients_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.vpn_server_clients_card);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.vpn_server_clients_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vpn_server_clients_rv);
                if (recyclerView != null) {
                    i10 = R.id.vpn_server_clients_tv;
                    TextView textView = (TextView) d.a(view, R.id.vpn_server_clients_tv);
                    if (textView != null) {
                        i10 = R.id.vpn_server_clients_visible_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.vpn_server_clients_visible_tv);
                        if (textView2 != null) {
                            i10 = R.id.vpn_server_cv;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.vpn_server_cv);
                            if (constraintLayout != null) {
                                i10 = R.id.vpn_server_limit_tv;
                                TextView textView3 = (TextView) d.a(view, R.id.vpn_server_limit_tv);
                                if (textView3 != null) {
                                    i10 = R.id.vpn_server_status_tv;
                                    TextView textView4 = (TextView) d.a(view, R.id.vpn_server_status_tv);
                                    if (textView4 != null) {
                                        i10 = R.id.vpn_server_tw;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.vpn_server_tw);
                                        if (tPTwoLineItemView != null) {
                                            return new gi((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, recyclerView, textView, textView2, constraintLayout, textView3, textView4, tPTwoLineItemView);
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
    public static gi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_vpn_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82172a;
    }
}
