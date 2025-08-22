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

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48393a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f48394b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f48395c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f48396d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f48397e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f48398f;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPListSectionView tPListSectionView2) {
        this.f48393a = constraintLayout;
        this.f48394b = tPListSectionView;
        this.f48395c = tPConstraintCardView;
        this.f48396d = tPTwoLineItemView;
        this.f48397e = tPTwoLineItemView2;
        this.f48398f = tPListSectionView2;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.C0337c.apply_app_subtitle;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
        if (tPListSectionView != null) {
            i10 = c.C0337c.apply_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.C0337c.item_appLy_select;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.C0337c.item_apply_all;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView2 != null) {
                        i10 = c.C0337c.selected_app_subtitle;
                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, i10);
                        if (tPListSectionView2 != null) {
                            return new b0((ConstraintLayout) view, tPListSectionView, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2, tPListSectionView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_default_scene_apply, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48393a;
    }
}
