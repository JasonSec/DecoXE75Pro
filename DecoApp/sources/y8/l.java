package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53016a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f53017b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f53018c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53019d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f53020e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPIndeterminateProgressButton f53021f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53022g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f53023h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPUnderlineButton f53024i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f53025j;

    private l(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView3, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView4) {
        this.f53016a = constraintLayout;
        this.f53017b = linearLayout;
        this.f53018c = imageView;
        this.f53019d = textView;
        this.f53020e = textView2;
        this.f53021f = tPIndeterminateProgressButton;
        this.f53022g = textView3;
        this.f53023h = button;
        this.f53024i = tPUnderlineButton;
        this.f53025j = textView4;
    }

    @NonNull
    public static l a(@NonNull View view) {
        int i10 = c.d.button_ly;
        LinearLayout linearLayout = (LinearLayout) d.a(view, i10);
        if (linearLayout != null) {
            i10 = c.d.describe_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.d.describe_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.first_tips_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.d.refresh_btn;
                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                        if (tPIndeterminateProgressButton != null) {
                            i10 = c.d.second_tips_tv;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.d.setting_next_btn;
                                Button button = (Button) d.a(view, i10);
                                if (button != null) {
                                    i10 = c.d.skip_tv;
                                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                                    if (tPUnderlineButton != null) {
                                        i10 = c.d.title_tv;
                                        TextView textView4 = (TextView) d.a(view, i10);
                                        if (textView4 != null) {
                                            return new l((ConstraintLayout) view, linearLayout, imageView, textView, textView2, tPIndeterminateProgressButton, textView3, button, tPUnderlineButton, textView4);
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
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_wifi_prepared, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53016a;
    }
}
