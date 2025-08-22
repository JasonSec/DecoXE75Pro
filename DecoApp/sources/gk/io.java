package gk;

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

public final class io implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82735a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82736b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f82737c;

    private io(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f82735a = constraintLayout;
        this.f82736b = tPConstraintCardView;
        this.f82737c = recyclerView;
    }

    @NonNull
    public static io a(@NonNull View view) {
        int i10 = R.id.network_device_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.network_device_ccv);
        if (tPConstraintCardView != null) {
            i10 = R.id.network_device_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.network_device_rv);
            if (recyclerView != null) {
                return new io((ConstraintLayout) view, tPConstraintCardView, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static io c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static io d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_device_more, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82735a;
    }
}
