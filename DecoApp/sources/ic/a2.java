package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class a2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66234a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f66235b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f66236c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f66237d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66238e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Layer f66239f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f66240g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final LinearLayout f66241h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f66242i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f66243j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTopBar f66244k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextView f66245l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f66246m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPSingleLineItemView f66247n;

    private a2(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Layer layer, @NonNull ConstraintLayout constraintLayout2, @NonNull LinearLayout linearLayout, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout3, @NonNull TPTopBar tPTopBar, @NonNull TPTextView tPTextView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f66234a = constraintLayout;
        this.f66235b = button;
        this.f66236c = tPUnderlineButton;
        this.f66237d = textView;
        this.f66238e = textView2;
        this.f66239f = layer;
        this.f66240g = constraintLayout2;
        this.f66241h = linearLayout;
        this.f66242i = textView3;
        this.f66243j = constraintLayout3;
        this.f66244k = tPTopBar;
        this.f66245l = tPTextView;
        this.f66246m = tPTwoLineItemView;
        this.f66247n = tPSingleLineItemView;
    }

    @NonNull
    public static a2 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.card2_btn1;
        Button button = (Button) d.a(view2, i10);
        if (button != null) {
            i10 = c.i.card2_btn2;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
            if (tPUnderlineButton != null) {
                i10 = c.i.card2_content1_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.i.card2_title_tv;
                    TextView textView2 = (TextView) d.a(view2, i10);
                    if (textView2 != null) {
                        i10 = c.i.cl_card2_content1;
                        Layer layer = (Layer) d.a(view2, i10);
                        if (layer != null) {
                            i10 = c.i.connect_ssid_ly;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                            if (constraintLayout != null) {
                                i10 = c.i.content;
                                LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
                                if (linearLayout != null) {
                                    i10 = c.i.no_wifi_tv;
                                    TextView textView3 = (TextView) d.a(view2, i10);
                                    if (textView3 != null) {
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) view2;
                                        i10 = c.i.tp_top_bar;
                                        TPTopBar tPTopBar = (TPTopBar) d.a(view2, i10);
                                        if (tPTopBar != null) {
                                            i10 = c.i.tv_title;
                                            TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                            if (tPTextView != null) {
                                                i10 = c.i.wifi_item_connect;
                                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                                if (tPTwoLineItemView != null) {
                                                    i10 = c.i.wifi_item_disconnect;
                                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                                                    if (tPSingleLineItemView != null) {
                                                        return new a2(constraintLayout2, button, tPUnderlineButton, textView, textView2, layer, constraintLayout, linearLayout, textView3, constraintLayout2, tPTopBar, tPTextView, tPTwoLineItemView, tPSingleLineItemView);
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
    public static a2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_wifi_interfer_main_share_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66234a;
    }
}
