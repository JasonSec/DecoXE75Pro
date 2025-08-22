package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84844a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f84845b;

    private qt(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f84844a = constraintLayout;
        this.f84845b = recyclerView;
    }

    @NonNull
    public static qt a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.options_rv);
        if (recyclerView != null) {
            return new qt((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.options_rv)));
    }

    @NonNull
    public static qt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_select_options, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84844a;
    }
}
