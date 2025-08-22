package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class o1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f66624a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f66625b;

    private o1(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2) {
        this.f66624a = linearLayout;
        this.f66625b = linearLayout2;
    }

    @NonNull
    public static o1 a(@NonNull View view) {
        int i10 = c.i.item_list;
        LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
        if (linearLayout != null) {
            return new o1((LinearLayout) view, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_layout_popwindow, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f66624a;
    }
}
