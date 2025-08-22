package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.slider.Slider;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ws implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86285a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f86286b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86287c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f86288d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f86289e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f86290f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f86291g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f86292h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Slider f86293i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f86294j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f86295k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f86296l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f86297m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPListSectionView f86298n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f86299o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f86300p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Slider f86301q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPSingleLineItemView f86302r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f86303s;

    private ws(@NonNull NestedScrollView nestedScrollView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull Slider slider, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPListSectionView tPListSectionView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull Slider slider2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView5) {
        this.f86285a = nestedScrollView;
        this.f86286b = tPTextField;
        this.f86287c = tPConstraintCardView;
        this.f86288d = tPSingleLineItemView;
        this.f86289e = tPConstraintCardView2;
        this.f86290f = tPListSectionView;
        this.f86291g = imageView;
        this.f86292h = imageView2;
        this.f86293i = slider;
        this.f86294j = tPConstraintCardView3;
        this.f86295k = tPTwoLineItemView;
        this.f86296l = button;
        this.f86297m = tPConstraintCardView4;
        this.f86298n = tPListSectionView2;
        this.f86299o = imageView3;
        this.f86300p = imageView4;
        this.f86301q = slider2;
        this.f86302r = tPSingleLineItemView2;
        this.f86303s = tPConstraintCardView5;
    }

    @NonNull
    public static ws a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.device_title_mtv;
        TPTextField tPTextField = (TPTextField) d.a(view2, R.id.device_title_mtv);
        if (tPTextField != null) {
            i10 = R.id.device_title_mtv_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.device_title_mtv_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.incoming;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.incoming);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.mic_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.mic_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.mic_gain_tv;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.mic_gain_tv);
                        if (tPListSectionView != null) {
                            i10 = R.id.mic_high_iv;
                            ImageView imageView = (ImageView) d.a(view2, R.id.mic_high_iv);
                            if (imageView != null) {
                                i10 = R.id.mic_low_iv;
                                ImageView imageView2 = (ImageView) d.a(view2, R.id.mic_low_iv);
                                if (imageView2 != null) {
                                    i10 = R.id.mic_setting_bar;
                                    Slider slider = (Slider) d.a(view2, R.id.mic_setting_bar);
                                    if (slider != null) {
                                        i10 = R.id.out_in_card;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.out_in_card);
                                        if (tPConstraintCardView3 != null) {
                                            i10 = R.id.outgoing;
                                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.outgoing);
                                            if (tPTwoLineItemView != null) {
                                                i10 = R.id.ring_bt;
                                                Button button = (Button) d.a(view2, R.id.ring_bt);
                                                if (button != null) {
                                                    i10 = R.id.speaker_card;
                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.speaker_card);
                                                    if (tPConstraintCardView4 != null) {
                                                        i10 = R.id.speaker_gain_tv;
                                                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.speaker_gain_tv);
                                                        if (tPListSectionView2 != null) {
                                                            i10 = R.id.speaker_high_iv;
                                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.speaker_high_iv);
                                                            if (imageView3 != null) {
                                                                i10 = R.id.speaker_low_iv;
                                                                ImageView imageView4 = (ImageView) d.a(view2, R.id.speaker_low_iv);
                                                                if (imageView4 != null) {
                                                                    i10 = R.id.speaker_setting_bar;
                                                                    Slider slider2 = (Slider) d.a(view2, R.id.speaker_setting_bar);
                                                                    if (slider2 != null) {
                                                                        i10 = R.id.vad;
                                                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.vad);
                                                                        if (tPSingleLineItemView2 != null) {
                                                                            i10 = R.id.vad_card;
                                                                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.vad_card);
                                                                            if (tPConstraintCardView5 != null) {
                                                                                return new ws((NestedScrollView) view2, tPTextField, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, tPListSectionView, imageView, imageView2, slider, tPConstraintCardView3, tPTwoLineItemView, button, tPConstraintCardView4, tPListSectionView2, imageView3, imageView4, slider2, tPSingleLineItemView2, tPConstraintCardView5);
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
    public static ws c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ws d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_telephony_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86285a;
    }
}
