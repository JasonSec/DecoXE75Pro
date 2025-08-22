package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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

public final class qp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84814a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f84815b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f84816c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final EditText f84817d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final EditText f84818e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final EditText f84819f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EditText f84820g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final EditText f84821h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final EditText f84822i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final EditText f84823j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPIndeterminateProgressButton f84824k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f84825l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84826m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f84827n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f84828o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f84829p;

    private qp(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull EditText editText, @NonNull EditText editText2, @NonNull EditText editText3, @NonNull EditText editText4, @NonNull EditText editText5, @NonNull EditText editText6, @NonNull EditText editText7, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f84814a = constraintLayout;
        this.f84815b = barrier;
        this.f84816c = tPUnderlineButton;
        this.f84817d = editText;
        this.f84818e = editText2;
        this.f84819f = editText3;
        this.f84820g = editText4;
        this.f84821h = editText5;
        this.f84822i = editText6;
        this.f84823j = editText7;
        this.f84824k = tPIndeterminateProgressButton;
        this.f84825l = textView;
        this.f84826m = textView2;
        this.f84827n = textView3;
        this.f84828o = textView4;
        this.f84829p = textView5;
    }

    @NonNull
    public static qp a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.barrier;
        Barrier barrier = (Barrier) d.a(view2, R.id.barrier);
        if (barrier != null) {
            i10 = R.id.change_via_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.change_via_btn);
            if (tPUnderlineButton != null) {
                i10 = R.id.code_layer;
                EditText editText = (EditText) d.a(view2, R.id.code_layer);
                if (editText != null) {
                    i10 = R.id.code_tv1;
                    EditText editText2 = (EditText) d.a(view2, R.id.code_tv1);
                    if (editText2 != null) {
                        i10 = R.id.code_tv2;
                        EditText editText3 = (EditText) d.a(view2, R.id.code_tv2);
                        if (editText3 != null) {
                            i10 = R.id.code_tv3;
                            EditText editText4 = (EditText) d.a(view2, R.id.code_tv3);
                            if (editText4 != null) {
                                i10 = R.id.code_tv4;
                                EditText editText5 = (EditText) d.a(view2, R.id.code_tv4);
                                if (editText5 != null) {
                                    i10 = R.id.code_tv5;
                                    EditText editText6 = (EditText) d.a(view2, R.id.code_tv5);
                                    if (editText6 != null) {
                                        i10 = R.id.code_tv6;
                                        EditText editText7 = (EditText) d.a(view2, R.id.code_tv6);
                                        if (editText7 != null) {
                                            i10 = R.id.code_verify_btn;
                                            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.code_verify_btn);
                                            if (tPIndeterminateProgressButton != null) {
                                                i10 = R.id.incorrect_password_tv;
                                                TextView textView = (TextView) d.a(view2, R.id.incorrect_password_tv);
                                                if (textView != null) {
                                                    i10 = R.id.resend_code_timer_tv;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.resend_code_timer_tv);
                                                    if (textView2 != null) {
                                                        i10 = R.id.resend_code_tv;
                                                        TextView textView3 = (TextView) d.a(view2, R.id.resend_code_tv);
                                                        if (textView3 != null) {
                                                            i10 = R.id.verification_description;
                                                            TextView textView4 = (TextView) d.a(view2, R.id.verification_description);
                                                            if (textView4 != null) {
                                                                i10 = R.id.verification_title;
                                                                TextView textView5 = (TextView) d.a(view2, R.id.verification_title);
                                                                if (textView5 != null) {
                                                                    return new qp((ConstraintLayout) view2, barrier, tPUnderlineButton, editText, editText2, editText3, editText4, editText5, editText6, editText7, tPIndeterminateProgressButton, textView, textView2, textView3, textView4, textView5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_login_verification_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84814a;
    }
}
