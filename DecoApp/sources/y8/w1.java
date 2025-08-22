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

public final class w1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53301a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f53302b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f53303c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f53304d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f53305e;

    private w1(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4) {
        this.f53301a = constraintLayout;
        this.f53302b = tPTextViewDrawable;
        this.f53303c = tPTextViewDrawable2;
        this.f53304d = tPTextViewDrawable3;
        this.f53305e = tPTextViewDrawable4;
    }

    @NonNull
    public static w1 a(@NonNull View view) {
        int i10 = c.d.first_tip_tv;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
        if (tPTextViewDrawable != null) {
            i10 = c.d.fourth_tip_tv;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
            if (tPTextViewDrawable2 != null) {
                i10 = c.d.second_tip_tv;
                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                if (tPTextViewDrawable3 != null) {
                    i10 = c.d.third_tip_tv;
                    TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, i10);
                    if (tPTextViewDrawable4 != null) {
                        return new w1((ConstraintLayout) view, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_securifi_motion_sensor_reset, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53301a;
    }
}
