package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83046a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83047b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83048c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83049d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f83050e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83051f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83052g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f83053h;

    private jr(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f83046a = constraintLayout;
        this.f83047b = textView;
        this.f83048c = textView2;
        this.f83049d = textView3;
        this.f83050e = tPTextField;
        this.f83051f = tPConstraintCardView;
        this.f83052g = tPTextField2;
        this.f83053h = tPConstraintCardView2;
    }

    @NonNull
    public static jr a(@NonNull View view) {
        int i10 = R.id.port_forwarding_external_ip_error_tv;
        TextView textView = (TextView) d.a(view, R.id.port_forwarding_external_ip_error_tv);
        if (textView != null) {
            i10 = R.id.port_forwarding_external_ip_helper_tv;
            TextView textView2 = (TextView) d.a(view, R.id.port_forwarding_external_ip_helper_tv);
            if (textView2 != null) {
                i10 = R.id.port_forwarding_external_port_separate;
                TextView textView3 = (TextView) d.a(view, R.id.port_forwarding_external_port_separate);
                if (textView3 != null) {
                    i10 = R.id.port_forwarding_service_port_external_ip;
                    TPTextField tPTextField = (TPTextField) d.a(view, R.id.port_forwarding_service_port_external_ip);
                    if (tPTextField != null) {
                        i10 = R.id.port_forwarding_service_port_external_ip_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.port_forwarding_service_port_external_ip_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.port_forwarding_service_port_external_port_subnet;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.port_forwarding_service_port_external_port_subnet);
                            if (tPTextField2 != null) {
                                i10 = R.id.port_forwarding_service_port_external_port_subnet_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.port_forwarding_service_port_external_port_subnet_card);
                                if (tPConstraintCardView2 != null) {
                                    return new jr((ConstraintLayout) view, textView, textView2, textView3, tPTextField, tPConstraintCardView, tPTextField2, tPConstraintCardView2);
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
    public static jr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_port_forwarding_external_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83046a;
    }
}
