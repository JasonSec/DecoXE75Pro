package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84686a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84687b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f84688c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f84689d;

    private q8(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f84686a = constraintLayout;
        this.f84687b = tPConstraintCardView;
        this.f84688c = tPTextField;
        this.f84689d = tPTextField2;
    }

    @NonNull
    public static q8 a(@NonNull View view) {
        int i10 = R.id.cell_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.cell_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.cell_nrarfcn_et;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.cell_nrarfcn_et);
            if (tPTextField != null) {
                i10 = R.id.cell_pci_et;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.cell_pci_et);
                if (tPTextField2 != null) {
                    return new q8((ConstraintLayout) view, tPConstraintCardView, tPTextField, tPTextField2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_cell_lock_input, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84686a;
    }
}
