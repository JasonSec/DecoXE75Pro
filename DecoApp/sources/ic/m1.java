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

public final class m1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66564a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f66565b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66566c;

    private m1(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TextView textView) {
        this.f66564a = constraintLayout;
        this.f66565b = view;
        this.f66566c = textView;
    }

    @NonNull
    public static m1 a(@NonNull View view) {
        int i10 = c.i.background_view;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.i.index_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new m1((ConstraintLayout) view, a10, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_layout_dirty_level_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66564a;
    }
}
