package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.qos.dpi.c;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f48391a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48392b;

    private b(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.f48391a = linearLayout;
        this.f48392b = textView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = c.C0337c.title;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            return new b((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.dialog_alert_custom_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f48391a;
    }
}
