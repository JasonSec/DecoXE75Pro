package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.advanced.ecomode.c;
import t1.c;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f33309a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f33310b;

    private e(@NonNull TextView textView, @NonNull TextView textView2) {
        this.f33309a = textView;
        this.f33310b = textView2;
    }

    @NonNull
    public static e a(@NonNull View view) {
        if (view != null) {
            TextView textView = (TextView) view;
            return new e(textView, textView);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_eco_mode_section, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TextView getRoot() {
        return this.f33309a;
    }
}
