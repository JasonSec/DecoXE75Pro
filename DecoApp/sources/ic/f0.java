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

public final class f0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66394a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f66395b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f66396c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f66397d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f66398e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f66399f;

    private f0(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView, @NonNull TPTopBar tPTopBar) {
        this.f66394a = constraintLayout;
        this.f66395b = constraintLayout2;
        this.f66396c = materialDivider;
        this.f66397d = recyclerView;
        this.f66398e = tPBlankView;
        this.f66399f = tPTopBar;
    }

    @NonNull
    public static f0 a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = c.i.header_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.i.history_recyclerview;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.i.no_history_bv;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                if (tPBlankView != null) {
                    i10 = c.i.tp_top_bar;
                    TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                    if (tPTopBar != null) {
                        return new f0(constraintLayout, constraintLayout, materialDivider, recyclerView, tPBlankView, tPTopBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_interfer_history_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66394a;
    }
}
