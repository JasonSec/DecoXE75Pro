package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class i1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f66463a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66464b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66465c;

    private i1(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f66463a = tPConstraintCardView;
        this.f66464b = imageView;
        this.f66465c = textView;
    }

    @NonNull
    public static i1 a(@NonNull View view) {
        int i10 = c.i.iv_icon;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.tv_label;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new i1((TPConstraintCardView) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_toolkit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f66463a;
    }
}
