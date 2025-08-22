package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPThreeLineItemView;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f35457a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35458b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPThreeLineItemView f35459c;

    private q(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPThreeLineItemView tPThreeLineItemView) {
        this.f35457a = tPConstraintCardView;
        this.f35458b = tPConstraintCardView2;
        this.f35459c = tPThreeLineItemView;
    }

    @NonNull
    public static q a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = c.b.three_line_item_view;
        TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) d.a(view, i10);
        if (tPThreeLineItemView != null) {
            return new q(tPConstraintCardView, tPConstraintCardView, tPThreeLineItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_item_address_reservation_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f35457a;
    }
}
