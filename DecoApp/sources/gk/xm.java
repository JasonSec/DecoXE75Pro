package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86470a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f86471b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86472c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f86473d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f86474e;

    private xm(@NonNull NestedScrollView nestedScrollView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f86470a = nestedScrollView;
        this.f86471b = tPTextField;
        this.f86472c = tPConstraintCardView;
        this.f86473d = tPSingleLineItemView;
        this.f86474e = tPConstraintCardView2;
    }

    @NonNull
    public static xm a(@NonNull View view) {
        int i10 = R.id.login_page_terms_custom_text;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.login_page_terms_custom_text);
        if (tPTextField != null) {
            i10 = R.id.login_page_terms_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.login_page_terms_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.login_page_terms_switch;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.login_page_terms_switch);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.login_page_terms_text_cv;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.login_page_terms_text_cv);
                    if (tPConstraintCardView2 != null) {
                        return new xm((NestedScrollView) view, tPTextField, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_captive_portal_terms_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86470a;
    }
}
