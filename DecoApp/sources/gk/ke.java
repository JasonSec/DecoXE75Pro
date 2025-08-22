package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ke implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83209a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f83210b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83211c;

    private ke(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull RecyclerView recyclerView) {
        this.f83209a = constraintLayout;
        this.f83210b = materialDivider;
        this.f83211c = recyclerView;
    }

    @NonNull
    public static ke a(@NonNull View view) {
        int i10 = R.id.iotdevice_to_be_removed_list_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.iotdevice_to_be_removed_list_divider);
        if (materialDivider != null) {
            i10 = R.id.iotdevice_to_be_removed_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.iotdevice_to_be_removed_list_rv);
            if (recyclerView != null) {
                return new ke((ConstraintLayout) view, materialDivider, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ke c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ke d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.iotdevice_to_be_removed_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83209a;
    }
}
