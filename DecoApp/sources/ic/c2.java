package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.button.MaterialButton;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class c2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f66312a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f66313b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialButton f66314c;

    private c2(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull MaterialButton materialButton) {
        this.f66312a = linearLayout;
        this.f66313b = linearLayout2;
        this.f66314c = materialButton;
    }

    @NonNull
    public static c2 a(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = c.i.next_btn;
        MaterialButton materialButton = (MaterialButton) d.a(view, i10);
        if (materialButton != null) {
            return new c2(linearLayout, linearLayout, materialButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_wifi_interfer_permission_why_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f66312a;
    }
}
