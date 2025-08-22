package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82141a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f82142b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f82143c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f82144d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82145e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82146f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f82147g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82148h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f82149i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82150j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f82151k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final MaterialDivider f82152l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82153m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82154n;

    private gf(@NonNull ConstraintLayout constraintLayout, @NonNull Layer layer, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout4, @NonNull MaterialDivider materialDivider2, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.f82141a = constraintLayout;
        this.f82142b = layer;
        this.f82143c = constraintLayout2;
        this.f82144d = materialDivider;
        this.f82145e = textView;
        this.f82146f = textView2;
        this.f82147g = constraintLayout3;
        this.f82148h = textView3;
        this.f82149i = tPTwoLineItemView;
        this.f82150j = textView4;
        this.f82151k = constraintLayout4;
        this.f82152l = materialDivider2;
        this.f82153m = textView5;
        this.f82154n = textView6;
    }

    @NonNull
    public static gf a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.device_speed_layer;
        Layer layer = (Layer) d.a(view2, R.id.device_speed_layer);
        if (layer != null) {
            i10 = R.id.download_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.download_cl);
            if (constraintLayout != null) {
                i10 = R.id.download_speed_divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.download_speed_divider);
                if (materialDivider != null) {
                    i10 = R.id.download_speed_tv;
                    TextView textView = (TextView) d.a(view2, R.id.download_speed_tv);
                    if (textView != null) {
                        i10 = R.id.download_tv;
                        TextView textView2 = (TextView) d.a(view2, R.id.download_tv);
                        if (textView2 != null) {
                            i10 = R.id.signal_group;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.signal_group);
                            if (constraintLayout2 != null) {
                                i10 = R.id.signal_level_tv;
                                TextView textView3 = (TextView) d.a(view2, R.id.signal_level_tv);
                                if (textView3 != null) {
                                    i10 = R.id.signal_lv;
                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.signal_lv);
                                    if (tPTwoLineItemView != null) {
                                        i10 = R.id.signal_tv;
                                        TextView textView4 = (TextView) d.a(view2, R.id.signal_tv);
                                        if (textView4 != null) {
                                            i10 = R.id.upload_cl;
                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, R.id.upload_cl);
                                            if (constraintLayout3 != null) {
                                                i10 = R.id.upload_speed_divider;
                                                MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.upload_speed_divider);
                                                if (materialDivider2 != null) {
                                                    i10 = R.id.upload_speed_tv;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.upload_speed_tv);
                                                    if (textView5 != null) {
                                                        i10 = R.id.upload_tv;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.upload_tv);
                                                        if (textView6 != null) {
                                                            return new gf((ConstraintLayout) view2, layer, constraintLayout, materialDivider, textView, textView2, constraintLayout2, textView3, tPTwoLineItemView, textView4, constraintLayout3, materialDivider2, textView5, textView6);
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
    public static gf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_device_network_state, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82141a;
    }
}
