package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f86079a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f86080b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPIndeterminateProgressButton f86081c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f86082d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f86083e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86084f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f86085g;

    private w1(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull Button button) {
        this.f86079a = coordinatorLayout;
        this.f86080b = tPUnderlineButton;
        this.f86081c = tPIndeterminateProgressButton;
        this.f86082d = tPTextField;
        this.f86083e = tPConstraintCardView;
        this.f86084f = textView;
        this.f86085g = button;
    }

    @NonNull
    public static w1 a(@NonNull View view) {
        int i10 = R.id.btn_already_account;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_already_account);
        if (tPUnderlineButton != null) {
            i10 = R.id.btn_next;
            TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.btn_next);
            if (tPIndeterminateProgressButton != null) {
                i10 = R.id.email_input;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.email_input);
                if (tPTextField != null) {
                    i10 = R.id.email_input_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.email_input_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.email_verification_tip;
                        TextView textView = (TextView) d.a(view, R.id.email_verification_tip);
                        if (textView != null) {
                            i10 = R.id.region_tv;
                            Button button = (Button) d.a(view, R.id.region_tv);
                            if (button != null) {
                                return new w1((CoordinatorLayout) view, tPUnderlineButton, tPIndeterminateProgressButton, tPTextField, tPConstraintCardView, textView, button);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_create_id, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f86079a;
    }
}
