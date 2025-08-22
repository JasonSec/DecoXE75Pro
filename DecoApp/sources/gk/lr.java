package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83585a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83586b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f83587c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83588d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83589e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83590f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f83591g;

    private lr(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTextView tPTextView) {
        this.f83585a = constraintLayout;
        this.f83586b = textView;
        this.f83587c = button;
        this.f83588d = textView2;
        this.f83589e = textView3;
        this.f83590f = textView4;
        this.f83591g = tPTextView;
    }

    @NonNull
    public static lr a(@NonNull View view) {
        int i10 = R.id.enter_rule;
        TextView textView = (TextView) d.a(view, R.id.enter_rule);
        if (textView != null) {
            i10 = R.id.got_it_btn;
            Button button = (Button) d.a(view, R.id.got_it_btn);
            if (button != null) {
                i10 = R.id.note1;
                TextView textView2 = (TextView) d.a(view, R.id.note1);
                if (textView2 != null) {
                    i10 = R.id.note2;
                    TextView textView3 = (TextView) d.a(view, R.id.note2);
                    if (textView3 != null) {
                        i10 = R.id.note_tv;
                        TextView textView4 = (TextView) d.a(view, R.id.note_tv);
                        if (textView4 != null) {
                            i10 = R.id.title;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title);
                            if (tPTextView != null) {
                                return new lr((ConstraintLayout) view, textView, button, textView2, textView3, textView4, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_port_forwarding_multiple_ports_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83585a;
    }
}
