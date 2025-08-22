package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f52141a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52142b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52143c;

    private c0(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f52141a = tPConstraintCardView;
        this.f52142b = textView;
        this.f52143c = textView2;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        int i10 = c.e.red_emergency_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.red_emergency_tv_help_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                return new c0((TPConstraintCardView) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_base_red_emergency, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f52141a;
    }
}
