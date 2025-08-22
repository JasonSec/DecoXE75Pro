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

public final class i9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82634a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f82635b;

    private i9(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField) {
        this.f82634a = constraintLayout;
        this.f82635b = tPTextField;
    }

    @NonNull
    public static i9 a(@NonNull View view) {
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.location_name);
        if (tPTextField != null) {
            return new i9((ConstraintLayout) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.location_name)));
    }

    @NonNull
    public static i9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_device_location_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82634a;
    }
}
