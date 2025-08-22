package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class es implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81720a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f81721b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81722c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81723d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Layer f81724e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81725f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81726g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Layer f81727h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81728i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81729j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Layer f81730k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f81731l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f81732m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Layer f81733n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f81734o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f81735p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTextView f81736q;

    private es(@NonNull ConstraintLayout constraintLayout, @NonNull Layer layer, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Layer layer2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Layer layer3, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull Layer layer4, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull Layer layer5, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TPTextView tPTextView) {
        this.f81720a = constraintLayout;
        this.f81721b = layer;
        this.f81722c = textView;
        this.f81723d = textView2;
        this.f81724e = layer2;
        this.f81725f = textView3;
        this.f81726g = textView4;
        this.f81727h = layer3;
        this.f81728i = textView5;
        this.f81729j = textView6;
        this.f81730k = layer4;
        this.f81731l = textView7;
        this.f81732m = textView8;
        this.f81733n = layer5;
        this.f81734o = textView9;
        this.f81735p = textView10;
        this.f81736q = tPTextView;
    }

    @NonNull
    public static es a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.description_layer;
        Layer layer = (Layer) d.a(view2, R.id.description_layer);
        if (layer != null) {
            i10 = R.id.description_note_tv;
            TextView textView = (TextView) d.a(view2, R.id.description_note_tv);
            if (textView != null) {
                i10 = R.id.description_title_tv;
                TextView textView2 = (TextView) d.a(view2, R.id.description_title_tv);
                if (textView2 != null) {
                    i10 = R.id.destination_layer;
                    Layer layer2 = (Layer) d.a(view2, R.id.destination_layer);
                    if (layer2 != null) {
                        i10 = R.id.destination_note_tv;
                        TextView textView3 = (TextView) d.a(view2, R.id.destination_note_tv);
                        if (textView3 != null) {
                            i10 = R.id.destination_title_tv;
                            TextView textView4 = (TextView) d.a(view2, R.id.destination_title_tv);
                            if (textView4 != null) {
                                i10 = R.id.gateway_layer;
                                Layer layer3 = (Layer) d.a(view2, R.id.gateway_layer);
                                if (layer3 != null) {
                                    i10 = R.id.gateway_note_tv;
                                    TextView textView5 = (TextView) d.a(view2, R.id.gateway_note_tv);
                                    if (textView5 != null) {
                                        i10 = R.id.gateway_title_tv;
                                        TextView textView6 = (TextView) d.a(view2, R.id.gateway_title_tv);
                                        if (textView6 != null) {
                                            i10 = R.id.interface_layer;
                                            Layer layer4 = (Layer) d.a(view2, R.id.interface_layer);
                                            if (layer4 != null) {
                                                i10 = R.id.interface_note_tv;
                                                TextView textView7 = (TextView) d.a(view2, R.id.interface_note_tv);
                                                if (textView7 != null) {
                                                    i10 = R.id.interface_title_tv;
                                                    TextView textView8 = (TextView) d.a(view2, R.id.interface_title_tv);
                                                    if (textView8 != null) {
                                                        i10 = R.id.subnet_layer;
                                                        Layer layer5 = (Layer) d.a(view2, R.id.subnet_layer);
                                                        if (layer5 != null) {
                                                            i10 = R.id.subnet_note_tv;
                                                            TextView textView9 = (TextView) d.a(view2, R.id.subnet_note_tv);
                                                            if (textView9 != null) {
                                                                i10 = R.id.subnet_title_tv;
                                                                TextView textView10 = (TextView) d.a(view2, R.id.subnet_title_tv);
                                                                if (textView10 != null) {
                                                                    i10 = R.id.title_tv;
                                                                    TPTextView tPTextView = (TPTextView) d.a(view2, R.id.title_tv);
                                                                    if (tPTextView != null) {
                                                                        return new es((ConstraintLayout) view2, layer, textView, textView2, layer2, textView3, textView4, layer3, textView5, textView6, layer4, textView7, textView8, layer5, textView9, textView10, tPTextView);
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
    public static es c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static es d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_route_static_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81720a;
    }
}
