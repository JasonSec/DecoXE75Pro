package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86268a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86269b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f86270c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86271d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f86272e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86273f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f86274g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86275h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f86276i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86277j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f86278k;

    private wq(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull ImageView imageView3, @NonNull TextView textView4, @NonNull ImageView imageView4) {
        this.f86268a = constraintLayout;
        this.f86269b = button;
        this.f86270c = tPUnderlineButton;
        this.f86271d = textView;
        this.f86272e = imageView;
        this.f86273f = textView2;
        this.f86274g = imageView2;
        this.f86275h = textView3;
        this.f86276i = imageView3;
        this.f86277j = textView4;
        this.f86278k = imageView4;
    }

    @NonNull
    public static wq a(@NonNull View view) {
        int i10 = R.id.btn_got_it;
        Button button = (Button) d.a(view, R.id.btn_got_it);
        if (button != null) {
            i10 = R.id.btn_problem;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_problem);
            if (tPUnderlineButton != null) {
                i10 = R.id.step_four;
                TextView textView = (TextView) d.a(view, R.id.step_four);
                if (textView != null) {
                    i10 = R.id.step_four_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.step_four_iv);
                    if (imageView != null) {
                        i10 = R.id.step_one;
                        TextView textView2 = (TextView) d.a(view, R.id.step_one);
                        if (textView2 != null) {
                            i10 = R.id.step_one_iv;
                            ImageView imageView2 = (ImageView) d.a(view, R.id.step_one_iv);
                            if (imageView2 != null) {
                                i10 = R.id.step_three;
                                TextView textView3 = (TextView) d.a(view, R.id.step_three);
                                if (textView3 != null) {
                                    i10 = R.id.step_three_iv;
                                    ImageView imageView3 = (ImageView) d.a(view, R.id.step_three_iv);
                                    if (imageView3 != null) {
                                        i10 = R.id.step_two;
                                        TextView textView4 = (TextView) d.a(view, R.id.step_two);
                                        if (textView4 != null) {
                                            i10 = R.id.step_two_iv;
                                            ImageView imageView4 = (ImageView) d.a(view, R.id.step_two_iv);
                                            if (imageView4 != null) {
                                                return new wq((ConstraintLayout) view, button, tPUnderlineButton, textView, imageView, textView2, imageView2, textView3, imageView3, textView4, imageView4);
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
    public static wq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_not_receive_email_problem, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86268a;
    }
}
