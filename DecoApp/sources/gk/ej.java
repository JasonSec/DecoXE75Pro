package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ej implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81668a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f81669b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ek f81670c;

    private ej(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull ek ekVar) {
        this.f81668a = constraintLayout;
        this.f81669b = tPBlankView;
        this.f81670c = ekVar;
    }

    @NonNull
    public static ej a(@NonNull View view) {
        int i10 = R.id.ddns_blank_view_ap_changed;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.ddns_blank_view_ap_changed);
        if (tPBlankView != null) {
            i10 = R.id.manager_tip_layout;
            View a10 = d.a(view, R.id.manager_tip_layout);
            if (a10 != null) {
                return new ej((ConstraintLayout) view, tPBlankView, ek.a(a10));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ej c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ej d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_ddns_ap_changed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81668a;
    }
}
