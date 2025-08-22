package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import t1.c;

public final class a1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f52113a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52114b;

    private a1(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f52113a = textView;
        this.f52114b = textView2;
    }

    @NonNull
    public static a1 a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new a1(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static a1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_light_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f52113a;
    }
}
