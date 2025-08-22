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

public final class ns implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83969a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f83970b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f83971c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83972d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f83973e;

    private ns(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2) {
        this.f83969a = constraintLayout;
        this.f83970b = constraintLayout2;
        this.f83971c = tPTextField;
        this.f83972d = tPConstraintCardView;
        this.f83973e = tPTextField2;
    }

    @NonNull
    public static ns a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = R.id.sms_content_edit;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.sms_content_edit);
        if (tPTextField != null) {
            i10 = R.id.sms_to_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.sms_to_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.sms_to_edit;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.sms_to_edit);
                if (tPTextField2 != null) {
                    return new ns(constraintLayout, constraintLayout, tPTextField, tPConstraintCardView, tPTextField2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ns c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ns d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_sms_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83969a;
    }
}
