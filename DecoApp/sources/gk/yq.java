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

public final class yq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f86747a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f86748b;

    private yq(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField) {
        this.f86747a = tPConstraintCardView;
        this.f86748b = tPTextField;
    }

    @NonNull
    public static yq a(@NonNull View view) {
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.value_input_edit);
        if (tPTextField != null) {
            return new yq((TPConstraintCardView) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.value_input_edit)));
    }

    @NonNull
    public static yq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_number_input, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f86747a;
    }
}
