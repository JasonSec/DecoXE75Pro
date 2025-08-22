package gk;

import a7.g;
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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ea implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81601a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f81602b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f81603c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f81604d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f81605e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81606f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81607g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81608h;

    private ea(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f81601a = constraintLayout;
        this.f81602b = tPUnderlineButton;
        this.f81603c = gVar;
        this.f81604d = button;
        this.f81605e = imageView;
        this.f81606f = textView;
        this.f81607g = textView2;
        this.f81608h = textView3;
    }

    @NonNull
    public static ea a(@NonNull View view) {
        int i10 = R.id.maybe_later_btn;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.maybe_later_btn);
        if (tPUnderlineButton != null) {
            i10 = R.id.toolbar;
            View a10 = d.a(view, R.id.toolbar);
            if (a10 != null) {
                g a11 = g.a(a10);
                i10 = R.id.turn_on_2fa_btn;
                Button button = (Button) d.a(view, R.id.turn_on_2fa_btn);
                if (button != null) {
                    i10 = R.id.turn_on_2fa_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.turn_on_2fa_iv);
                    if (imageView != null) {
                        i10 = R.id.turn_on_2fa_tip1;
                        TextView textView = (TextView) d.a(view, R.id.turn_on_2fa_tip1);
                        if (textView != null) {
                            i10 = R.id.turn_on_2fa_tip2;
                            TextView textView2 = (TextView) d.a(view, R.id.turn_on_2fa_tip2);
                            if (textView2 != null) {
                                i10 = R.id.turn_on_2fa_title;
                                TextView textView3 = (TextView) d.a(view, R.id.turn_on_2fa_title);
                                if (textView3 != null) {
                                    return new ea((ConstraintLayout) view, tPUnderlineButton, a11, button, imageView, textView, textView2, textView3);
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
    public static ea c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ea d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_login_security_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81601a;
    }
}
