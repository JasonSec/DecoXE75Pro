package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34021a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f34022b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f34023c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f34024d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f34025e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f34026f;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5) {
        this.f34021a = constraintLayout;
        this.f34022b = tPTextField;
        this.f34023c = tPTextField2;
        this.f34024d = tPTextField3;
        this.f34025e = tPTextField4;
        this.f34026f = tPTextField5;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = c.b.static_ip_default_gateway_input;
        TPTextField tPTextField = (TPTextField) d.a(view, i10);
        if (tPTextField != null) {
            i10 = c.b.static_ip_f_dns_input;
            TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
            if (tPTextField2 != null) {
                i10 = c.b.static_ip_ip_input;
                TPTextField tPTextField3 = (TPTextField) d.a(view, i10);
                if (tPTextField3 != null) {
                    i10 = c.b.static_ip_s_dns_input;
                    TPTextField tPTextField4 = (TPTextField) d.a(view, i10);
                    if (tPTextField4 != null) {
                        i10 = c.b.static_ip_subnet_mask_input;
                        TPTextField tPTextField5 = (TPTextField) d.a(view, i10);
                        if (tPTextField5 != null) {
                            return new x((ConstraintLayout) view, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_layout_wan_setting_static_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34021a;
    }
}
