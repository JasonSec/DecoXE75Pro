package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86212a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f86213b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f86214c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f86215d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f86216e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f86217f;

    private wl(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5) {
        this.f86212a = constraintLayout;
        this.f86213b = tPTextField;
        this.f86214c = tPTextField2;
        this.f86215d = tPTextField3;
        this.f86216e = tPTextField4;
        this.f86217f = tPTextField5;
    }

    @NonNull
    public static wl a(@NonNull View view) {
        int i10 = R.id.static_ip_default_gateway_input;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.static_ip_default_gateway_input);
        if (tPTextField != null) {
            i10 = R.id.static_ip_f_dns_input;
            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.static_ip_f_dns_input);
            if (tPTextField2 != null) {
                i10 = R.id.static_ip_ip_input;
                TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.static_ip_ip_input);
                if (tPTextField3 != null) {
                    i10 = R.id.static_ip_s_dns_input;
                    TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.static_ip_s_dns_input);
                    if (tPTextField4 != null) {
                        i10 = R.id.static_ip_subnet_mask_input;
                        TPTextField tPTextField5 = (TPTextField) d.a(view, R.id.static_ip_subnet_mask_input);
                        if (tPTextField5 != null) {
                            return new wl((ConstraintLayout) view, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_wan_setting_static_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86212a;
    }
}
