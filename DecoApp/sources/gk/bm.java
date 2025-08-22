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

public final class bm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80797a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80798b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80799c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f80800d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f80801e;

    private bm(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f80797a = constraintLayout;
        this.f80798b = textView;
        this.f80799c = textView2;
        this.f80800d = tPTextView;
        this.f80801e = button;
    }

    @NonNull
    public static bm a(@NonNull View view) {
        int i10 = R.id.afc_outdoor_content_1;
        TextView textView = (TextView) d.a(view, R.id.afc_outdoor_content_1);
        if (textView != null) {
            i10 = R.id.afc_outdoor_content_2;
            TextView textView2 = (TextView) d.a(view, R.id.afc_outdoor_content_2);
            if (textView2 != null) {
                i10 = R.id.afc_outdoor_title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.afc_outdoor_title);
                if (tPTextView != null) {
                    i10 = R.id.turn_on_afc;
                    Button button = (Button) d.a(view, R.id.turn_on_afc);
                    if (button != null) {
                        return new bm((ConstraintLayout) view, textView, textView2, tPTextView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_afc_outdoor_re_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80797a;
    }
}
