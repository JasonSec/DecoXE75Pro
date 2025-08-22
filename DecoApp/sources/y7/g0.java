package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35361a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f35362b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f35363c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f35364d;

    private g0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f35361a = constraintLayout;
        this.f35362b = button;
        this.f35363c = textView;
        this.f35364d = tPTextView;
    }

    @NonNull
    public static g0 a(@NonNull View view) {
        int i10 = c.b.btn_got_it;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.b.tv_enter_rule;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.b.tv_title;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    return new g0((ConstraintLayout) view, button, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_port_triggering_multiple_ports_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35361a;
    }
}
