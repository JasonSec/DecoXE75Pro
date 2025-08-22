package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33597a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f33598b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33599c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33600d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f33601e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33602f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f33603g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f33604h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Layer f33605i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f33606j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33607k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f33608l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f33609m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f33610n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f33611o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f33612p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f33613q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f33614r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final Layer f33615s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f33616t;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull MaterialDivider materialDivider, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TextView textView5, @NonNull Layer layer, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Group group, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TextView textView8, @NonNull Layer layer2, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f33597a = constraintLayout;
        this.f33598b = textView;
        this.f33599c = textView2;
        this.f33600d = textView3;
        this.f33601e = materialDivider;
        this.f33602f = textView4;
        this.f33603g = imageView;
        this.f33604h = textView5;
        this.f33605i = layer;
        this.f33606j = constraintLayout2;
        this.f33607k = textView6;
        this.f33608l = textView7;
        this.f33609m = tPTwoLineItemView;
        this.f33610n = group;
        this.f33611o = imageView2;
        this.f33612p = imageView3;
        this.f33613q = imageView4;
        this.f33614r = textView8;
        this.f33615s = layer2;
        this.f33616t = tPTwoLineItemView2;
    }

    @NonNull
    public static x a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.band_24;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.e.band_5;
            TextView textView2 = (TextView) d.a(view2, i10);
            if (textView2 != null) {
                i10 = c.e.band_6;
                TextView textView3 = (TextView) d.a(view2, i10);
                if (textView3 != null) {
                    i10 = c.e.band_divider;
                    MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                    if (materialDivider != null) {
                        i10 = c.e.lan_off;
                        TextView textView4 = (TextView) d.a(view2, i10);
                        if (textView4 != null) {
                            i10 = c.e.lan_switch;
                            ImageView imageView = (ImageView) d.a(view2, i10);
                            if (imageView != null) {
                                i10 = c.e.lan_title;
                                TextView textView5 = (TextView) d.a(view2, i10);
                                if (textView5 != null) {
                                    i10 = c.e.ly_lan;
                                    Layer layer = (Layer) d.a(view2, i10);
                                    if (layer != null) {
                                        i10 = c.e.mode_introduce_cv;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                        if (constraintLayout != null) {
                                            i10 = c.e.power_mode_description;
                                            TextView textView6 = (TextView) d.a(view2, i10);
                                            if (textView6 != null) {
                                                i10 = c.e.power_mode_title;
                                                TextView textView7 = (TextView) d.a(view2, i10);
                                                if (textView7 != null) {
                                                    i10 = c.e.power_save_estimate;
                                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView != null) {
                                                        i10 = c.e.standby_group;
                                                        Group group = (Group) d.a(view2, i10);
                                                        if (group != null) {
                                                            i10 = c.e.switch_2_4;
                                                            ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                            if (imageView2 != null) {
                                                                i10 = c.e.switch_5;
                                                                ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                if (imageView3 != null) {
                                                                    i10 = c.e.switch_6;
                                                                    ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                                    if (imageView4 != null) {
                                                                        i10 = c.e.wifi_band_item_title;
                                                                        TextView textView8 = (TextView) d.a(view2, i10);
                                                                        if (textView8 != null) {
                                                                            i10 = c.e.wifi_band_ll;
                                                                            Layer layer2 = (Layer) d.a(view2, i10);
                                                                            if (layer2 != null) {
                                                                                i10 = c.e.wifi_state;
                                                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                if (tPTwoLineItemView2 != null) {
                                                                                    return new x((ConstraintLayout) view2, textView, textView2, textView3, materialDivider, textView4, imageView, textView5, layer, constraintLayout, textView6, textView7, tPTwoLineItemView, group, imageView2, imageView3, imageView4, textView8, layer2, tPTwoLineItemView2);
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
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_power_mode_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33597a;
    }
}
