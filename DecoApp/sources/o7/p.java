package o7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.internet.c;
import t1.c;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final View f33976a;

    private p(@NonNull View view) {
        this.f33976a = view;
    }

    @NonNull
    public static p a(@NonNull View view) {
        if (view != null) {
            return new p(view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static p b(@NonNull LayoutInflater layoutInflater) {
        return c(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0296c.mp_wl_item_card_interval_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    public View getRoot() {
        return this.f33976a;
    }
}
