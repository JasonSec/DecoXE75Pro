package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class yj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86722a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86723b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86724c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86725d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86726e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86727f;

    private yj(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f86722a = constraintLayout;
        this.f86723b = textView;
        this.f86724c = textView2;
        this.f86725d = textView3;
        this.f86726e = textView4;
        this.f86727f = textView5;
    }

    @NonNull
    public static yj a(@NonNull View view) {
        int i10 = R.id.first_tips_title_tv;
        TextView textView = (TextView) d.a(view, R.id.first_tips_title_tv);
        if (textView != null) {
            i10 = R.id.first_tips_tv;
            TextView textView2 = (TextView) d.a(view, R.id.first_tips_tv);
            if (textView2 != null) {
                i10 = R.id.second_tips_title_tv;
                TextView textView3 = (TextView) d.a(view, R.id.second_tips_title_tv);
                if (textView3 != null) {
                    i10 = R.id.second_tips_tv;
                    TextView textView4 = (TextView) d.a(view, R.id.second_tips_tv);
                    if (textView4 != null) {
                        i10 = R.id.subtitle_tv;
                        TextView textView5 = (TextView) d.a(view, R.id.subtitle_tv);
                        if (textView5 != null) {
                            return new yj((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static yj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_iot_onboarding_view_stub_reset_tip_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86722a;
    }
}
