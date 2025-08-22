package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.nat.c;
import t1.c;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f35462a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f35463b;

    private s(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f35462a = textView;
        this.f35463b = textView2;
    }

    @NonNull
    public static s a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new s(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_item_ip_mac_binding_note, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f35462a;
    }
}
