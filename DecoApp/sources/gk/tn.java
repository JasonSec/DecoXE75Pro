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

public final class tn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85533a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85534b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85535c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85536d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85537e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85538f;

    private tn(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView) {
        this.f85533a = constraintLayout;
        this.f85534b = button;
        this.f85535c = textView;
        this.f85536d = textView2;
        this.f85537e = textView3;
        this.f85538f = tPTextView;
    }

    @NonNull
    public static tn a(@NonNull View view) {
        int i10 = R.id.got_it_btn;
        Button button = (Button) d.a(view, R.id.got_it_btn);
        if (button != null) {
            i10 = R.id.tip1_tv;
            TextView textView = (TextView) d.a(view, R.id.tip1_tv);
            if (textView != null) {
                i10 = R.id.tip2_tv;
                TextView textView2 = (TextView) d.a(view, R.id.tip2_tv);
                if (textView2 != null) {
                    i10 = R.id.tip3_tv;
                    TextView textView3 = (TextView) d.a(view, R.id.tip3_tv);
                    if (textView3 != null) {
                        i10 = R.id.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                        if (tPTextView != null) {
                            return new tn((ConstraintLayout) view, button, textView, textView2, textView3, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_connect_modem_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85533a;
    }
}
