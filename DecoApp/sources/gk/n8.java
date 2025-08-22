package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class n8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83854a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f83855b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f83856c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f83857d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83858e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f83859f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f83860g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f83861h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83862i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPIndeterminateProgressButton f83863j;

    private n8(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull g gVar, @NonNull Button button, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button2, @NonNull TextView textView2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton) {
        this.f83854a = constraintLayout;
        this.f83855b = barrier;
        this.f83856c = gVar;
        this.f83857d = button;
        this.f83858e = textView;
        this.f83859f = imageView;
        this.f83860g = tPUnderlineButton;
        this.f83861h = button2;
        this.f83862i = textView2;
        this.f83863j = tPIndeterminateProgressButton;
    }

    @NonNull
    public static n8 a(@NonNull View view) {
        int i10 = R.id.barrier;
        Barrier barrier = (Barrier) d.a(view, R.id.barrier);
        if (barrier != null) {
            i10 = R.id.toolbar;
            View a10 = d.a(view, R.id.toolbar);
            if (a10 != null) {
                g a11 = g.a(a10);
                i10 = R.id.touch_id_complete_btn;
                Button button = (Button) d.a(view, R.id.touch_id_complete_btn);
                if (button != null) {
                    i10 = R.id.touch_id_description_tv;
                    TextView textView = (TextView) d.a(view, R.id.touch_id_description_tv);
                    if (textView != null) {
                        i10 = R.id.touch_id_iv;
                        ImageView imageView = (ImageView) d.a(view, R.id.touch_id_iv);
                        if (imageView != null) {
                            i10 = R.id.touch_id_later_btn;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.touch_id_later_btn);
                            if (tPUnderlineButton != null) {
                                i10 = R.id.touch_id_not_now_btn;
                                Button button2 = (Button) d.a(view, R.id.touch_id_not_now_btn);
                                if (button2 != null) {
                                    i10 = R.id.touch_id_title_tv;
                                    TextView textView2 = (TextView) d.a(view, R.id.touch_id_title_tv);
                                    if (textView2 != null) {
                                        i10 = R.id.touch_id_turn_on_btn;
                                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.touch_id_turn_on_btn);
                                        if (tPIndeterminateProgressButton != null) {
                                            return new n8((ConstraintLayout) view, barrier, a11, button, textView, imageView, tPUnderlineButton, button2, textView2, tPIndeterminateProgressButton);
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
    public static n8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_biometric_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83854a;
    }
}
