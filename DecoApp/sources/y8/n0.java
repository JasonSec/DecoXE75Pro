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
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class n0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53077a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f53078b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53079c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53080d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f53081e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f53082f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53083g;

    private n0(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextField tPTextField, @NonNull ImageView imageView, @NonNull TextView textView3) {
        this.f53077a = constraintLayout;
        this.f53078b = tPIndeterminateProgressButton;
        this.f53079c = textView;
        this.f53080d = textView2;
        this.f53081e = tPTextField;
        this.f53082f = imageView;
        this.f53083g = textView3;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        int i10 = c.d.continue_button;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.d.description_text_view;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.error_tips_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.d.match_code_tf;
                    TPTextField tPTextField = (TPTextField) d.a(view, i10);
                    if (tPTextField != null) {
                        i10 = c.d.navigate_back_image_view;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            i10 = c.d.title_text_view;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                return new n0((ConstraintLayout) view, tPIndeterminateProgressButton, textView, textView2, tPTextField, imageView, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_matter_payload_input, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53077a;
    }
}
