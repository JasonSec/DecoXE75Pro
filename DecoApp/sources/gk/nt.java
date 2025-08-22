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

public final class nt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83974a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83975b;

    private nt(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f83974a = constraintLayout;
        this.f83975b = recyclerView;
    }

    @NonNull
    public static nt a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.vpn_client_encryption_rv);
        if (recyclerView != null) {
            return new nt((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.vpn_client_encryption_rv)));
    }

    @NonNull
    public static nt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_client_encryption, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83974a;
    }
}
