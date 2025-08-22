package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ao implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80572a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80573b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f80574c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f80575d;

    private ao(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f80572a = constraintLayout;
        this.f80573b = tPConstraintCardView;
        this.f80574c = tPTextField;
        this.f80575d = tPTextField2;
    }

    @NonNull
    public static ao a(@NonNull View view) {
        int i10 = R.id.address_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.address_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.ip_address_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.ip_address_tf);
            if (tPTextField != null) {
                i10 = R.id.mac_address_tf;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.mac_address_tf);
                if (tPTextField2 != null) {
                    return new ao((ConstraintLayout) view, tPConstraintCardView, tPTextField, tPTextField2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ao c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ao d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_custom_address_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80572a;
    }
}
