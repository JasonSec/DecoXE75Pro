package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.TPPasteDisableEditText;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66592a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f66593b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPPasteDisableEditText f66594c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPPasteDisableEditText f66595d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPPasteDisableEditText f66596e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPPasteDisableEditText f66597f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Layer f66598g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Layer f66599h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final NestedScrollView f66600i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f66601j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f66602k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final MaterialDivider f66603l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPMaterialToolBar f66604m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66605n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTextView f66606o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f66607p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f66608q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f66609r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f66610s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPUnderlineButton f66611t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPTextView f66612u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66613v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPConstraintCardView f66614w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f66615x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final ImageView f66616y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f66617z;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPPasteDisableEditText tPPasteDisableEditText, @NonNull TPPasteDisableEditText tPPasteDisableEditText2, @NonNull TPPasteDisableEditText tPPasteDisableEditText3, @NonNull TPPasteDisableEditText tPPasteDisableEditText4, @NonNull Layer layer, @NonNull Layer layer2, @NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextView tPTextView2, @NonNull TextView textView6, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView7, @NonNull ImageView imageView, @NonNull TextView textView8) {
        this.f66592a = constraintLayout;
        this.f66593b = button;
        this.f66594c = tPPasteDisableEditText;
        this.f66595d = tPPasteDisableEditText2;
        this.f66596e = tPPasteDisableEditText3;
        this.f66597f = tPPasteDisableEditText4;
        this.f66598g = layer;
        this.f66599h = layer2;
        this.f66600i = nestedScrollView;
        this.f66601j = tPConstraintCardView;
        this.f66602k = constraintLayout2;
        this.f66603l = materialDivider;
        this.f66604m = tPMaterialToolBar;
        this.f66605n = textView;
        this.f66606o = tPTextView;
        this.f66607p = textView2;
        this.f66608q = textView3;
        this.f66609r = textView4;
        this.f66610s = textView5;
        this.f66611t = tPUnderlineButton;
        this.f66612u = tPTextView2;
        this.f66613v = textView6;
        this.f66614w = tPConstraintCardView2;
        this.f66615x = textView7;
        this.f66616y = imageView;
        this.f66617z = textView8;
    }

    @NonNull
    public static o a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.btn_lookup;
        Button button = (Button) d.a(view2, i10);
        if (button != null) {
            i10 = c.i.et_ip_address_1;
            TPPasteDisableEditText tPPasteDisableEditText = (TPPasteDisableEditText) d.a(view2, i10);
            if (tPPasteDisableEditText != null) {
                i10 = c.i.et_ip_address_2;
                TPPasteDisableEditText tPPasteDisableEditText2 = (TPPasteDisableEditText) d.a(view2, i10);
                if (tPPasteDisableEditText2 != null) {
                    i10 = c.i.et_ip_address_3;
                    TPPasteDisableEditText tPPasteDisableEditText3 = (TPPasteDisableEditText) d.a(view2, i10);
                    if (tPPasteDisableEditText3 != null) {
                        i10 = c.i.et_ip_address_4;
                        TPPasteDisableEditText tPPasteDisableEditText4 = (TPPasteDisableEditText) d.a(view2, i10);
                        if (tPPasteDisableEditText4 != null) {
                            i10 = c.i.isp_layer;
                            Layer layer = (Layer) d.a(view2, i10);
                            if (layer != null) {
                                i10 = c.i.location_layer;
                                Layer layer2 = (Layer) d.a(view2, i10);
                                if (layer2 != null) {
                                    i10 = c.i.nested_scroll_view_result;
                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, i10);
                                    if (nestedScrollView != null) {
                                        i10 = c.i.result_card;
                                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                                        if (tPConstraintCardView != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                            i10 = c.i.section_divider;
                                            MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                                            if (materialDivider != null) {
                                                i10 = c.i.toolbar;
                                                TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, i10);
                                                if (tPMaterialToolBar != null) {
                                                    i10 = c.i.tv_enter_ip;
                                                    TextView textView = (TextView) d.a(view2, i10);
                                                    if (textView != null) {
                                                        i10 = c.i.tv_ip;
                                                        TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                        if (tPTextView != null) {
                                                            i10 = c.i.tv_isp;
                                                            TextView textView2 = (TextView) d.a(view2, i10);
                                                            if (textView2 != null) {
                                                                i10 = c.i.tv_isp_detail;
                                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                                if (textView3 != null) {
                                                                    i10 = c.i.tv_location;
                                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = c.i.tv_location_detail;
                                                                        TextView textView5 = (TextView) d.a(view2, i10);
                                                                        if (textView5 != null) {
                                                                            i10 = c.i.tv_lookup_current_ip;
                                                                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                                                                            if (tPUnderlineButton != null) {
                                                                                i10 = c.i.tv_title;
                                                                                TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                                                if (tPTextView2 != null) {
                                                                                    i10 = c.i.tv_warning;
                                                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                                                    if (textView6 != null) {
                                                                                        i10 = c.i.vpn_card;
                                                                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                                                                        if (tPConstraintCardView2 != null) {
                                                                                            i10 = c.i.vpn_content_tv;
                                                                                            TextView textView7 = (TextView) d.a(view2, i10);
                                                                                            if (textView7 != null) {
                                                                                                i10 = c.i.vpn_iv;
                                                                                                ImageView imageView = (ImageView) d.a(view2, i10);
                                                                                                if (imageView != null) {
                                                                                                    i10 = c.i.vpn_title_tv;
                                                                                                    TextView textView8 = (TextView) d.a(view2, i10);
                                                                                                    if (textView8 != null) {
                                                                                                        return new o(constraintLayout, button, tPPasteDisableEditText, tPPasteDisableEditText2, tPPasteDisableEditText3, tPPasteDisableEditText4, layer, layer2, nestedScrollView, tPConstraintCardView, constraintLayout, materialDivider, tPMaterialToolBar, textView, tPTextView, textView2, textView3, textView4, textView5, tPUnderlineButton, tPTextView2, textView6, tPConstraintCardView2, textView7, imageView, textView8);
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
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_public_ip_lookup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66592a;
    }
}
