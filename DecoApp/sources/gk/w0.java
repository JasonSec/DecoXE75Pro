package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86072a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86073b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86074c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f86075d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f86076e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f86077f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86078g;

    private w0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TextView textView) {
        this.f86072a = constraintLayout;
        this.f86073b = tPConstraintCardView;
        this.f86074c = tPConstraintCardView2;
        this.f86075d = tPTextField;
        this.f86076e = tPTextField2;
        this.f86077f = tPTextField3;
        this.f86078g = textView;
    }

    @NonNull
    public static w0 a(@NonNull View view) {
        int i10 = R.id.edit_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.edit_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.new_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.new_card);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.sim_confirm_pin_code_et;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.sim_confirm_pin_code_et);
                if (tPTextField != null) {
                    i10 = R.id.sim_current_pin_code_et;
                    TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.sim_current_pin_code_et);
                    if (tPTextField2 != null) {
                        i10 = R.id.sim_new_pin_code_et;
                        TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.sim_new_pin_code_et);
                        if (tPTextField3 != null) {
                            i10 = R.id.sim_unlock_attempts_tv;
                            TextView textView = (TextView) d.a(view, R.id.sim_unlock_attempts_tv);
                            if (textView != null) {
                                return new w0((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, tPTextField, tPTextField2, tPTextField3, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_change_pin, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86072a;
    }
}
