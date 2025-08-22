package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class t1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53239a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f53240b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f53241c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f53242d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialToolbar f53243e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f53244f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f53245g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f53246h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f53247i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f53248j;

    private t1(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull MaterialToolbar materialToolbar, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextViewDrawable tPTextViewDrawable5) {
        this.f53239a = constraintLayout;
        this.f53240b = appBarLayout;
        this.f53241c = button;
        this.f53242d = imageView;
        this.f53243e = materialToolbar;
        this.f53244f = tPTextViewDrawable;
        this.f53245g = tPTextViewDrawable2;
        this.f53246h = tPTextViewDrawable3;
        this.f53247i = tPTextViewDrawable4;
        this.f53248j = tPTextViewDrawable5;
    }

    @NonNull
    public static t1 a(@NonNull View view) {
        int i10 = c.d.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.d.btn_done;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.d.iv_bg;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.d.toolbar;
                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                    if (materialToolbar != null) {
                        i10 = c.d.user_guide1;
                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
                        if (tPTextViewDrawable != null) {
                            i10 = c.d.user_guide2;
                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                            if (tPTextViewDrawable2 != null) {
                                i10 = c.d.user_guide3;
                                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                                if (tPTextViewDrawable3 != null) {
                                    i10 = c.d.user_guide4;
                                    TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, i10);
                                    if (tPTextViewDrawable4 != null) {
                                        i10 = c.d.user_guide5;
                                        TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view, i10);
                                        if (tPTextViewDrawable5 != null) {
                                            return new t1((ConstraintLayout) view, appBarLayout, button, imageView, materialToolbar, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, tPTextViewDrawable5);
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
    public static t1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_light_strip_user_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53239a;
    }
}
