package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53318a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f53319b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f53320c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53321d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f53322e;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f53318a = constraintLayout;
        this.f53319b = imageView;
        this.f53320c = button;
        this.f53321d = textView;
        this.f53322e = textView2;
    }

    @NonNull
    public static y a(@NonNull View view) {
        int i10 = c.d.device_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.finish_button;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.d.iot_onboarding_success_content;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.iot_onboarding_success_title;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        return new y((ConstraintLayout) view, imageView, button, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_onboarding_success, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53318a;
    }
}
