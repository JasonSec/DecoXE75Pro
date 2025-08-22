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

public final class vo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86010a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f86011b;

    private vo(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f86010a = constraintLayout;
        this.f86011b = recyclerView;
    }

    @NonNull
    public static vo a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_list_rv);
        if (recyclerView != null) {
            return new vo((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.client_list_rv)));
    }

    @NonNull
    public static vo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_firewall_internal_ip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86010a;
    }
}
