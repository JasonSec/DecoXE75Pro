package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f82981a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f82982b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f82983c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f82984d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f82985e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f82986f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialCardView f82987g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f82988h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f82989i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f82990j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f82991k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f82992l;

    private jk(@NonNull LinearLayout linearLayout, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField6, @NonNull TPTextField tPTextField7, @NonNull TPTextField tPTextField8) {
        this.f82981a = linearLayout;
        this.f82982b = tPTextField;
        this.f82983c = tPTextField2;
        this.f82984d = tPTextField3;
        this.f82985e = tPTextField4;
        this.f82986f = tPTextField5;
        this.f82987g = materialCardView;
        this.f82988h = tPTwoLineItemView;
        this.f82989i = tPConstraintCardView;
        this.f82990j = tPTextField6;
        this.f82991k = tPTextField7;
        this.f82992l = tPTextField8;
    }

    @NonNull
    public static jk a(@NonNull View view) {
        int i10 = R.id.gateway_tf;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.gateway_tf);
        if (tPTextField != null) {
            i10 = R.id.ip_address_tf;
            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.ip_address_tf);
            if (tPTextField2 != null) {
                i10 = R.id.name_tf;
                TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.name_tf);
                if (tPTextField3 != null) {
                    i10 = R.id.password_tf;
                    TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.password_tf);
                    if (tPTextField4 != null) {
                        i10 = R.id.primary_dns_tf;
                        TPTextField tPTextField5 = (TPTextField) d.a(view, R.id.primary_dns_tf);
                        if (tPTextField5 != null) {
                            i10 = R.id.secondary_connection_cv;
                            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.secondary_connection_cv);
                            if (materialCardView != null) {
                                i10 = R.id.secondary_connection_item;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.secondary_connection_item);
                                if (tPTwoLineItemView != null) {
                                    i10 = R.id.secondary_connection_static_content_cv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.secondary_connection_static_content_cv);
                                    if (tPConstraintCardView != null) {
                                        i10 = R.id.secondary_dns_tf;
                                        TPTextField tPTextField6 = (TPTextField) d.a(view, R.id.secondary_dns_tf);
                                        if (tPTextField6 != null) {
                                            i10 = R.id.subnet_mask_tf;
                                            TPTextField tPTextField7 = (TPTextField) d.a(view, R.id.subnet_mask_tf);
                                            if (tPTextField7 != null) {
                                                i10 = R.id.vpn_server_tf;
                                                TPTextField tPTextField8 = (TPTextField) d.a(view, R.id.vpn_server_tf);
                                                if (tPTextField8 != null) {
                                                    return new jk((LinearLayout) view, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5, materialCardView, tPTwoLineItemView, tPConstraintCardView, tPTextField6, tPTextField7, tPTextField8);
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
    public static jk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_internet_connection_content_l2tp, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f82981a;
    }
}
