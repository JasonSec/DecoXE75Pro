package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ob implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84168a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84169b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f84170c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84171d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f84172e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f84173f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f84174g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f84175h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f84176i;

    private ob(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TextView textView2, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull g gVar, @NonNull Button button) {
        this.f84168a = constraintLayout;
        this.f84169b = textView;
        this.f84170c = tPTextViewDrawable;
        this.f84171d = textView2;
        this.f84172e = tPTextViewDrawable2;
        this.f84173f = tPUnderlineButton;
        this.f84174g = tPTextViewDrawable3;
        this.f84175h = gVar;
        this.f84176i = button;
    }

    @NonNull
    public static ob a(@NonNull View view) {
        int i10 = R.id.help_tips_first;
        TextView textView = (TextView) d.a(view, R.id.help_tips_first);
        if (textView != null) {
            i10 = R.id.help_tips_forth;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.help_tips_forth);
            if (tPTextViewDrawable != null) {
                i10 = R.id.help_tips_second;
                TextView textView2 = (TextView) d.a(view, R.id.help_tips_second);
                if (textView2 != null) {
                    i10 = R.id.help_tips_third;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.help_tips_third);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.link_text_button;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.link_text_button);
                        if (tPUnderlineButton != null) {
                            i10 = R.id.title_text;
                            TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.title_text);
                            if (tPTextViewDrawable3 != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    g a11 = g.a(a10);
                                    i10 = R.id.try_again_btn;
                                    Button button = (Button) d.a(view, R.id.try_again_btn);
                                    if (button != null) {
                                        return new ob((ConstraintLayout) view, textView, tPTextViewDrawable, textView2, tPTextViewDrawable2, tPUnderlineButton, tPTextViewDrawable3, a11, button);
                                    }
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
    public static ob c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ob d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_device_too_far, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84168a;
    }
}
