package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class j1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52983a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52984b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52985c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52986d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52987e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52988f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f52989g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f52990h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52991i;

    private j1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView5) {
        this.f52983a = constraintLayout;
        this.f52984b = textView;
        this.f52985c = textView2;
        this.f52986d = imageView;
        this.f52987e = textView3;
        this.f52988f = textView4;
        this.f52989g = constraintLayout2;
        this.f52990h = constraintLayout3;
        this.f52991i = textView5;
    }

    @NonNull
    public static j1 a(@NonNull View view) {
        int i10 = c.d.first_tips_title_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.first_tips_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.d.iv_light_strip_off;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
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
                                        return new j1((ConstraintLayout) view, textView, textView2, imageView, textView3, textView4, constraintLayout, constraintLayout2, textView5);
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
    public static j1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_iot_onboarding_light_strip_view_stub_reset_tip_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52983a;
    }
}
