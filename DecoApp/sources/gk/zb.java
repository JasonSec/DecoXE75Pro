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

public final class zb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86881a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86882b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f86883c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f86884d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f86885e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f86886f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f86887g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f86888h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPUnderlineButton f86889i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f86890j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f86891k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f86892l;

    private zb(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TPTextViewDrawable tPTextViewDrawable6, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextViewDrawable tPTextViewDrawable7, @NonNull g gVar, @NonNull Button button) {
        this.f86881a = constraintLayout;
        this.f86882b = textView;
        this.f86883c = tPTextViewDrawable;
        this.f86884d = tPTextViewDrawable2;
        this.f86885e = tPTextViewDrawable3;
        this.f86886f = tPTextViewDrawable4;
        this.f86887g = tPTextViewDrawable5;
        this.f86888h = tPTextViewDrawable6;
        this.f86889i = tPUnderlineButton;
        this.f86890j = tPTextViewDrawable7;
        this.f86891k = gVar;
        this.f86892l = button;
    }

    @NonNull
    public static zb a(@NonNull View view) {
        int i10 = R.id.help_do_following;
        TextView textView = (TextView) d.a(view, R.id.help_do_following);
        if (textView != null) {
            i10 = R.id.help_tips_first;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.help_tips_first);
            if (tPTextViewDrawable != null) {
                i10 = R.id.help_tips_five;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.help_tips_five);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.help_tips_forth;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.help_tips_forth);
                    if (tPTextViewDrawable3 != null) {
                        i10 = R.id.help_tips_second;
                        TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, R.id.help_tips_second);
                        if (tPTextViewDrawable4 != null) {
                            i10 = R.id.help_tips_sixth;
                            TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view, R.id.help_tips_sixth);
                            if (tPTextViewDrawable5 != null) {
                                i10 = R.id.help_tips_third;
                                TPTextViewDrawable tPTextViewDrawable6 = (TPTextViewDrawable) d.a(view, R.id.help_tips_third);
                                if (tPTextViewDrawable6 != null) {
                                    i10 = R.id.link_text_button;
                                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.link_text_button);
                                    if (tPUnderlineButton != null) {
                                        i10 = R.id.title_text_view;
                                        TPTextViewDrawable tPTextViewDrawable7 = (TPTextViewDrawable) d.a(view, R.id.title_text_view);
                                        if (tPTextViewDrawable7 != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view, R.id.toolbar);
                                            if (a10 != null) {
                                                g a11 = g.a(a10);
                                                i10 = R.id.try_again_btn;
                                                Button button = (Button) d.a(view, R.id.try_again_btn);
                                                if (button != null) {
                                                    return new zb((ConstraintLayout) view, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, tPTextViewDrawable5, tPTextViewDrawable6, tPUnderlineButton, tPTextViewDrawable7, a11, button);
                                                }
                                            }
                                        }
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
    public static zb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_found_no_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86881a;
    }
}
