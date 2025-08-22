package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f48619a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48620b;

    private y(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f48619a = textView;
        this.f48620b = textView2;
    }

    @NonNull
    public static y a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new y(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_client_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f48619a;
    }
}
