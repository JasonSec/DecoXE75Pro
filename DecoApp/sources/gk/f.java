package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81750a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f81751b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81752c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81753d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81754e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPIndicatorTextField f81755f;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPIndicatorTextField tPIndicatorTextField) {
        this.f81750a = constraintLayout;
        this.f81751b = tPTextField;
        this.f81752c = tPConstraintCardView;
        this.f81753d = tPTextField2;
        this.f81754e = tPConstraintCardView2;
        this.f81755f = tPIndicatorTextField;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = R.id.confirm_password_et;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.confirm_password_et);
        if (tPTextField != null) {
            i10 = R.id.current_password_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.current_password_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.current_password_et;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.current_password_et);
                if (tPTextField2 != null) {
                    i10 = R.id.new_password_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.new_password_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.new_password_et;
                        TPIndicatorTextField tPIndicatorTextField = (TPIndicatorTextField) d.a(view, R.id.new_password_et);
                        if (tPIndicatorTextField != null) {
                            return new f((ConstraintLayout) view, tPTextField, tPConstraintCardView, tPTextField2, tPConstraintCardView2, tPIndicatorTextField);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_account_change_password, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81750a;
    }
}
