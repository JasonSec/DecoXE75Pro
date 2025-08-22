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

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35304a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f35305b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f35306c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f35307d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f35308e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f35309f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f35310g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f35311h;

    private c0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPTextView tPTextView) {
        this.f35304a = constraintLayout;
        this.f35305b = button;
        this.f35306c = textView;
        this.f35307d = textView2;
        this.f35308e = textView3;
        this.f35309f = textView4;
        this.f35310g = textView5;
        this.f35311h = tPTextView;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        int i10 = c.b.btn_got_it;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.b.tv_enter_rule;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.b.tv_note;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.b.tv_note1;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.b.tv_note2;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            i10 = c.b.tv_note3;
                            TextView textView5 = (TextView) d.a(view, i10);
                            if (textView5 != null) {
                                i10 = c.b.tv_title;
                                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                if (tPTextView != null) {
                                    return new c0((ConstraintLayout) view, button, textView, textView2, textView3, textView4, textView5, tPTextView);
                                }
                            }
                        }
                    }
                }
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
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_sheet_port_forwarding_multiple_ports_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35304a;
    }
}
