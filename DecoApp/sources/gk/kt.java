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

public final class kt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83302a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83303b;

    private kt(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField) {
        this.f83302a = tPConstraintCardView;
        this.f83303b = tPTextField;
    }

    @NonNull
    public static kt a(@NonNull View view) {
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.input_et);
        if (tPTextField != null) {
            return new kt((TPConstraintCardView) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.input_et)));
    }

    @NonNull
    public static kt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_voip_add_emergency, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83302a;
    }
}
