package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82458a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f82459b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f82460c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f82461d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f82462e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f82463f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f82464g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTopBar f82465h;

    private hk(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Button button, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTextView tPTextView, @NonNull TPTopBar tPTopBar) {
        this.f82458a = constraintLayout;
        this.f82459b = materialCardView;
        this.f82460c = tPTwoLineItemView;
        this.f82461d = button;
        this.f82462e = materialCardView2;
        this.f82463f = tPTwoLineItemView2;
        this.f82464g = tPTextView;
        this.f82465h = tPTopBar;
    }

    @NonNull
    public static hk a(@NonNull View view) {
        int i10 = R.id.isp_select_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.isp_select_cv);
        if (materialCardView != null) {
            i10 = R.id.isp_select_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.isp_select_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.next_btn;
                Button button = (Button) d.a(view, R.id.next_btn);
                if (button != null) {
                    i10 = R.id.region_select_cv;
                    MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, R.id.region_select_cv);
                    if (materialCardView2 != null) {
                        i10 = R.id.region_select_item;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.region_select_item);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                            if (tPTextView != null) {
                                i10 = R.id.topBar;
                                TPTopBar tPTopBar = (TPTopBar) d.a(view, R.id.topBar);
                                if (tPTopBar != null) {
                                    return new hk((ConstraintLayout) view, materialCardView, tPTwoLineItemView, button, materialCardView2, tPTwoLineItemView2, tPTextView, tPTopBar);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_dsl_region, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82458a;
    }
}
