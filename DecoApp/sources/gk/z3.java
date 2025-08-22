package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class z3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f86818a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f86819b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86820c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPInnerErrorTextField f86821d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86822e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewStub f86823f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f86824g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f86825h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f86826i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPUnderlineButton f86827j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPInnerErrorTextField f86828k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final NestedScrollView f86829l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPUnderlineButton f86830m;

    private z3(@NonNull CoordinatorLayout coordinatorLayout, @NonNull Barrier barrier, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TextView textView, @NonNull ViewStub viewStub, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPInnerErrorTextField tPInnerErrorTextField2, @NonNull NestedScrollView nestedScrollView, @NonNull TPUnderlineButton tPUnderlineButton2) {
        this.f86818a = coordinatorLayout;
        this.f86819b = barrier;
        this.f86820c = tPIndeterminateProgressButton;
        this.f86821d = tPInnerErrorTextField;
        this.f86822e = textView;
        this.f86823f = viewStub;
        this.f86824g = button;
        this.f86825h = tPConstraintCardView;
        this.f86826i = imageView;
        this.f86827j = tPUnderlineButton;
        this.f86828k = tPInnerErrorTextField2;
        this.f86829l = nestedScrollView;
        this.f86830m = tPUnderlineButton2;
    }

    @NonNull
    public static z3 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.bottom_barrier;
        Barrier barrier = (Barrier) d.a(view2, R.id.bottom_barrier);
        if (barrier != null) {
            i10 = R.id.btn_log_in;
            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, R.id.btn_log_in);
            if (tPIndeterminateProgressButton != null) {
                i10 = R.id.email_input;
                TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.email_input);
                if (tPInnerErrorTextField != null) {
                    i10 = R.id.error_tv;
                    TextView textView = (TextView) d.a(view2, R.id.error_tv);
                    if (textView != null) {
                        i10 = R.id.fingerprint_login_stub;
                        ViewStub viewStub = (ViewStub) d.a(view2, R.id.fingerprint_login_stub);
                        if (viewStub != null) {
                            i10 = R.id.forget_password;
                            Button button = (Button) d.a(view2, R.id.forget_password);
                            if (button != null) {
                                i10 = R.id.input_card;
                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.input_card);
                                if (tPConstraintCardView != null) {
                                    i10 = R.id.isp_label;
                                    ImageView imageView = (ImageView) d.a(view2, R.id.isp_label);
                                    if (imageView != null) {
                                        i10 = R.id.no_account;
                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.no_account);
                                        if (tPUnderlineButton != null) {
                                            i10 = R.id.password_input;
                                            TPInnerErrorTextField tPInnerErrorTextField2 = (TPInnerErrorTextField) d.a(view2, R.id.password_input);
                                            if (tPInnerErrorTextField2 != null) {
                                                i10 = R.id.password_login_nv;
                                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.password_login_nv);
                                                if (nestedScrollView != null) {
                                                    i10 = R.id.touch_id_login;
                                                    TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, R.id.touch_id_login);
                                                    if (tPUnderlineButton2 != null) {
                                                        return new z3((CoordinatorLayout) view2, barrier, tPIndeterminateProgressButton, tPInnerErrorTextField, textView, viewStub, button, tPConstraintCardView, imageView, tPUnderlineButton, tPInnerErrorTextField2, nestedScrollView, tPUnderlineButton2);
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
    public static z3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_login, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f86818a;
    }
}
