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

public final class er implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81717a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f81718b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81719c;

    private er(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TPTextField tPTextField) {
        this.f81717a = constraintLayout;
        this.f81718b = view;
        this.f81719c = tPTextField;
    }

    @NonNull
    public static er a(@NonNull View view) {
        int i10 = R.id.anchor_view;
        View a10 = d.a(view, R.id.anchor_view);
        if (a10 != null) {
            i10 = R.id.input_et;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.input_et);
            if (tPTextField != null) {
                return new er((ConstraintLayout) view, a10, tPTextField);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static er c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static er d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_pin_number, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81717a;
    }
}
