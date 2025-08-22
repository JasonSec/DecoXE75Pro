package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import t1.c;
import t1.d;

public final class w0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52543a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52544b;

    private w0(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.f52543a = linearLayout;
        this.f52544b = textView;
    }

    @NonNull
    public static w0 a(@NonNull View view) {
        int i10 = c.e.description_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            return new w0((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_guide_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52543a;
    }
}
