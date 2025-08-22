package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.slider.Slider;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ed implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81624a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f81625b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f81626c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f81627d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f81628e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialDivider f81629f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81630g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPLoadingIndicator f81631h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final MaterialDivider f81632i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f81633j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f81634k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final LinearLayout f81635l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Slider f81636m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f81637n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f81638o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPLoadingIndicator f81639p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final MaterialDivider f81640q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Group f81641r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f81642s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final LinearLayout f81643t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final Slider f81644u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f81645v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTwoLineItemView f81646w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPTwoLineItemView f81647x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f81648y;

    private ed(@NonNull ConstraintLayout constraintLayout, @NonNull Layer layer, @NonNull Layer layer2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull MaterialDivider materialDivider2, @NonNull Group group, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull Slider slider, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull MaterialDivider materialDivider3, @NonNull Group group2, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout2, @NonNull Slider slider2, @NonNull TextView textView4, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView5) {
        this.f81624a = constraintLayout;
        this.f81625b = layer;
        this.f81626c = layer2;
        this.f81627d = tPUnderlineButton;
        this.f81628e = constraintLayout2;
        this.f81629f = materialDivider;
        this.f81630g = textView;
        this.f81631h = tPLoadingIndicator;
        this.f81632i = materialDivider2;
        this.f81633j = group;
        this.f81634k = imageView;
        this.f81635l = linearLayout;
        this.f81636m = slider;
        this.f81637n = textView2;
        this.f81638o = textView3;
        this.f81639p = tPLoadingIndicator2;
        this.f81640q = materialDivider3;
        this.f81641r = group2;
        this.f81642s = imageView2;
        this.f81643t = linearLayout2;
        this.f81644u = slider2;
        this.f81645v = textView4;
        this.f81646w = tPTwoLineItemView;
        this.f81647x = tPTwoLineItemView2;
        this.f81648y = textView5;
    }

    @NonNull
    public static ed a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cl_voice_first_play;
        Layer layer = (Layer) d.a(view2, R.id.cl_voice_first_play);
        if (layer != null) {
            i10 = R.id.cl_voice_second_play;
            Layer layer2 = (Layer) d.a(view2, R.id.cl_voice_second_play);
            if (layer2 != null) {
                i10 = R.id.show_more_tv;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.show_more_tv);
                if (tPUnderlineButton != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                    i10 = R.id.title_divider;
                    MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.title_divider);
                    if (materialDivider != null) {
                        i10 = R.id.voice_first_duration;
                        TextView textView = (TextView) d.a(view2, R.id.voice_first_duration);
                        if (textView != null) {
                            i10 = R.id.voice_first_indicator;
                            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.voice_first_indicator);
                            if (tPLoadingIndicator != null) {
                                i10 = R.id.voice_first_play_divider;
                                MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.voice_first_play_divider);
                                if (materialDivider2 != null) {
                                    i10 = R.id.voice_first_play_group;
                                    Group group = (Group) d.a(view2, R.id.voice_first_play_group);
                                    if (group != null) {
                                        i10 = R.id.voice_first_play_iv;
                                        ImageView imageView = (ImageView) d.a(view2, R.id.voice_first_play_iv);
                                        if (imageView != null) {
                                            i10 = R.id.voice_first_play_ll;
                                            LinearLayout linearLayout = (LinearLayout) d.a(view2, R.id.voice_first_play_ll);
                                            if (linearLayout != null) {
                                                i10 = R.id.voice_first_play_slider;
                                                Slider slider = (Slider) d.a(view2, R.id.voice_first_play_slider);
                                                if (slider != null) {
                                                    i10 = R.id.voice_first_play_time;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.voice_first_play_time);
                                                    if (textView2 != null) {
                                                        i10 = R.id.voice_second_duration;
                                                        TextView textView3 = (TextView) d.a(view2, R.id.voice_second_duration);
                                                        if (textView3 != null) {
                                                            i10 = R.id.voice_second_indicator;
                                                            TPLoadingIndicator tPLoadingIndicator2 = (TPLoadingIndicator) d.a(view2, R.id.voice_second_indicator);
                                                            if (tPLoadingIndicator2 != null) {
                                                                i10 = R.id.voice_second_play_divider;
                                                                MaterialDivider materialDivider3 = (MaterialDivider) d.a(view2, R.id.voice_second_play_divider);
                                                                if (materialDivider3 != null) {
                                                                    i10 = R.id.voice_second_play_group;
                                                                    Group group2 = (Group) d.a(view2, R.id.voice_second_play_group);
                                                                    if (group2 != null) {
                                                                        i10 = R.id.voice_second_play_iv;
                                                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.voice_second_play_iv);
                                                                        if (imageView2 != null) {
                                                                            i10 = R.id.voice_second_play_ll;
                                                                            LinearLayout linearLayout2 = (LinearLayout) d.a(view2, R.id.voice_second_play_ll);
                                                                            if (linearLayout2 != null) {
                                                                                i10 = R.id.voice_second_play_slider;
                                                                                Slider slider2 = (Slider) d.a(view2, R.id.voice_second_play_slider);
                                                                                if (slider2 != null) {
                                                                                    i10 = R.id.voice_second_play_time;
                                                                                    TextView textView4 = (TextView) d.a(view2, R.id.voice_second_play_time);
                                                                                    if (textView4 != null) {
                                                                                        i10 = R.id.voicemail_first_lv;
                                                                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.voicemail_first_lv);
                                                                                        if (tPTwoLineItemView != null) {
                                                                                            i10 = R.id.voicemail_second_lv;
                                                                                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.voicemail_second_lv);
                                                                                            if (tPTwoLineItemView2 != null) {
                                                                                                i10 = R.id.voicemail_title;
                                                                                                TextView textView5 = (TextView) d.a(view2, R.id.voicemail_title);
                                                                                                if (textView5 != null) {
                                                                                                    return new ed(constraintLayout, layer, layer2, tPUnderlineButton, constraintLayout, materialDivider, textView, tPLoadingIndicator, materialDivider2, group, imageView, linearLayout, slider, textView2, textView3, tPLoadingIndicator2, materialDivider3, group2, imageView2, linearLayout2, slider2, textView4, tPTwoLineItemView, tPTwoLineItemView2, textView5);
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
    public static ed c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ed d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_voicemail_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81624a;
    }
}
