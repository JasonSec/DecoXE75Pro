package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66831a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPThreeLineItemView f66832b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f66833c;

    private u(@NonNull ConstraintLayout constraintLayout, @NonNull TPThreeLineItemView tPThreeLineItemView, @NonNull MaterialDivider materialDivider) {
        this.f66831a = constraintLayout;
        this.f66832b = tPThreeLineItemView;
        this.f66833c = materialDivider;
    }

    @NonNull
    public static u a(@NonNull View view) {
        int i10 = c.i.device_content_tp_iv;
        TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) d.a(view, i10);
        if (tPThreeLineItemView != null) {
            i10 = c.i.device_item_divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
            if (materialDivider != null) {
                return new u((ConstraintLayout) view, tPThreeLineItemView, materialDivider);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_adapter_camera_detection, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66831a;
    }
}
