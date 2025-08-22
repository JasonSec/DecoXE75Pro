package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82185a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f82186b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82187c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f82188d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f82189e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f82190f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f82191g;

    private gk(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull TPTopBar tPTopBar, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f82185a = constraintLayout;
        this.f82186b = tPSingleLineItemView;
        this.f82187c = tPConstraintCardView;
        this.f82188d = button;
        this.f82189e = tPTextView;
        this.f82190f = tPTopBar;
        this.f82191g = tPSingleLineItemView2;
    }

    @NonNull
    public static gk a(@NonNull View view) {
        int i10 = R.id.adsl_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.adsl_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.dsl_mode_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dsl_mode_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.next_btn;
                Button button = (Button) d.a(view, R.id.next_btn);
                if (button != null) {
                    i10 = R.id.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                    if (tPTextView != null) {
                        i10 = R.id.topBar;
                        TPTopBar tPTopBar = (TPTopBar) d.a(view, R.id.topBar);
                        if (tPTopBar != null) {
                            i10 = R.id.vdsl_item;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.vdsl_item);
                            if (tPSingleLineItemView2 != null) {
                                return new gk((ConstraintLayout) view, tPSingleLineItemView, tPConstraintCardView, button, tPTextView, tPTopBar, tPSingleLineItemView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_dsl_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82185a;
    }
}
