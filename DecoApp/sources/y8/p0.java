package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class p0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53135a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f53136b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final AppBarLayout f53137c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53138d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialToolbar f53139e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f53140f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f53141g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f53142h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f53143i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f53144j;

    private p0(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull AppBarLayout appBarLayout, @NonNull TextView textView, @NonNull MaterialToolbar materialToolbar, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TextView textView2, @NonNull Button button) {
        this.f53135a = constraintLayout;
        this.f53136b = tPTextViewDrawable;
        this.f53137c = appBarLayout;
        this.f53138d = textView;
        this.f53139e = materialToolbar;
        this.f53140f = tPUnderlineButton;
        this.f53141g = tPTextViewDrawable2;
        this.f53142h = tPTextViewDrawable3;
        this.f53143i = textView2;
        this.f53144j = button;
    }

    @NonNull
    public static p0 a(@NonNull View view) {
        int i10 = c.d.first_tip_tv;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
        if (tPTextViewDrawable != null) {
            i10 = c.d.inner_appbar;
            AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
            if (appBarLayout != null) {
                i10 = c.d.inner_title_text_view;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.inner_toolbar;
                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                    if (materialToolbar != null) {
                        i10 = c.d.link_text_button;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                        if (tPUnderlineButton != null) {
                            i10 = c.d.second_tip_tv;
                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                            if (tPTextViewDrawable2 != null) {
                                i10 = c.d.third_tip_tv;
                                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                                if (tPTextViewDrawable3 != null) {
                                    i10 = c.d.tip_text_view;
                                    TextView textView2 = (TextView) d.a(view, i10);
                                    if (textView2 != null) {
                                        i10 = c.d.try_again_btn;
                                        Button button = (Button) d.a(view, i10);
                                        if (button != null) {
                                            return new p0((ConstraintLayout) view, tPTextViewDrawable, appBarLayout, textView, materialToolbar, tPUnderlineButton, tPTextViewDrawable2, tPTextViewDrawable3, textView2, button);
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
    public static p0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_matter_unable_connect, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53135a;
    }
}
