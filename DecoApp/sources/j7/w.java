package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33579a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33580b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f33581c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33582d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTimePickerView f33583e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f33584f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33585g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTimePickerView f33586h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f33587i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f33588j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f33589k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f33590l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f33591m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Button f33592n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Group f33593o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPSingleLineItemView f33594p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f33595q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTextView f33596r;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTimePickerView tPTimePickerView, @NonNull ImageView imageView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTimePickerView tPTimePickerView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Button button, @NonNull Group group2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull ImageView imageView3, @NonNull TPTextView tPTextView) {
        this.f33579a = constraintLayout;
        this.f33580b = tPSingleLineItemView;
        this.f33581c = tPSingleLineItemView2;
        this.f33582d = tPTwoLineItemView;
        this.f33583e = tPTimePickerView;
        this.f33584f = imageView;
        this.f33585g = tPTwoLineItemView2;
        this.f33586h = tPTimePickerView2;
        this.f33587i = tPConstraintCardView;
        this.f33588j = textView;
        this.f33589k = imageView2;
        this.f33590l = group;
        this.f33591m = tPConstraintCardView2;
        this.f33592n = button;
        this.f33593o = group2;
        this.f33594p = tPSingleLineItemView3;
        this.f33595q = imageView3;
        this.f33596r = tPTextView;
    }

    @NonNull
    public static w a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.always_off_tw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.e.always_on_tw;
            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
            if (tPSingleLineItemView2 != null) {
                i10 = c.e.led_awake_time;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.e.led_awake_time_picker;
                    TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view2, i10);
                    if (tPTimePickerView != null) {
                        i10 = c.e.led_background_iv;
                        ImageView imageView = (ImageView) d.a(view2, i10);
                        if (imageView != null) {
                            i10 = c.e.led_bed_time;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView2 != null) {
                                i10 = c.e.led_bed_time_picker;
                                TPTimePickerView tPTimePickerView2 = (TPTimePickerView) d.a(view2, i10);
                                if (tPTimePickerView2 != null) {
                                    i10 = c.e.led_detail_cv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView != null) {
                                        i10 = c.e.led_detail_tips_tv;
                                        TextView textView = (TextView) d.a(view2, i10);
                                        if (textView != null) {
                                            i10 = c.e.led_foreground_iv;
                                            ImageView imageView2 = (ImageView) d.a(view2, i10);
                                            if (imageView2 != null) {
                                                i10 = c.e.led_group;
                                                Group group = (Group) d.a(view2, i10);
                                                if (group != null) {
                                                    i10 = c.e.mode_cv;
                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                                    if (tPConstraintCardView2 != null) {
                                                        i10 = c.e.next_btn;
                                                        Button button = (Button) d.a(view2, i10);
                                                        if (button != null) {
                                                            i10 = c.e.period_group;
                                                            Group group2 = (Group) d.a(view2, i10);
                                                            if (group2 != null) {
                                                                i10 = c.e.period_tw;
                                                                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, i10);
                                                                if (tPSingleLineItemView3 != null) {
                                                                    i10 = c.e.success_iv;
                                                                    ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                    if (imageView3 != null) {
                                                                        i10 = c.e.title_tv;
                                                                        TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                                        if (tPTextView != null) {
                                                                            return new w((ConstraintLayout) view2, tPSingleLineItemView, tPSingleLineItemView2, tPTwoLineItemView, tPTimePickerView, imageView, tPTwoLineItemView2, tPTimePickerView2, tPConstraintCardView, textView, imageView2, group, tPConstraintCardView2, button, group2, tPSingleLineItemView3, imageView3, tPTextView);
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
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_led_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33579a;
    }
}
