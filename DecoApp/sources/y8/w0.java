package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class w0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53298a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f53299b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f53300c;

    private w0(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull RecyclerView recyclerView) {
        this.f53298a = constraintLayout;
        this.f53299b = materialDivider;
        this.f53300c = recyclerView;
    }

    @NonNull
    public static w0 a(@NonNull View view) {
        int i10 = c.d.iotdevice_to_be_removed_list_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.d.iotdevice_to_be_removed_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                return new w0((ConstraintLayout) view, materialDivider, recyclerView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_iotdevice_to_be_removed_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53298a;
    }
}
