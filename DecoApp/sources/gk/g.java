package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f81981a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f81982b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81983c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81984d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81985e;

    private g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TextView textView) {
        this.f81981a = coordinatorLayout;
        this.f81982b = tPIndeterminateProgressButton;
        this.f81983c = tPConstraintCardView;
        this.f81984d = tPTextField;
        this.f81985e = textView;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i10 = R.id.btn_send;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.btn_send);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.input_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.input_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.reset_email_input;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.reset_email_input);
                if (tPTextField != null) {
                    i10 = R.id.reset_tip;
                    TextView textView = (TextView) d.a(view, R.id.reset_tip);
                    if (textView != null) {
                        return new g((CoordinatorLayout) view, tPIndeterminateProgressButton, tPConstraintCardView, tPTextField, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_account_password_reset, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f81981a;
    }
}
