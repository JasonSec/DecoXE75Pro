package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class f1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66400a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f66401b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66402c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66403d;

    private f1(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f66400a = constraintLayout;
        this.f66401b = view;
        this.f66402c = textView;
        this.f66403d = textView2;
    }

    @NonNull
    public static f1 a(@NonNull View view) {
        int i10 = c.i.host_divider;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.i.tv_port;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.i.tv_port_desc;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new f1((ConstraintLayout) view, a10, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_port_scan_footer, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66400a;
    }
}
