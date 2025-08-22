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

public final class b1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f66265a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66266b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66267c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66268d;

    private b1(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f66265a = tPConstraintCardView;
        this.f66266b = textView;
        this.f66267c = textView2;
        this.f66268d = textView3;
    }

    @NonNull
    public static b1 a(@NonNull View view) {
        int i10 = c.i.tv_location;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.i.tv_mac;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.i.tv_manufacture;
                TextView textView3 = (TextView) d.a(view, i10);
                if (textView3 != null) {
                    return new b1((TPConstraintCardView) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_item_mac_lookup_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f66265a;
    }
}
