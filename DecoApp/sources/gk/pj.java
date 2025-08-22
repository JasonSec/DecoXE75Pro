package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84461a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84462b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f84463c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f84464d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final CircularProgressIndicator f84465e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final LottieAnimationView f84466f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84467g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84468h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f84469i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f84470j;

    private pj(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull Group group, @NonNull CircularProgressIndicator circularProgressIndicator, @NonNull LottieAnimationView lottieAnimationView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f84461a = constraintLayout;
        this.f84462b = button;
        this.f84463c = tPLoadingIndicator;
        this.f84464d = group;
        this.f84465e = circularProgressIndicator;
        this.f84466f = lottieAnimationView;
        this.f84467g = textView;
        this.f84468h = textView2;
        this.f84469i = textView3;
        this.f84470j = textView4;
    }

    @NonNull
    public static pj a(@NonNull View view) {
        int i10 = R.id.btn_bottom_retry_remain;
        Button button = (Button) d.a(view, R.id.btn_bottom_retry_remain);
        if (button != null) {
            i10 = R.id.install_loading_indicator;
            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.install_loading_indicator);
            if (tPLoadingIndicator != null) {
                i10 = R.id.install_progress_group;
                Group group = (Group) d.a(view, R.id.install_progress_group);
                if (group != null) {
                    i10 = R.id.install_progress_indicator;
                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) d.a(view, R.id.install_progress_indicator);
                    if (circularProgressIndicator != null) {
                        i10 = R.id.install_progress_iv;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view, R.id.install_progress_iv);
                        if (lottieAnimationView != null) {
                            i10 = R.id.install_remaining_time_title_tv;
                            TextView textView = (TextView) d.a(view, R.id.install_remaining_time_title_tv);
                            if (textView != null) {
                                i10 = R.id.install_remaining_time_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.install_remaining_time_tv);
                                if (textView2 != null) {
                                    i10 = R.id.install_title_tv;
                                    TextView textView3 = (TextView) d.a(view, R.id.install_title_tv);
                                    if (textView3 != null) {
                                        i10 = R.id.tv_install;
                                        TextView textView4 = (TextView) d.a(view, R.id.tv_install);
                                        if (textView4 != null) {
                                            return new pj((ConstraintLayout) view, button, tPLoadingIndicator, group, circularProgressIndicator, lottieAnimationView, textView, textView2, textView3, textView4);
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
    public static pj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_remain_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84461a;
    }
}
