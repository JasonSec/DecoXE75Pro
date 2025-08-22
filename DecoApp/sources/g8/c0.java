package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f47185a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f47186b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f47187c;

    private c0(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f47185a = tPConstraintCardView;
        this.f47186b = tPConstraintCardView2;
        this.f47187c = tPTwoLineItemView;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = c.d.item_card_content;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            return new c0(tPConstraintCardView, tPConstraintCardView, tPTwoLineItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_app_block, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f47185a;
    }
}
