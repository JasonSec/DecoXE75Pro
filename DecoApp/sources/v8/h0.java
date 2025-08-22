package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class h0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52268a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LottieAnimationView f52269b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f52270c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52271d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52272e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52273f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52274g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f52275h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f52276i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52277j;

    private h0(@NonNull ConstraintLayout constraintLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout, @NonNull TextView textView2) {
        this.f52268a = constraintLayout;
        this.f52269b = lottieAnimationView;
        this.f52270c = tPConstraintCardView;
        this.f52271d = textView;
        this.f52272e = imageView;
        this.f52273f = tPConstraintCardView2;
        this.f52274g = imageView2;
        this.f52275h = imageView3;
        this.f52276i = linearLayout;
        this.f52277j = textView2;
    }

    @NonNull
    public static h0 a(@NonNull View view) {
        int i10 = c.e.lock_animation;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view, i10);
        if (lottieAnimationView != null) {
            i10 = c.e.lock_automation_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.e.lock_automation_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.e.lock_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.e.lock_switch_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView2 != null) {
                            i10 = c.e.lock_switch_iv;
                            ImageView imageView2 = (ImageView) d.a(view, i10);
                            if (imageView2 != null) {
                                i10 = c.e.lock_switch_loading_iv;
                                ImageView imageView3 = (ImageView) d.a(view, i10);
                                if (imageView3 != null) {
                                    i10 = c.e.lock_switch_schedule_ll;
                                    LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
                                    if (linearLayout != null) {
                                        i10 = c.e.lock_switch_tv;
                                        TextView textView2 = (TextView) d.a(view, i10);
                                        if (textView2 != null) {
                                            return new h0((ConstraintLayout) view, lottieAnimationView, tPConstraintCardView, textView, imageView, tPConstraintCardView2, imageView2, imageView3, linearLayout, textView2);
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
    public static h0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_smart_client_detail_lock, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52268a;
    }
}
