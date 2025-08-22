package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.security.norton.c;
import t1.c;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f51736a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51737b;

    private k(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f51736a = textView;
        this.f51737b = textView2;
    }

    @NonNull
    public static k a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new k(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_history_explanation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f51736a;
    }
}
