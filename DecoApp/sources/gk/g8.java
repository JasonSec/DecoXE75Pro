package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f82045a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82046b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageButton f82047c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82048d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82049e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82050f;

    private g8(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ImageButton imageButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f82045a = tPConstraintCardView;
        this.f82046b = imageView;
        this.f82047c = imageButton;
        this.f82048d = textView;
        this.f82049e = textView2;
        this.f82050f = textView3;
    }

    @NonNull
    public static g8 a(@NonNull View view) {
        int i10 = R.id.ab_test_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.ab_test_iv);
        if (imageView != null) {
            i10 = R.id.close_iv;
            ImageButton imageButton = (ImageButton) d.a(view, R.id.close_iv);
            if (imageButton != null) {
                i10 = R.id.home_shield_trial_content_tv;
                TextView textView = (TextView) d.a(view, R.id.home_shield_trial_content_tv);
                if (textView != null) {
                    i10 = R.id.home_shield_trial_time_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.home_shield_trial_time_tv);
                    if (textView2 != null) {
                        i10 = R.id.home_shield_trial_title_tv;
                        TextView textView3 = (TextView) d.a(view, R.id.home_shield_trial_title_tv);
                        if (textView3 != null) {
                            return new g8((TPConstraintCardView) view, imageView, imageButton, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_ab_test_trial_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f82045a;
    }
}
