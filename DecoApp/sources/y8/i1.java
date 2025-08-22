package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class i1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52971a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f52972b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f52973c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f52974d;

    private i1(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3) {
        this.f52971a = constraintLayout;
        this.f52972b = tPTextViewDrawable;
        this.f52973c = tPTextViewDrawable2;
        this.f52974d = tPTextViewDrawable3;
    }

    @NonNull
    public static i1 a(@NonNull View view) {
        int i10 = c.d.helpful_tips_one;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
        if (tPTextViewDrawable != null) {
            i10 = c.d.helpful_tips_three;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
            if (tPTextViewDrawable2 != null) {
                i10 = c.d.helpful_tips_two;
                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                if (tPTextViewDrawable3 != null) {
                    return new i1((ConstraintLayout) view, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_install_guide_help_tips_bulb_tapo, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52971a;
    }
}
