package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class a1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f66232a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f66233b;

    private a1(@NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f66232a = materialCardView;
        this.f66233b = tPSingleLineItemView;
    }

    @NonNull
    public static a1 a(@NonNull View view) {
        int i10 = c.i.guide_place_iv;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            return new a1((MaterialCardView) view, tPSingleLineItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f66232a;
    }
}
