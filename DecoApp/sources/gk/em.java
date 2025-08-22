package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class em implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81680a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81681b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81682c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81683d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f81684e;

    private em(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f81680a = constraintLayout;
        this.f81681b = button;
        this.f81682c = textView;
        this.f81683d = textView2;
        this.f81684e = tPUnderlineButton;
    }

    @NonNull
    public static em a(@NonNull View view) {
        int i10 = R.id.avs_action_btn;
        Button button = (Button) d.a(view, R.id.avs_action_btn);
        if (button != null) {
            i10 = R.id.avs_amazon_mark_text;
            TextView textView = (TextView) d.a(view, R.id.avs_amazon_mark_text);
            if (textView != null) {
                i10 = R.id.avs_guide_note_tv;
                TextView textView2 = (TextView) d.a(view, R.id.avs_guide_note_tv);
                if (textView2 != null) {
                    i10 = R.id.avs_sign_in_later_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.avs_sign_in_later_tv);
                    if (tPUnderlineButton != null) {
                        return new em((ConstraintLayout) view, button, textView, textView2, tPUnderlineButton);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static em c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static em d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_avs_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81680a;
    }
}
