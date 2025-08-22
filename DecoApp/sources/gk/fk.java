package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class fk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81902a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81903b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f81904c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81905d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f81906e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f81907f;

    private fk(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3) {
        this.f81902a = linearLayout;
        this.f81903b = tPConstraintCardView;
        this.f81904c = tPTextField;
        this.f81905d = textView;
        this.f81906e = tPTextField2;
        this.f81907f = tPTextField3;
    }

    @NonNull
    public static fk a(@NonNull View view) {
        int i10 = R.id.aftr_name_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.aftr_name_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.aftr_name_tf;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.aftr_name_tf);
            if (tPTextField != null) {
                i10 = R.id.aftr_tips_tv;
                TextView textView = (TextView) d.a(view, R.id.aftr_tips_tv);
                if (textView != null) {
                    i10 = R.id.name_tf;
                    TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.name_tf);
                    if (tPTextField2 != null) {
                        i10 = R.id.password_tf;
                        TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.password_tf);
                        if (tPTextField3 != null) {
                            return new fk((LinearLayout) view, tPConstraintCardView, tPTextField, textView, tPTextField2, tPTextField3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static fk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static fk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_dsl_dslite, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81902a;
    }
}
