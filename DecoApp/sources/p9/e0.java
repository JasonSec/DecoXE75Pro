package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class e0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51400a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f51401b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f51402c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f51403d;

    private e0(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPListSectionView tPListSectionView) {
        this.f51400a = linearLayout;
        this.f51401b = materialCardView;
        this.f51402c = tPSingleLineItemView;
        this.f51403d = tPListSectionView;
    }

    @NonNull
    public static e0 a(@NonNull View view) {
        int i10 = c.C0358c.select_any_device_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
        if (materialCardView != null) {
            i10 = c.C0358c.select_any_device_item_view;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.C0358c.select_any_device_tv;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                if (tPListSectionView != null) {
                    return new e0((LinearLayout) view, materialCardView, tPSingleLineItemView, tPListSectionView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_trigger_security_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51400a;
    }
}
