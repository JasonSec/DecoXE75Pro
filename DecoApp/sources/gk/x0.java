package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class x0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86315a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86316b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86317c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f86318d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Layer f86319e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86320f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86321g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f86322h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86323i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86324j;

    private x0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Layer layer, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f86315a = constraintLayout;
        this.f86316b = textView;
        this.f86317c = tPIndeterminateProgressButton;
        this.f86318d = tPUnderlineButton;
        this.f86319e = layer;
        this.f86320f = textView2;
        this.f86321g = textView3;
        this.f86322h = imageView;
        this.f86323i = textView4;
        this.f86324j = textView5;
    }

    @NonNull
    public static x0 a(@NonNull View view) {
        int i10 = R.id.activate_title;
        TextView textView = (TextView) d.a(view, R.id.activate_title);
        if (textView != null) {
            i10 = R.id.btn_activated_login;
            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.btn_activated_login);
            if (tPIndeterminateProgressButton != null) {
                i10 = R.id.btn_problem;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_problem);
                if (tPUnderlineButton != null) {
                    i10 = R.id.cl_tips;
                    Layer layer = (Layer) d.a(view, R.id.cl_tips);
                    if (layer != null) {
                        i10 = R.id.email_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.email_tv);
                        if (textView2 != null) {
                            i10 = R.id.guide_tip;
                            TextView textView3 = (TextView) d.a(view, R.id.guide_tip);
                            if (textView3 != null) {
                                i10 = R.id.iv_email;
                                ImageView imageView = (ImageView) d.a(view, R.id.iv_email);
                                if (imageView != null) {
                                    i10 = R.id.not_receive_tip;
                                    TextView textView4 = (TextView) d.a(view, R.id.not_receive_tip);
                                    if (textView4 != null) {
                                        i10 = R.id.sent_tips;
                                        TextView textView5 = (TextView) d.a(view, R.id.sent_tips);
                                        if (textView5 != null) {
                                            return new x0((ConstraintLayout) view, textView, tPIndeterminateProgressButton, tPUnderlineButton, layer, textView2, textView3, imageView, textView4, textView5);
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
    public static x0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_check_mailbox, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86315a;
    }
}
