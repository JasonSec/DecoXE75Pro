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

public final class fe implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81888a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f81889b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f81890c;

    private fe(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull RecyclerView recyclerView) {
        this.f81888a = constraintLayout;
        this.f81889b = ekVar;
        this.f81890c = recyclerView;
    }

    @NonNull
    public static fe a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.wireless_band_rv);
            if (recyclerView != null) {
                return new fe((ConstraintLayout) view, a11, recyclerView);
            }
            i10 = R.id.wireless_band_rv;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fe c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fe d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_wireless_agent, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81888a;
    }
}
