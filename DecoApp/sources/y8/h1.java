package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.text.TPTextViewDrawable;
import t1.c;
import t1.d;

public final class h1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52923a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f52924b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f52925c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f52926d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52927e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52928f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52929g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52930h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52931i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52932j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f52933k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f52934l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f52935m;

    private h1(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4) {
        this.f52923a = constraintLayout;
        this.f52924b = tPTextViewDrawable;
        this.f52925c = tPTextViewDrawable2;
        this.f52926d = tPTextViewDrawable3;
        this.f52927e = textView;
        this.f52928f = textView2;
        this.f52929g = textView3;
        this.f52930h = textView4;
        this.f52931i = textView5;
        this.f52932j = textView6;
        this.f52933k = constraintLayout2;
        this.f52934l = constraintLayout3;
        this.f52935m = constraintLayout4;
    }

    @NonNull
    public static h1 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.helpful_dot_one;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, i10);
        if (tPTextViewDrawable != null) {
            i10 = c.d.helpful_dot_three;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, i10);
            if (tPTextViewDrawable2 != null) {
                i10 = c.d.helpful_dot_two;
                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, i10);
                if (tPTextViewDrawable3 != null) {
                    i10 = c.d.helpful_tips_one;
                    TextView textView = (TextView) d.a(view2, i10);
                    if (textView != null) {
                        i10 = c.d.helpful_tips_one_title;
                        TextView textView2 = (TextView) d.a(view2, i10);
                        if (textView2 != null) {
                            i10 = c.d.helpful_tips_three;
                            TextView textView3 = (TextView) d.a(view2, i10);
                            if (textView3 != null) {
                                i10 = c.d.helpful_tips_three_title;
                                TextView textView4 = (TextView) d.a(view2, i10);
                                if (textView4 != null) {
                                    i10 = c.d.helpful_tips_two;
                                    TextView textView5 = (TextView) d.a(view2, i10);
                                    if (textView5 != null) {
                                        i10 = c.d.helpful_tips_two_title;
                                        TextView textView6 = (TextView) d.a(view2, i10);
                                        if (textView6 != null) {
                                            i10 = c.d.step1;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                            if (constraintLayout != null) {
                                                i10 = c.d.step2;
                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                                if (constraintLayout2 != null) {
                                                    i10 = c.d.step3;
                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, i10);
                                                    if (constraintLayout3 != null) {
                                                        return new h1((ConstraintLayout) view2, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, textView, textView2, textView3, textView4, textView5, textView6, constraintLayout, constraintLayout2, constraintLayout3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_install_guide_help_tips_bulb, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52923a;
    }
}
