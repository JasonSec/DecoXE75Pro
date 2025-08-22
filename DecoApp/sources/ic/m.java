package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66545a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f66546b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f66547c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final CardView f66548d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f66549e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CardView f66550f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPMaterialToolBar f66551g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f66552h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f66553i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f66554j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f66555k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f66556l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextView f66557m;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextField tPTextField, @NonNull CardView cardView, @NonNull ConstraintLayout constraintLayout2, @NonNull CardView cardView2, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull TPTextView tPTextView2) {
        this.f66545a = constraintLayout;
        this.f66546b = button;
        this.f66547c = tPTextField;
        this.f66548d = cardView;
        this.f66549e = constraintLayout2;
        this.f66550f = cardView2;
        this.f66551g = tPMaterialToolBar;
        this.f66552h = tPSingleLineItemView;
        this.f66553i = tPSingleLineItemView2;
        this.f66554j = tPSingleLineItemView3;
        this.f66555k = tPTextView;
        this.f66556l = textView;
        this.f66557m = tPTextView2;
    }

    @NonNull
    public static m a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.btn_ping_test;
        Button button = (Button) d.a(view2, i10);
        if (button != null) {
            i10 = c.i.et_target_host;
            TPTextField tPTextField = (TPTextField) d.a(view2, i10);
            if (tPTextField != null) {
                i10 = c.i.ipv4_packet_layout;
                CardView cardView = (CardView) d.a(view2, i10);
                if (cardView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                    i10 = c.i.target_host_layout;
                    CardView cardView2 = (CardView) d.a(view2, i10);
                    if (cardView2 != null) {
                        i10 = c.i.toolbar;
                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, i10);
                        if (tPMaterialToolBar != null) {
                            i10 = c.i.tp_item_gateway;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                            if (tPSingleLineItemView != null) {
                                i10 = c.i.tp_item_google;
                                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
                                if (tPSingleLineItemView2 != null) {
                                    i10 = c.i.tp_item_tplink;
                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, i10);
                                    if (tPSingleLineItemView3 != null) {
                                        i10 = c.i.tv_quick_ping;
                                        TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                        if (tPTextView != null) {
                                            i10 = c.i.tv_support_ipv6;
                                            TextView textView = (TextView) d.a(view2, i10);
                                            if (textView != null) {
                                                i10 = c.i.tv_title;
                                                TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                if (tPTextView2 != null) {
                                                    return new m(constraintLayout, button, tPTextField, cardView, constraintLayout, cardView2, tPMaterialToolBar, tPSingleLineItemView, tPSingleLineItemView2, tPSingleLineItemView3, tPTextView, textView, tPTextView2);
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
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_ping_test, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66545a;
    }
}
