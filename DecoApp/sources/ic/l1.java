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

public final class l1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f66542a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66543b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66544c;

    private l1(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f66542a = linearLayout;
        this.f66543b = textView;
        this.f66544c = textView2;
    }

    @NonNull
    public static l1 a(@NonNull View view) {
        int i10 = c.i.dlg_chose_album;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.i.dlg_take_photo;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                return new l1((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_layout_change_icon_dlg, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f66542a;
    }
}
