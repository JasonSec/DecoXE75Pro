package s7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.ip.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f34934a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f34935b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f34936c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f34937d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f34938e;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f34934a = constraintLayout;
        this.f34935b = tPSingleLineItemView;
        this.f34936c = tPSingleLineItemView2;
        this.f34937d = tPSingleLineItemView3;
        this.f34938e = tPConstraintCardView;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.b.option1_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.b.option2_item;
            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView2 != null) {
                i10 = c.b.option3_item;
                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, i10);
                if (tPSingleLineItemView3 != null) {
                    i10 = c.b.option_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        return new n((ConstraintLayout) view, tPSingleLineItemView, tPSingleLineItemView2, tPSingleLineItemView3, tPConstraintCardView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0297c.mp_wl_fragment_type_select_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f34934a;
    }
}
