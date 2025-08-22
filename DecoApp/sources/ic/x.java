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
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66892a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LottieAnimationView f66893b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f66894c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66895d;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f66892a = constraintLayout;
        this.f66893b = lottieAnimationView;
        this.f66894c = imageView;
        this.f66895d = textView;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = c.i.back_anim;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view, i10);
        if (lottieAnimationView != null) {
            i10 = c.i.back_img;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.i.result_text;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new x((ConstraintLayout) view, lottieAnimationView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_dialog_game_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66892a;
    }
}
