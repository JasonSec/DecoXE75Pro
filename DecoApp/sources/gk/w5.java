package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86097a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86098b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f86099c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f86100d;

    private w5(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f86097a = constraintLayout;
        this.f86098b = tPConstraintCardView;
        this.f86099c = recyclerView;
        this.f86100d = gVar;
    }

    @NonNull
    public static w5 a(@NonNull View view) {
        int i10 = R.id.interface_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.interface_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.interface_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.interface_rv);
            if (recyclerView != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    return new w5((ConstraintLayout) view, tPConstraintCardView, recyclerView, g.a(a10));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_route_static_interface, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86097a;
    }
}
