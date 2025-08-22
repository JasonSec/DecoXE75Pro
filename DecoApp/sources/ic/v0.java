package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.text.TPTextView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class v0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66872a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f66873b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LottieAnimationView f66874c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialButton f66875d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66876e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f66877f;

    private v0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull LottieAnimationView lottieAnimationView, @NonNull MaterialButton materialButton, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f66872a = constraintLayout;
        this.f66873b = imageView;
        this.f66874c = lottieAnimationView;
        this.f66875d = materialButton;
        this.f66876e = textView;
        this.f66877f = tPTextView;
    }

    @NonNull
    public static v0 a(@NonNull View view) {
        int i10 = c.i.iv_img;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.i.lottie_anim_view;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view, i10);
            if (lottieAnimationView != null) {
                i10 = c.i.next_btn;
                MaterialButton materialButton = (MaterialButton) d.a(view, i10);
                if (materialButton != null) {
                    i10 = c.i.tv_content;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.i.tv_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new v0((ConstraintLayout) view, imageView, lottieAnimationView, materialButton, textView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_guide_second, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66872a;
    }
}
