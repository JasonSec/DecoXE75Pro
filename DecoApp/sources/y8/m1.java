package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class m1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53064a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f53065b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53066c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53067d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f53068e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f53069f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f53070g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f53071h;

    private m1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView5) {
        this.f53064a = constraintLayout;
        this.f53065b = textView;
        this.f53066c = textView2;
        this.f53067d = textView3;
        this.f53068e = textView4;
        this.f53069f = constraintLayout2;
        this.f53070g = constraintLayout3;
        this.f53071h = textView5;
    }

    @NonNull
    public static m1 a(@NonNull View view) {
        int i10 = c.d.first_tips_title_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.first_tips_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.d.second_tips_title_tv;
                TextView textView3 = (TextView) d.a(view, i10);
                if (textView3 != null) {
                    i10 = c.d.second_tips_tv;
                    TextView textView4 = (TextView) d.a(view, i10);
                    if (textView4 != null) {
                        i10 = c.d.step1;
                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                        if (constraintLayout != null) {
                            i10 = c.d.step2;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, i10);
                            if (constraintLayout2 != null) {
                                i10 = c.d.subtitle_tv;
                                TextView textView5 = (TextView) d.a(view, i10);
                                if (textView5 != null) {
                                    return new m1((ConstraintLayout) view, textView, textView2, textView3, textView4, constraintLayout, constraintLayout2, textView5);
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
    public static m1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_onboarding_view_stub_reset_tip_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53064a;
    }
}
