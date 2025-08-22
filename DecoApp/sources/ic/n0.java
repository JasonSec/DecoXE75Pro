package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class n0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66582a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f66583b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f66584c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f66585d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f66586e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f66587f;

    private n0(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull TPTopBar tPTopBar) {
        this.f66582a = constraintLayout;
        this.f66583b = tPBlankView;
        this.f66584c = recyclerView;
        this.f66585d = constraintLayout2;
        this.f66586e = materialDivider;
        this.f66587f = tPTopBar;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        int i10 = c.i.no_history_bv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
        if (tPBlankView != null) {
            i10 = c.i.recyclerview_history;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = c.i.top_divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                if (materialDivider != null) {
                    i10 = c.i.tp_top_bar;
                    TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                    if (tPTopBar != null) {
                        return new n0(constraintLayout, tPBlankView, recyclerView, constraintLayout, materialDivider, tPTopBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_public_ip_lookup_history_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66582a;
    }
}
