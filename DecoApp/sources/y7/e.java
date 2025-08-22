package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35316a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f35317b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f35318c;

    private e(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView) {
        this.f35316a = constraintLayout;
        this.f35317b = tPSingleLineItemView;
        this.f35318c = textView;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = c.b.item_nat_switch;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.b.tv_note;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new e((ConstraintLayout) view, tPSingleLineItemView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_nat, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35316a;
    }
}
