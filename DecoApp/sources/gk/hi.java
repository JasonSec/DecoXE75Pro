package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f82443a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f82444b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82445c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82446d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82447e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82448f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82449g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82450h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialCardView f82451i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Barrier f82452j;

    private hi(@NonNull MaterialCardView materialCardView, @NonNull Barrier barrier, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull MaterialCardView materialCardView2, @NonNull Barrier barrier2) {
        this.f82443a = materialCardView;
        this.f82444b = barrier;
        this.f82445c = textView;
        this.f82446d = textView2;
        this.f82447e = textView3;
        this.f82448f = textView4;
        this.f82449g = textView5;
        this.f82450h = textView6;
        this.f82451i = materialCardView2;
        this.f82452j = barrier2;
    }

    @NonNull
    public static hi a(@NonNull View view) {
        int i10 = R.id.assigned_ip_barrier;
        Barrier barrier = (Barrier) d.a(view, R.id.assigned_ip_barrier);
        if (barrier != null) {
            i10 = R.id.client_item_account_data_tv;
            TextView textView = (TextView) d.a(view, R.id.client_item_account_data_tv);
            if (textView != null) {
                i10 = R.id.client_item_account_text_tv;
                TextView textView2 = (TextView) d.a(view, R.id.client_item_account_text_tv);
                if (textView2 != null) {
                    i10 = R.id.client_item_assigned_ip_data_tv;
                    TextView textView3 = (TextView) d.a(view, R.id.client_item_assigned_ip_data_tv);
                    if (textView3 != null) {
                        i10 = R.id.client_item_assigned_ip_text_tv;
                        TextView textView4 = (TextView) d.a(view, R.id.client_item_assigned_ip_text_tv);
                        if (textView4 != null) {
                            i10 = R.id.client_item_remote_ip_data_tv;
                            TextView textView5 = (TextView) d.a(view, R.id.client_item_remote_ip_data_tv);
                            if (textView5 != null) {
                                i10 = R.id.client_item_remote_ip_text_tv;
                                TextView textView6 = (TextView) d.a(view, R.id.client_item_remote_ip_text_tv);
                                if (textView6 != null) {
                                    MaterialCardView materialCardView = (MaterialCardView) view;
                                    i10 = R.id.remote_ip_barrier;
                                    Barrier barrier2 = (Barrier) d.a(view, R.id.remote_ip_barrier);
                                    if (barrier2 != null) {
                                        return new hi(materialCardView, barrier, textView, textView2, textView3, textView4, textView5, textView6, materialCardView, barrier2);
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
    public static hi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_vpn_server_client_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f82443a;
    }
}
