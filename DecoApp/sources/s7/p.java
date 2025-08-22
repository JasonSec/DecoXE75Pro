package s7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34942a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f34943b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f34944c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f34945d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f34946e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f34947f;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5) {
        this.f34942a = constraintLayout;
        this.f34943b = tPTextField;
        this.f34944c = tPTextField2;
        this.f34945d = tPTextField3;
        this.f34946e = tPTextField4;
        this.f34947f = tPTextField5;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.b.tf_static_default_gateway;
        TPTextField tPTextField = (TPTextField) d.a(view, i10);
        if (tPTextField != null) {
            i10 = c.b.tf_static_ip;
            TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
            if (tPTextField2 != null) {
                i10 = c.b.tf_static_primary_dns;
                TPTextField tPTextField3 = (TPTextField) d.a(view, i10);
                if (tPTextField3 != null) {
                    i10 = c.b.tf_static_second_dns;
                    TPTextField tPTextField4 = (TPTextField) d.a(view, i10);
                    if (tPTextField4 != null) {
                        i10 = c.b.tf_static_subnet_mask;
                        TPTextField tPTextField5 = (TPTextField) d.a(view, i10);
                        if (tPTextField5 != null) {
                            return new p((ConstraintLayout) view, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_setting_lan_staticip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34942a;
    }
}
