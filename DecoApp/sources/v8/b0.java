package v8;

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
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52120a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f52121b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f52122c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52123d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialToolbar f52124e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f52125f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f52126g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f52127h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f52128i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f52129j;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull MaterialToolbar materialToolbar, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextViewDrawable tPTextViewDrawable5) {
        this.f52120a = constraintLayout;
        this.f52121b = appBarLayout;
        this.f52122c = button;
        this.f52123d = imageView;
        this.f52124e = materialToolbar;
        this.f52125f = tPTextViewDrawable;
        this.f52126g = tPTextViewDrawable2;
        this.f52127h = tPTextViewDrawable3;
        this.f52128i = tPTextViewDrawable4;
        this.f52129j = tPTextViewDrawable5;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.e.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.e.btn_done;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.e.iv_bg;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.e.toolbar;
                    MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                    if (materialToolbar != null) {
                        i10 = c.e.user_guide1;
                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
                        if (tPTextViewDrawable != null) {
                            i10 = c.e.user_guide2;
                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                            if (tPTextViewDrawable2 != null) {
                                i10 = c.e.user_guide3;
                                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                                if (tPTextViewDrawable3 != null) {
                                    i10 = c.e.user_guide4;
                                    TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, i10);
                                    if (tPTextViewDrawable4 != null) {
                                        i10 = c.e.user_guide5;
                                        TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view, i10);
                                        if (tPTextViewDrawable5 != null) {
                                            return new b0((ConstraintLayout) view, appBarLayout, button, imageView, materialToolbar, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, tPTextViewDrawable5);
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
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_light_strip_user_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52120a;
    }
}
