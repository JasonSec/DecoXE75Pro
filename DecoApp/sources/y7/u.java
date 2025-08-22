package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.nat.c;
import t1.c;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f35468a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f35469b;

    private u(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f35468a = textView;
        this.f35469b = textView2;
    }

    @NonNull
    public static u a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new u(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_item_ip_mac_binding_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f35468a;
    }
}
