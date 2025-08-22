package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48519a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f48520b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48521c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f48522d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f48523e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f48524f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f48525g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f48526h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f48527i;

    private k(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView2, @NonNull TPListSectionView tPListSectionView2, @NonNull TPTextField tPTextField, @NonNull TPListSectionView tPListSectionView3) {
        this.f48519a = nestedScrollView;
        this.f48520b = tPConstraintCardView;
        this.f48521c = recyclerView;
        this.f48522d = tPListSectionView;
        this.f48523e = tPConstraintCardView2;
        this.f48524f = recyclerView2;
        this.f48525g = tPListSectionView2;
        this.f48526h = tPTextField;
        this.f48527i = tPListSectionView3;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = c.C0337c.app_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.C0337c.app_icon_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.C0337c.app_subtitle;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                if (tPListSectionView != null) {
                    i10 = c.C0337c.scene_icon_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.C0337c.scene_icon_rv;
                        RecyclerView recyclerView2 = (RecyclerView) d.a(view, i10);
                        if (recyclerView2 != null) {
                            i10 = c.C0337c.scene_icon_subtitle;
                            TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, i10);
                            if (tPListSectionView2 != null) {
                                i10 = c.C0337c.scene_name_input;
                                TPTextField tPTextField = (TPTextField) d.a(view, i10);
                                if (tPTextField != null) {
                                    i10 = c.C0337c.scene_name_subtitle;
                                    TPListSectionView tPListSectionView3 = (TPListSectionView) d.a(view, i10);
                                    if (tPListSectionView3 != null) {
                                        return new k((NestedScrollView) view, tPConstraintCardView, recyclerView, tPListSectionView, tPConstraintCardView2, recyclerView2, tPListSectionView2, tPTextField, tPListSectionView3);
                                    }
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
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_scene_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48519a;
    }
}
