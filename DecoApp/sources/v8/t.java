package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52489a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f52490b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52491c;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull RecyclerView recyclerView) {
        this.f52489a = constraintLayout;
        this.f52490b = materialDivider;
        this.f52491c = recyclerView;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.e.iotdevice_to_be_removed_list_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.e.iotdevice_to_be_removed_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                return new t((ConstraintLayout) view, materialDivider, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_iotdevice_to_be_removed_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52489a;
    }
}
