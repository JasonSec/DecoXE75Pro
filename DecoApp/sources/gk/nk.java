package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83930a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83931b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f83932c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f83933d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f83934e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83935f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83936g;

    private nk(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField5) {
        this.f83930a = tPConstraintCardView;
        this.f83931b = tPTextField;
        this.f83932c = tPTextField2;
        this.f83933d = tPTextField3;
        this.f83934e = tPTextField4;
        this.f83935f = tPConstraintCardView2;
        this.f83936g = tPTextField5;
    }

    @NonNull
    public static nk a(@NonNull View view) {
        int i10 = R.id.gateway_tf;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.gateway_tf);
        if (tPTextField != null) {
            i10 = R.id.ip_address_tf;
            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.ip_address_tf);
            if (tPTextField2 != null) {
                i10 = R.id.primary_dns_tf;
                TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.primary_dns_tf);
                if (tPTextField3 != null) {
                    i10 = R.id.secondary_dns_tf;
                    TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.secondary_dns_tf);
                    if (tPTextField4 != null) {
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                        i10 = R.id.subnet_mask_tf;
                        TPTextField tPTextField5 = (TPTextField) d.a(view, R.id.subnet_mask_tf);
                        if (tPTextField5 != null) {
                            return new nk(tPConstraintCardView, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPConstraintCardView, tPTextField5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static nk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_internet_connection_content_static, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83930a;
    }
}
