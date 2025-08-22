package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52150a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52151b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52152c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f52153d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f52154e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f52155f;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView2, @NonNull TPListSectionView tPListSectionView) {
        this.f52150a = constraintLayout;
        this.f52151b = tPConstraintCardView;
        this.f52152c = recyclerView;
        this.f52153d = tPConstraintCardView2;
        this.f52154e = recyclerView2;
        this.f52155f = tPListSectionView;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i10 = c.e.location_custom_list_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) t1.d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.e.location_custom_list_rv;
            RecyclerView recyclerView = (RecyclerView) t1.d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.e.location_list_ccv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) t1.d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.e.location_list_rv;
                    RecyclerView recyclerView2 = (RecyclerView) t1.d.a(view, i10);
                    if (recyclerView2 != null) {
                        i10 = c.e.location_title_tv;
                        TPListSectionView tPListSectionView = (TPListSectionView) t1.d.a(view, i10);
                        if (tPListSectionView != null) {
                            return new d((ConstraintLayout) view, tPConstraintCardView, recyclerView, tPConstraintCardView2, recyclerView2, tPListSectionView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_client_space, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52150a;
    }
}
