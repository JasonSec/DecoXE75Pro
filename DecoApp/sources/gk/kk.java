package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83238a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83239b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f83240c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f83241d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f83242e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f83243f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83244g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f83245h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f83246i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f83247j;

    private kk(@NonNull LinearLayout linearLayout, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5, @NonNull TPTextField tPTextField6, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3) {
        this.f83238a = linearLayout;
        this.f83239b = tPTextField;
        this.f83240c = tPTextField2;
        this.f83241d = tPTextField3;
        this.f83242e = tPTextField4;
        this.f83243f = tPTextField5;
        this.f83244g = tPTextField6;
        this.f83245h = tPConstraintCardView;
        this.f83246i = tPConstraintCardView2;
        this.f83247j = tPConstraintCardView3;
    }

    @NonNull
    public static kk a(@NonNull View view) {
        int i10 = R.id.name_append_end;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.name_append_end);
        if (tPTextField != null) {
            i10 = R.id.name_append_middle;
            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.name_append_middle);
            if (tPTextField2 != null) {
                i10 = R.id.name_append_start;
                TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.name_append_start);
                if (tPTextField3 != null) {
                    i10 = R.id.name_tf;
                    TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.name_tf);
                    if (tPTextField4 != null) {
                        i10 = R.id.password_append_tf;
                        TPTextField tPTextField5 = (TPTextField) d.a(view, R.id.password_append_tf);
                        if (tPTextField5 != null) {
                            i10 = R.id.password_tf;
                            TPTextField tPTextField6 = (TPTextField) d.a(view, R.id.password_tf);
                            if (tPTextField6 != null) {
                                i10 = R.id.pppoe_append_name_cv;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.pppoe_append_name_cv);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.pppoe_append_password_cv;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.pppoe_append_password_cv);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.pppoe_content_cv;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.pppoe_content_cv);
                                        if (tPConstraintCardView3 != null) {
                                            return new kk((LinearLayout) view, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5, tPTextField6, tPConstraintCardView, tPConstraintCardView2, tPConstraintCardView3);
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
    public static kk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_internet_connection_content_pppoe, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83238a;
    }
}
