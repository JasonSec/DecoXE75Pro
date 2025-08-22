package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ue implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85715a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85716b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f85717c;

    private ue(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f85715a = constraintLayout;
        this.f85716b = tPConstraintCardView;
        this.f85717c = tPTwoLineItemView;
    }

    @NonNull
    public static ue a(@NonNull View view) {
        int i10 = R.id.mode_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.mode_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.mode_lv;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.mode_lv);
            if (tPTwoLineItemView != null) {
                return new ue((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ue c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ue d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_client_access_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85715a;
    }
}
