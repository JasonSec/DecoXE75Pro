package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48621a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f48622b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f48623c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f48624d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPListSectionView f48625e;

    private z(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPListSectionView tPListSectionView) {
        this.f48621a = constraintLayout;
        this.f48622b = tPTwoLineItemView;
        this.f48623c = tPTwoLineItemView2;
        this.f48624d = tPConstraintCardView;
        this.f48625e = tPListSectionView;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.C0337c.item_scene_icon;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.C0337c.item_scene_name;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView2 != null) {
                i10 = c.C0337c.scene_info_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.C0337c.selected_app_subtitle;
                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                    if (tPListSectionView != null) {
                        return new z((ConstraintLayout) view, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView, tPListSectionView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_custom_scene_base_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48621a;
    }
}
