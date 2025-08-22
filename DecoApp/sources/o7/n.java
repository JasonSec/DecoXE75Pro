package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.internet.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33963a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33964b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f33965c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33966d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f33967e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f33968f;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPTopBar tPTopBar) {
        this.f33963a = constraintLayout;
        this.f33964b = tPConstraintCardView;
        this.f33965c = tPSingleLineItemView;
        this.f33966d = tPConstraintCardView2;
        this.f33967e = tPTextField;
        this.f33968f = tPTopBar;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.b.mp_profile_connection_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.mp_profile_connection_switch;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.b.mp_profile_name_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.b.mp_profile_name_tf;
                    TPTextField tPTextField = (TPTextField) d.a(view, i10);
                    if (tPTextField != null) {
                        i10 = c.b.mp_top_bar;
                        TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                        if (tPTopBar != null) {
                            return new n((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, tPTextField, tPTopBar);
                        }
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
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_fragment_multiwan_profile_name, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33963a;
    }
}
