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

public final class fn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81918a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81919b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81920c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81921d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81922e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f81923f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81924g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f81925h;

    private fn(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTextField tPTextField, @NonNull TextView textView2, @NonNull TPTextField tPTextField2, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout2) {
        this.f81918a = constraintLayout;
        this.f81919b = tPConstraintCardView;
        this.f81920c = textView;
        this.f81921d = tPTextField;
        this.f81922e = textView2;
        this.f81923f = tPTextField2;
        this.f81924g = textView3;
        this.f81925h = constraintLayout2;
    }

    @NonNull
    public static fn a(@NonNull View view) {
        int i10 = R.id.client_ip_address_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.client_ip_address_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.client_ip_address_dash_tv;
            TextView textView = (TextView) d.a(view, R.id.client_ip_address_dash_tv);
            if (textView != null) {
                i10 = R.id.client_ip_address_end_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.client_ip_address_end_tf);
                if (tPTextField != null) {
                    i10 = R.id.client_ip_address_error_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.client_ip_address_error_tv);
                    if (textView2 != null) {
                        i10 = R.id.client_ip_address_start_tf;
                        TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.client_ip_address_start_tf);
                        if (tPTextField2 != null) {
                            i10 = R.id.client_ip_address_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.client_ip_address_tv);
                            if (textView3 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                return new fn(constraintLayout, tPConstraintCardView, textView, tPTextField, textView2, tPTextField2, textView3, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_ip_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81918a;
    }
}
