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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ro implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85054a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f85055b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f85056c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final EditText f85057d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final EditText f85058e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final EditText f85059f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EditText f85060g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final EditText f85061h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final EditText f85062i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final EditText f85063j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85064k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85065l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f85066m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f85067n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f85068o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f85069p;

    private ro(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull EditText editText, @NonNull EditText editText2, @NonNull EditText editText3, @NonNull EditText editText4, @NonNull EditText editText5, @NonNull EditText editText6, @NonNull EditText editText7, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPTextView tPTextView) {
        this.f85054a = constraintLayout;
        this.f85055b = barrier;
        this.f85056c = tPIndeterminateProgressButton;
        this.f85057d = editText;
        this.f85058e = editText2;
        this.f85059f = editText3;
        this.f85060g = editText4;
        this.f85061h = editText5;
        this.f85062i = editText6;
        this.f85063j = editText7;
        this.f85064k = textView;
        this.f85065l = textView2;
        this.f85066m = textView3;
        this.f85067n = textView4;
        this.f85068o = textView5;
        this.f85069p = tPTextView;
    }

    @NonNull
    public static ro a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.barrier;
        Barrier barrier = (Barrier) d.a(view2, R.id.barrier);
        if (barrier != null) {
            i10 = R.id.code_confirm_btn;
            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.code_confirm_btn);
            if (tPIndeterminateProgressButton != null) {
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
                                            i10 = R.id.incorrect_password_tv;
                                            TextView textView = (TextView) d.a(view2, R.id.incorrect_password_tv);
                                            if (textView != null) {
                                                i10 = R.id.resend_code_timer_tv;
                                                TextView textView2 = (TextView) d.a(view2, R.id.resend_code_timer_tv);
                                                if (textView2 != null) {
                                                    i10 = R.id.resend_code_tv;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.resend_code_tv);
                                                    if (textView3 != null) {
                                                        i10 = R.id.technical_support_tv;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.technical_support_tv);
                                                        if (textView4 != null) {
                                                            i10 = R.id.verification_description;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.verification_description);
                                                            if (textView5 != null) {
                                                                i10 = R.id.verification_title;
                                                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.verification_title);
                                                                if (tPTextView != null) {
                                                                    return new ro((ConstraintLayout) view2, barrier, tPIndeterminateProgressButton, editText, editText2, editText3, editText4, editText5, editText6, editText7, textView, textView2, textView3, textView4, textView5, tPTextView);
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
    public static ro c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ro d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_enter_verification_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85054a;
    }
}
