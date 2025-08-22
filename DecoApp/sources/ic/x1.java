package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class x1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f66899a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSwitch f66900b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f66901c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSwitch f66902d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f66903e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f66904f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f66905g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f66906h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f66907i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f66908j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f66909k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f66910l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTopBar f66911m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f66912n;

    private x1(@NonNull NestedScrollView nestedScrollView, @NonNull TPSwitch tPSwitch, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSwitch tPSwitch2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5, @NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTopBar tPTopBar, @NonNull TPTextView tPTextView) {
        this.f66899a = nestedScrollView;
        this.f66900b = tPSwitch;
        this.f66901c = tPConstraintCardView;
        this.f66902d = tPSwitch2;
        this.f66903e = tPConstraintCardView2;
        this.f66904f = tPTextField;
        this.f66905g = tPTextField2;
        this.f66906h = tPTextField3;
        this.f66907i = tPTextField4;
        this.f66908j = tPTextField5;
        this.f66909k = constraintLayout;
        this.f66910l = tPConstraintCardView3;
        this.f66911m = tPTopBar;
        this.f66912n = tPTextView;
    }

    @NonNull
    public static x1 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.adj_channel_interfer_switch;
        TPSwitch tPSwitch = (TPSwitch) d.a(view2, i10);
        if (tPSwitch != null) {
            i10 = c.i.adj_test_layout;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView != null) {
                i10 = c.i.co_channel_interfer_switch;
                TPSwitch tPSwitch2 = (TPSwitch) d.a(view2, i10);
                if (tPSwitch2 != null) {
                    i10 = c.i.co_test_layout;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.i.et_adj_channel;
                        TPTextField tPTextField = (TPTextField) d.a(view2, i10);
                        if (tPTextField != null) {
                            i10 = c.i.et_adj_signal;
                            TPTextField tPTextField2 = (TPTextField) d.a(view2, i10);
                            if (tPTextField2 != null) {
                                i10 = c.i.et_co_channel;
                                TPTextField tPTextField3 = (TPTextField) d.a(view2, i10);
                                if (tPTextField3 != null) {
                                    i10 = c.i.et_co_signal;
                                    TPTextField tPTextField4 = (TPTextField) d.a(view2, i10);
                                    if (tPTextField4 != null) {
                                        i10 = c.i.et_signal_times;
                                        TPTextField tPTextField5 = (TPTextField) d.a(view2, i10);
                                        if (tPTextField5 != null) {
                                            i10 = c.i.root_view;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                            if (constraintLayout != null) {
                                                i10 = c.i.signal_times_layout;
                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                if (tPConstraintCardView3 != null) {
                                                    i10 = c.i.tp_top_bar;
                                                    TPTopBar tPTopBar = (TPTopBar) d.a(view2, i10);
                                                    if (tPTopBar != null) {
                                                        i10 = c.i.tv_signal;
                                                        TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                        if (tPTextView != null) {
                                                            return new x1((NestedScrollView) view2, tPSwitch, tPConstraintCardView, tPSwitch2, tPConstraintCardView2, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5, constraintLayout, tPConstraintCardView3, tPTopBar, tPTextView);
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
    public static x1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_wifi_interfer_ap_setting_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f66899a;
    }
}
