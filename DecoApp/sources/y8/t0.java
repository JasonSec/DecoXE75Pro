package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class t0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53227a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f53228b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53229c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f53230d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f53231e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f53232f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f53233g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f53234h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f53235i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f53236j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialToolbar f53237k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f53238l;

    private t0(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull MaterialToolbar materialToolbar, @NonNull Button button) {
        this.f53227a = constraintLayout;
        this.f53228b = appBarLayout;
        this.f53229c = textView;
        this.f53230d = imageView;
        this.f53231e = tPTextViewDrawable;
        this.f53232f = tPTextViewDrawable2;
        this.f53233g = tPTextViewDrawable3;
        this.f53234h = tPTextViewDrawable4;
        this.f53235i = textView2;
        this.f53236j = textView3;
        this.f53237k = materialToolbar;
        this.f53238l = button;
    }

    @NonNull
    public static t0 a(@NonNull View view) {
        int i10 = c.d.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.d.contact_us_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.content_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.d.first_tip;
                    TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
                    if (tPTextViewDrawable != null) {
                        i10 = c.d.fourth_tip;
                        TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                        if (tPTextViewDrawable2 != null) {
                            i10 = c.d.second_tip;
                            TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                            if (tPTextViewDrawable3 != null) {
                                i10 = c.d.third_tip;
                                TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, i10);
                                if (tPTextViewDrawable4 != null) {
                                    i10 = c.d.tip_title_tv;
                                    TextView textView2 = (TextView) d.a(view, i10);
                                    if (textView2 != null) {
                                        i10 = c.d.title_text_view;
                                        TextView textView3 = (TextView) d.a(view, i10);
                                        if (textView3 != null) {
                                            i10 = c.d.toolbar;
                                            MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                                            if (materialToolbar != null) {
                                                i10 = c.d.try_again_btn;
                                                Button button = (Button) d.a(view, i10);
                                                if (button != null) {
                                                    return new t0((ConstraintLayout) view, appBarLayout, textView, imageView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, textView2, textView3, materialToolbar, button);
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
    public static t0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_unable_connect_deco_network, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53227a;
    }
}
