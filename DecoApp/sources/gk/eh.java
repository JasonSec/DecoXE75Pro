package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class eh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81662a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f81663b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f81664c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f81665d;

    private eh(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPListSectionView tPListSectionView) {
        this.f81662a = constraintLayout;
        this.f81663b = tPTwoLineItemView;
        this.f81664c = tPTwoLineItemView2;
        this.f81665d = tPListSectionView;
    }

    @NonNull
    public static eh a(@NonNull View view) {
        int i10 = R.id.call_status_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.call_status_item);
        if (tPTwoLineItemView != null) {
            i10 = R.id.fxs_status_iv;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.fxs_status_iv);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.sip_info_title_tv;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.sip_info_title_tv);
                if (tPListSectionView != null) {
                    return new eh((ConstraintLayout) view, tPTwoLineItemView, tPTwoLineItemView2, tPListSectionView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static eh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static eh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_sip_info_service_status, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81662a;
    }
}
