package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class g1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f66412a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66413b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66414c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66415d;

    private g1(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f66412a = tPConstraintCardView;
        this.f66413b = textView;
        this.f66414c = textView2;
        this.f66415d = textView3;
    }

    @NonNull
    public static g1 a(@NonNull View view) {
        int i10 = c.i.tv_ip;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.i.tv_isp;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.i.tv_location;
                TextView textView3 = (TextView) d.a(view, i10);
                if (textView3 != null) {
                    return new g1((TPConstraintCardView) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_public_ip_lookup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f66412a;
    }
}
