package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class x0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f66896a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LottieAnimationView f66897b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f66898c;

    private x0(@NonNull LinearLayout linearLayout, @NonNull LottieAnimationView lottieAnimationView, @NonNull TextView textView) {
        this.f66896a = linearLayout;
        this.f66897b = lottieAnimationView;
        this.f66898c = textView;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        int i10 = c.i.lottie_anim_view;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) d.a(view, i10);
        if (lottieAnimationView != null) {
            i10 = c.i.text;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                return new x0((LinearLayout) view, lottieAnimationView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_home_tab_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f66896a;
    }
}
