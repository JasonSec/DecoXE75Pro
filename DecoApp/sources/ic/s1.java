package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class s1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f66753a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66754b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66755c;

    private s1(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f66753a = linearLayout;
        this.f66754b = textView;
        this.f66755c = textView2;
    }

    @NonNull
    public static s1 a(@NonNull View view) {
        int i10 = c.i.info;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.i.port;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                return new s1((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_layout_wifi_info_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f66753a;
    }
}
