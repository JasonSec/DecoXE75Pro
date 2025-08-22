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

public final class o1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53114a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f53115b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f53116c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f53117d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f53118e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53119f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53120g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f53121h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f53122i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f53123j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f53124k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f53125l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f53126m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ConstraintLayout f53127n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f53128o;

    private o1(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4, @NonNull ConstraintLayout constraintLayout5) {
        this.f53114a = constraintLayout;
        this.f53115b = tPTextViewDrawable;
        this.f53116c = tPTextViewDrawable2;
        this.f53117d = tPTextViewDrawable3;
        this.f53118e = tPTextViewDrawable4;
        this.f53119f = textView;
        this.f53120g = textView2;
        this.f53121h = textView3;
        this.f53122i = textView4;
        this.f53123j = textView5;
        this.f53124k = textView6;
        this.f53125l = constraintLayout2;
        this.f53126m = constraintLayout3;
        this.f53127n = constraintLayout4;
        this.f53128o = constraintLayout5;
    }

    @NonNull
    public static o1 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.helpful_dot_four;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, i10);
        if (tPTextViewDrawable != null) {
            i10 = c.d.helpful_dot_one;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, i10);
            if (tPTextViewDrawable2 != null) {
                i10 = c.d.helpful_dot_three;
                TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, i10);
                if (tPTextViewDrawable3 != null) {
                    i10 = c.d.helpful_dot_two;
                    TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view2, i10);
                    if (tPTextViewDrawable4 != null) {
                        i10 = c.d.helpful_tips_four;
                        TextView textView = (TextView) d.a(view2, i10);
                        if (textView != null) {
                            i10 = c.d.helpful_tips_one;
                            TextView textView2 = (TextView) d.a(view2, i10);
                            if (textView2 != null) {
                                i10 = c.d.helpful_tips_one_title;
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
                                                            i10 = c.d.step4;
                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) d.a(view2, i10);
                                                            if (constraintLayout4 != null) {
                                                                return new o1((ConstraintLayout) view2, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, textView, textView2, textView3, textView4, textView5, textView6, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_wire_in_guide_safety_info_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53114a;
    }
}
