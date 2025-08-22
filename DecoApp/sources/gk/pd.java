package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.slider.Slider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84426a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Slider f84427b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84428c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Layer f84429d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Layer f84430e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Layer f84431f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Layer f84432g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Layer f84433h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Slider f84434i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f84435j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Slider f84436k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f84437l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Slider f84438m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f84439n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Slider f84440o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f84441p;

    private pd(@NonNull NestedScrollView nestedScrollView, @NonNull Slider slider, @NonNull TextView textView, @NonNull Layer layer, @NonNull Layer layer2, @NonNull Layer layer3, @NonNull Layer layer4, @NonNull Layer layer5, @NonNull Slider slider2, @NonNull TextView textView2, @NonNull Slider slider3, @NonNull TextView textView3, @NonNull Slider slider4, @NonNull TextView textView4, @NonNull Slider slider5, @NonNull TextView textView5) {
        this.f84426a = nestedScrollView;
        this.f84427b = slider;
        this.f84428c = textView;
        this.f84429d = layer;
        this.f84430e = layer2;
        this.f84431f = layer3;
        this.f84432g = layer4;
        this.f84433h = layer5;
        this.f84434i = slider2;
        this.f84435j = textView2;
        this.f84436k = slider3;
        this.f84437l = textView3;
        this.f84438m = slider4;
        this.f84439n = textView4;
        this.f84440o = slider5;
        this.f84441p = textView5;
    }

    @NonNull
    public static pd a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.chatting_slider;
        Slider slider = (Slider) d.a(view2, R.id.chatting_slider);
        if (slider != null) {
            i10 = R.id.chatting_tv;
            TextView textView = (TextView) d.a(view2, R.id.chatting_tv);
            if (textView != null) {
                i10 = R.id.cl_chatting;
                Layer layer = (Layer) d.a(view2, R.id.cl_chatting);
                if (layer != null) {
                    i10 = R.id.cl_downloading;
                    Layer layer2 = (Layer) d.a(view2, R.id.cl_downloading);
                    if (layer2 != null) {
                        i10 = R.id.cl_gaming;
                        Layer layer3 = (Layer) d.a(view2, R.id.cl_gaming);
                        if (layer3 != null) {
                            i10 = R.id.cl_streaming;
                            Layer layer4 = (Layer) d.a(view2, R.id.cl_streaming);
                            if (layer4 != null) {
                                i10 = R.id.cl_surfing;
                                Layer layer5 = (Layer) d.a(view2, R.id.cl_surfing);
                                if (layer5 != null) {
                                    i10 = R.id.downloading_slider;
                                    Slider slider2 = (Slider) d.a(view2, R.id.downloading_slider);
                                    if (slider2 != null) {
                                        i10 = R.id.downloading_tv;
                                        TextView textView2 = (TextView) d.a(view2, R.id.downloading_tv);
                                        if (textView2 != null) {
                                            i10 = R.id.gaming_slider;
                                            Slider slider3 = (Slider) d.a(view2, R.id.gaming_slider);
                                            if (slider3 != null) {
                                                i10 = R.id.gaming_tv;
                                                TextView textView3 = (TextView) d.a(view2, R.id.gaming_tv);
                                                if (textView3 != null) {
                                                    i10 = R.id.streaming_slider;
                                                    Slider slider4 = (Slider) d.a(view2, R.id.streaming_slider);
                                                    if (slider4 != null) {
                                                        i10 = R.id.streaming_tv;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.streaming_tv);
                                                        if (textView4 != null) {
                                                            i10 = R.id.surfing_slider;
                                                            Slider slider5 = (Slider) d.a(view2, R.id.surfing_slider);
                                                            if (slider5 != null) {
                                                                i10 = R.id.surfing_tv;
                                                                TextView textView5 = (TextView) d.a(view2, R.id.surfing_tv);
                                                                if (textView5 != null) {
                                                                    return new pd((NestedScrollView) view2, slider, textView, layer, layer2, layer3, layer4, layer5, slider2, textView2, slider3, textView3, slider4, textView4, slider5, textView5);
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
    public static pd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_qos_mode_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84426a;
    }
}
