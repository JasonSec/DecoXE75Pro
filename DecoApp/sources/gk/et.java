package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class et implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81737a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81738b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81739c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81740d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f81741e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f81742f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f81743g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPIndeterminateProgressButton f81744h;

    private et(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull TPTextField tPTextField, @NonNull TPTextView tPTextView, @NonNull TPTextField tPTextField2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton) {
        this.f81737a = constraintLayout;
        this.f81738b = textView;
        this.f81739c = tPConstraintCardView;
        this.f81740d = textView2;
        this.f81741e = tPTextField;
        this.f81742f = tPTextView;
        this.f81743g = tPTextField2;
        this.f81744h = tPIndeterminateProgressButton;
    }

    @NonNull
    public static et a(@NonNull View view) {
        int i10 = R.id.password_forgot_tip_tv;
        TextView textView = (TextView) d.a(view, R.id.password_forgot_tip_tv);
        if (textView != null) {
            i10 = R.id.verify_account_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.verify_account_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.verify_account_description;
                TextView textView2 = (TextView) d.a(view, R.id.verify_account_description);
                if (textView2 != null) {
                    i10 = R.id.verify_account_password_tf;
                    TPTextField tPTextField = (TPTextField) d.a(view, R.id.verify_account_password_tf);
                    if (tPTextField != null) {
                        i10 = R.id.verify_account_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.verify_account_title);
                        if (tPTextView != null) {
                            i10 = R.id.verify_account_username_tf;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.verify_account_username_tf);
                            if (tPTextField2 != null) {
                                i10 = R.id.verify_btn;
                                TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.verify_btn);
                                if (tPIndeterminateProgressButton != null) {
                                    return new et((ConstraintLayout) view, textView, tPConstraintCardView, textView2, tPTextField, tPTextView, tPTextField2, tPIndeterminateProgressButton);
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
    public static et c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static et d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_verify_account, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81737a;
    }
}
