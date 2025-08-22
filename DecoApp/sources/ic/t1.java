package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class t1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66827a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66828b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66829c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66830d;

    private t1(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2) {
        this.f66827a = constraintLayout;
        this.f66828b = imageView;
        this.f66829c = textView;
        this.f66830d = imageView2;
    }

    @NonNull
    public static t1 a(@NonNull View view) {
        int i10 = c.i.back_icon;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.content_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.i.drag_icon;
                ImageView imageView2 = (ImageView) d.a(view, i10);
                if (imageView2 != null) {
                    return new t1((ConstraintLayout) view, imageView, textView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_list_item_grid_list_cardview_monitor_module, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66827a;
    }
}
