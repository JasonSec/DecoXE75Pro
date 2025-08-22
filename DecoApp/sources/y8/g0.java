package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.widget.TPLottieAnimationView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52882a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPLottieAnimationView f52883b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLottieAnimationView f52884c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52885d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f52886e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52887f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f52888g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f52889h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final PAGView f52890i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f52891j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPIndeterminateProgressButton f52892k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f52893l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ViewStub f52894m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52895n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f52896o;

    private g0(@NonNull ConstraintLayout constraintLayout, @NonNull TPLottieAnimationView tPLottieAnimationView, @NonNull TPLottieAnimationView tPLottieAnimationView2, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView2, @NonNull PAGView pAGView, @NonNull Button button, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull Button button2, @NonNull ViewStub viewStub, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f52882a = constraintLayout;
        this.f52883b = tPLottieAnimationView;
        this.f52884c = tPLottieAnimationView2;
        this.f52885d = imageView;
        this.f52886e = linearLayout;
        this.f52887f = textView;
        this.f52888g = tPUnderlineButton;
        this.f52889h = imageView2;
        this.f52890i = pAGView;
        this.f52891j = button;
        this.f52892k = tPIndeterminateProgressButton;
        this.f52893l = button2;
        this.f52894m = viewStub;
        this.f52895n = textView2;
        this.f52896o = textView3;
    }

    @NonNull
    public static g0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.animation_view;
        TPLottieAnimationView tPLottieAnimationView = (TPLottieAnimationView) d.a(view2, i10);
        if (tPLottieAnimationView != null) {
            i10 = c.d.content_animation_view;
            TPLottieAnimationView tPLottieAnimationView2 = (TPLottieAnimationView) d.a(view2, i10);
            if (tPLottieAnimationView2 != null) {
                i10 = c.d.content_iv;
                ImageView imageView = (ImageView) d.a(view2, i10);
                if (imageView != null) {
                    i10 = c.d.content_view_ll;
                    LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                    if (linearLayout != null) {
                        i10 = c.d.description_text_view;
                        TextView textView = (TextView) d.a(view2, i10);
                        if (textView != null) {
                            i10 = c.d.link_text_button;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                            if (tPUnderlineButton != null) {
                                i10 = c.d.navigate_back_image_view;
                                ImageView imageView2 = (ImageView) d.a(view2, i10);
                                if (imageView2 != null) {
                                    i10 = c.d.pag_view;
                                    PAGView pAGView = (PAGView) d.a(view2, i10);
                                    if (pAGView != null) {
                                        i10 = c.d.primary_button;
                                        Button button = (Button) d.a(view2, i10);
                                        if (button != null) {
                                            i10 = c.d.refresh_button;
                                            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, i10);
                                            if (tPIndeterminateProgressButton != null) {
                                                i10 = c.d.second_button;
                                                Button button2 = (Button) d.a(view2, i10);
                                                if (button2 != null) {
                                                    i10 = c.d.tip_content_view_stub;
                                                    ViewStub viewStub = (ViewStub) d.a(view2, i10);
                                                    if (viewStub != null) {
                                                        i10 = c.d.tip_text_view;
                                                        TextView textView2 = (TextView) d.a(view2, i10);
                                                        if (textView2 != null) {
                                                            i10 = c.d.title_text_view;
                                                            TextView textView3 = (TextView) d.a(view2, i10);
                                                            if (textView3 != null) {
                                                                return new g0((ConstraintLayout) view2, tPLottieAnimationView, tPLottieAnimationView2, imageView, linearLayout, textView, tPUnderlineButton, imageView2, pAGView, button, tPIndeterminateProgressButton, button2, viewStub, textView2, textView3);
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
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_animation_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52882a;
    }
}
