package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66469a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f66470b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f66471c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f66472d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f66473e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f66474f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f66475g;

    private j0(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull TPTopBar tPTopBar, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f66469a = constraintLayout;
        this.f66470b = tPTextField;
        this.f66471c = tPTextField2;
        this.f66472d = constraintLayout2;
        this.f66473e = materialDivider;
        this.f66474f = tPTopBar;
        this.f66475g = tPUnderlineButton;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        int i10 = c.i.et_packet_size;
        TPTextField tPTextField = (TPTextField) d.a(view, i10);
        if (tPTextField != null) {
            i10 = c.i.et_send_interval;
            TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
            if (tPTextField2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = c.i.top_divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
                if (materialDivider != null) {
                    i10 = c.i.tp_top_bar;
                    TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                    if (tPTopBar != null) {
                        i10 = c.i.tv_reset_default;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                        if (tPUnderlineButton != null) {
                            return new j0(constraintLayout, tPTextField, tPTextField2, constraintLayout, materialDivider, tPTopBar, tPUnderlineButton);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_ping_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66469a;
    }
}
