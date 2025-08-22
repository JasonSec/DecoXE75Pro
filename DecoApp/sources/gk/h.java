package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f82237a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f82238b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82239c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f82240d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPIndicatorTextField f82241e;

    private h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPIndicatorTextField tPIndicatorTextField) {
        this.f82237a = coordinatorLayout;
        this.f82238b = tPIndeterminateProgressButton;
        this.f82239c = tPConstraintCardView;
        this.f82240d = tPTextField;
        this.f82241e = tPIndicatorTextField;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = R.id.btn_signup;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.btn_signup);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.input_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.input_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.password_confirm_input;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.password_confirm_input);
                if (tPTextField != null) {
                    i10 = R.id.password_input;
                    TPIndicatorTextField tPIndicatorTextField = (TPIndicatorTextField) d.a(view, R.id.password_input);
                    if (tPIndicatorTextField != null) {
                        return new h((CoordinatorLayout) view, tPIndeterminateProgressButton, tPConstraintCardView, tPTextField, tPIndicatorTextField);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_account_password_set, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f82237a;
    }
}
