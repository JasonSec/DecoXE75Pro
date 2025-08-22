package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class c1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f52144a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52145b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52146c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f52147d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f52148e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f52149f;

    private c1(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView) {
        this.f52144a = nestedScrollView;
        this.f52145b = tPConstraintCardView;
        this.f52146c = recyclerView;
        this.f52147d = tPTextField;
        this.f52148e = tPConstraintCardView2;
        this.f52149f = tPListSectionView;
    }

    @NonNull
    public static c1 a(@NonNull View view) {
        int i10 = c.e.add_space_icon_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.e.add_space_icon_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.e.add_space_name;
                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                if (tPTextField != null) {
                    i10 = c.e.add_space_name_ccv;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.e.add_space_select_icon_sv;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                        if (tPListSectionView != null) {
                            return new c1((NestedScrollView) view, tPConstraintCardView, recyclerView, tPTextField, tPConstraintCardView2, tPListSectionView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_add_client_space, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f52144a;
    }
}
