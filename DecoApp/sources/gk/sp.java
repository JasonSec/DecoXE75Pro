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

public final class sp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85330a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f85331b;

    private sp(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField) {
        this.f85330a = constraintLayout;
        this.f85331b = tPTextField;
    }

    @NonNull
    public static sp a(@NonNull View view) {
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.add_input_text);
        if (tPTextField != null) {
            return new sp((ConstraintLayout) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.add_input_text)));
    }

    @NonNull
    public static sp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_manager_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85330a;
    }
}
