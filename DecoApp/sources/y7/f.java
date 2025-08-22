package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35321a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f35322b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35323c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35324d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f35325e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f35326f;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.f35321a = constraintLayout;
        this.f35322b = tPBlankView;
        this.f35323c = tPConstraintCardView;
        this.f35324d = tPConstraintCardView2;
        this.f35325e = recyclerView;
        this.f35326f = recyclerView2;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.b.bv_empty;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.b.cv_disable;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.b.cv_enable;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.b.rv_disable_list;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.b.rv_enable_list;
                        RecyclerView recyclerView2 = (RecyclerView) d.a(view, i10);
                        if (recyclerView2 != null) {
                            return new f((ConstraintLayout) view, tPBlankView, tPConstraintCardView, tPConstraintCardView2, recyclerView, recyclerView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_port_forwarding, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35321a;
    }
}
