package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f84510a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f84511b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f84512c;

    private pq(@NonNull MaterialCardView materialCardView, @NonNull MaterialCardView materialCardView2, @NonNull RecyclerView recyclerView) {
        this.f84510a = materialCardView;
        this.f84511b = materialCardView2;
        this.f84512c = recyclerView;
    }

    @NonNull
    public static pq a(@NonNull View view) {
        MaterialCardView materialCardView = (MaterialCardView) view;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.component_rv);
        if (recyclerView != null) {
            return new pq(materialCardView, materialCardView, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.component_rv)));
    }

    @NonNull
    public static pq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_modal_card_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f84510a;
    }
}
