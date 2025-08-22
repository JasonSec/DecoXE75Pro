package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f86253a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f86254b;

    private wo(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f86253a = tPConstraintCardView;
        this.f86254b = recyclerView;
    }

    @NonNull
    public static wo a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.firewall_protocol_type_rv);
        if (recyclerView != null) {
            return new wo((TPConstraintCardView) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.firewall_protocol_type_rv)));
    }

    @NonNull
    public static wo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_firewall_protocol_type, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f86253a;
    }
}
