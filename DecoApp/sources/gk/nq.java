package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83961a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f83962b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83963c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83964d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f83965e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f83966f;

    private nq(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f83961a = constraintLayout;
        this.f83962b = tPUnderlineButton;
        this.f83963c = imageView;
        this.f83964d = textView;
        this.f83965e = tPTextView;
        this.f83966f = button;
    }

    @NonNull
    public static nq a(@NonNull View view) {
        int i10 = R.id.cancel_btn;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.cancel_btn);
        if (tPUnderlineButton != null) {
            i10 = R.id.turn_off_2fa_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.turn_off_2fa_iv);
            if (imageView != null) {
                i10 = R.id.turn_off_2fa_tip;
                TextView textView = (TextView) d.a(view, R.id.turn_off_2fa_tip);
                if (textView != null) {
                    i10 = R.id.turn_off_2fa_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.turn_off_2fa_title);
                    if (tPTextView != null) {
                        i10 = R.id.turn_off_btn;
                        Button button = (Button) d.a(view, R.id.turn_off_btn);
                        if (button != null) {
                            return new nq((ConstraintLayout) view, tPUnderlineButton, imageView, textView, tPTextView, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static nq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mfa_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83961a;
    }
}
