package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class e0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f47240a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f47241b;

    private e0(@NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f47240a = materialCardView;
        this.f47241b = tPTwoLineItemView;
    }

    @NonNull
    public static e0 a(@NonNull View view) {
        int i10 = c.d.client_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            return new e0((MaterialCardView) view, tPTwoLineItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_dpi_client_usage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f47240a;
    }
}
