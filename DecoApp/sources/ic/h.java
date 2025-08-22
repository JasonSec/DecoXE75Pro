package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.TPPasteDisableEditText;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66416a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f66417b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPPasteDisableEditText f66418c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPPasteDisableEditText f66419d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPPasteDisableEditText f66420e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final EditText f66421f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Layer f66422g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Layer f66423h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final NestedScrollView f66424i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f66425j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialDivider f66426k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPMaterialToolBar f66427l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f66428m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f66429n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f66430o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f66431p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f66432q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f66433r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTextView f66434s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f66435t;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPPasteDisableEditText tPPasteDisableEditText, @NonNull TPPasteDisableEditText tPPasteDisableEditText2, @NonNull TPPasteDisableEditText tPPasteDisableEditText3, @NonNull EditText editText, @NonNull Layer layer, @NonNull Layer layer2, @NonNull NestedScrollView nestedScrollView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPTextView tPTextView2, @NonNull TextView textView6) {
        this.f66416a = constraintLayout;
        this.f66417b = button;
        this.f66418c = tPPasteDisableEditText;
        this.f66419d = tPPasteDisableEditText2;
        this.f66420e = tPPasteDisableEditText3;
        this.f66421f = editText;
        this.f66422g = layer;
        this.f66423h = layer2;
        this.f66424i = nestedScrollView;
        this.f66425j = constraintLayout2;
        this.f66426k = materialDivider;
        this.f66427l = tPMaterialToolBar;
        this.f66428m = textView;
        this.f66429n = textView2;
        this.f66430o = textView3;
        this.f66431p = tPTextView;
        this.f66432q = textView4;
        this.f66433r = textView5;
        this.f66434s = tPTextView2;
        this.f66435t = textView6;
    }

    @NonNull
    public static h a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.btn_lookup;
        Button button = (Button) d.a(view2, i10);
        if (button != null) {
            i10 = c.i.et_mac_address_1;
            TPPasteDisableEditText tPPasteDisableEditText = (TPPasteDisableEditText) d.a(view2, i10);
            if (tPPasteDisableEditText != null) {
                i10 = c.i.et_mac_address_2;
                TPPasteDisableEditText tPPasteDisableEditText2 = (TPPasteDisableEditText) d.a(view2, i10);
                if (tPPasteDisableEditText2 != null) {
                    i10 = c.i.et_mac_address_3;
                    TPPasteDisableEditText tPPasteDisableEditText3 = (TPPasteDisableEditText) d.a(view2, i10);
                    if (tPPasteDisableEditText3 != null) {
                        i10 = c.i.input_layer;
                        EditText editText = (EditText) d.a(view2, i10);
                        if (editText != null) {
                            i10 = c.i.location_layer;
                            Layer layer = (Layer) d.a(view2, i10);
                            if (layer != null) {
                                i10 = c.i.manufacture_layer;
                                Layer layer2 = (Layer) d.a(view2, i10);
                                if (layer2 != null) {
                                    i10 = c.i.nested_scroll_view_result;
                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, i10);
                                    if (nestedScrollView != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                        i10 = c.i.section_divider;
                                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                                        if (materialDivider != null) {
                                            i10 = c.i.toolbar;
                                            TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, i10);
                                            if (tPMaterialToolBar != null) {
                                                i10 = c.i.tv_enter_mac;
                                                TextView textView = (TextView) d.a(view2, i10);
                                                if (textView != null) {
                                                    i10 = c.i.tv_location;
                                                    TextView textView2 = (TextView) d.a(view2, i10);
                                                    if (textView2 != null) {
                                                        i10 = c.i.tv_location_detail;
                                                        TextView textView3 = (TextView) d.a(view2, i10);
                                                        if (textView3 != null) {
                                                            i10 = c.i.tv_mac;
                                                            TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                            if (tPTextView != null) {
                                                                i10 = c.i.tv_manufacture;
                                                                TextView textView4 = (TextView) d.a(view2, i10);
                                                                if (textView4 != null) {
                                                                    i10 = c.i.tv_manufacture_detail;
                                                                    TextView textView5 = (TextView) d.a(view2, i10);
                                                                    if (textView5 != null) {
                                                                        i10 = c.i.tv_title;
                                                                        TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                                        if (tPTextView2 != null) {
                                                                            i10 = c.i.tv_warning;
                                                                            TextView textView6 = (TextView) d.a(view2, i10);
                                                                            if (textView6 != null) {
                                                                                return new h(constraintLayout, button, tPPasteDisableEditText, tPPasteDisableEditText2, tPPasteDisableEditText3, editText, layer, layer2, nestedScrollView, constraintLayout, materialDivider, tPMaterialToolBar, textView, textView2, textView3, tPTextView, textView4, textView5, tPTextView2, textView6);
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
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_mac_lookup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66416a;
    }
}
