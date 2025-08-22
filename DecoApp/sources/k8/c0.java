package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f48414a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48415b;

    private c0(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f48414a = textView;
        this.f48415b = textView2;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new c0(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_dpi_qos_feature_description, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f48414a;
    }
}
