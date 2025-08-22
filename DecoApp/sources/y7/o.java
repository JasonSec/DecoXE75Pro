package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35446a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f35447b;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView) {
        this.f35446a = constraintLayout;
        this.f35447b = tPTextView;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.b.custom_tv;
        TPTextView tPTextView = (TPTextView) d.a(view, i10);
        if (tPTextView != null) {
            return new o((ConstraintLayout) view, tPTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_item_address_reservation_custom_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35446a;
    }
}
