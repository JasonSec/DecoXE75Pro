package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f85500a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f85501b;

    private tg(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPBlankView tPBlankView) {
        this.f85500a = tPConstraintCardView;
        this.f85501b = tPBlankView;
    }

    @NonNull
    public static tg a(@NonNull View view) {
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.service_selected_empty_bv);
        if (tPBlankView != null) {
            return new tg((TPConstraintCardView) view, tPBlankView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.service_selected_empty_bv)));
    }

    @NonNull
    public static tg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_qos_service_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f85500a;
    }
}
