package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f52301a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f52302b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52303c;

    private j(@NonNull LinearLayout linearLayout, @NonNull TPTextField tPTextField, @NonNull TextView textView) {
        this.f52301a = linearLayout;
        this.f52302b = tPTextField;
        this.f52303c = textView;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i10 = c.e.edit_length;
        TPTextField tPTextField = (TPTextField) d.a(view, i10);
        if (tPTextField != null) {
            i10 = c.e.edit_length_tips;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new j((LinearLayout) view, tPTextField, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_smart_client_light_strip_length, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f52301a;
    }
}
