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

public final class g5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82019a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82020b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f82021c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f82022d;

    private g5(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f82019a = constraintLayout;
        this.f82020b = tPConstraintCardView;
        this.f82021c = tPTextField;
        this.f82022d = tPTextField2;
    }

    @NonNull
    public static g5 a(@NonNull View view) {
        int i10 = R.id.device_port_null_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.device_port_null_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.password_input_edit;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.password_input_edit);
            if (tPTextField != null) {
                i10 = R.id.username_input_edit;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.username_input_edit);
                if (tPTextField2 != null) {
                    return new g5((ConstraintLayout) view, tPConstraintCardView, tPTextField, tPTextField2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_pppoe_account, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82019a;
    }
}
