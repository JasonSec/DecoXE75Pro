package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f35460a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f35461b;

    private r(@NonNull TPBlankView tPBlankView, @NonNull TPBlankView tPBlankView2) {
        this.f35460a = tPBlankView;
        this.f35461b = tPBlankView2;
    }

    @NonNull
    public static r a(@NonNull View view) {
        if (view != null) {
            TPBlankView tPBlankView = (TPBlankView) view;
            return new r(tPBlankView, tPBlankView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_item_ip_mac_binding_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f35460a;
    }
}
