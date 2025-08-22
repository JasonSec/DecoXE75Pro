package gk;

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
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84374a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f84375b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84376c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f84377d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84378e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84379f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84380g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f84381h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f84382i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f84383j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f84384k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f84385l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84386m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f84387n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Button f84388o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f84389p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTimePickerView f84390q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTimePickerView f84391r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f84392s;

    private p7(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Group group2, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull Button button, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTimePickerView tPTimePickerView, @NonNull TPTimePickerView tPTimePickerView2, @NonNull TextView textView5) {
        this.f84374a = constraintLayout;
        this.f84375b = group;
        this.f84376c = tPConstraintCardView;
        this.f84377d = tPSingleLineItemView;
        this.f84378e = textView;
        this.f84379f = textView2;
        this.f84380g = textView3;
        this.f84381h = tPConstraintCardView2;
        this.f84382i = tPSingleLineItemView2;
        this.f84383j = tPConstraintCardView3;
        this.f84384k = tPTwoLineItemView;
        this.f84385l = group2;
        this.f84386m = textView4;
        this.f84387n = imageView;
        this.f84388o = button;
        this.f84389p = tPTwoLineItemView2;
        this.f84390q = tPTimePickerView;
        this.f84391r = tPTimePickerView2;
        this.f84392s = textView5;
    }

    @NonNull
    public static p7 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.guide_group;
        Group group = (Group) d.a(view2, R.id.guide_group);
        if (group != null) {
            i10 = R.id.wifi_off_time_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.wifi_off_time_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.wifi_off_time_sw;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.wifi_off_time_sw);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.wifi_off_time_tip;
                    TextView textView = (TextView) d.a(view2, R.id.wifi_off_time_tip);
                    if (textView != null) {
                        i10 = R.id.wifi_off_tip;
                        TextView textView2 = (TextView) d.a(view2, R.id.wifi_off_tip);
                        if (textView2 != null) {
                            i10 = R.id.wifi_schedule_24_tips_tv;
                            TextView textView3 = (TextView) d.a(view2, R.id.wifi_schedule_24_tips_tv);
                            if (textView3 != null) {
                                i10 = R.id.wifi_schedule_band24_cv;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.wifi_schedule_band24_cv);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.wifi_schedule_band24_sw;
                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.wifi_schedule_band24_sw);
                                    if (tPSingleLineItemView2 != null) {
                                        i10 = R.id.wifi_schedule_cv;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.wifi_schedule_cv);
                                        if (tPConstraintCardView3 != null) {
                                            i10 = R.id.wifi_schedule_end_time_iv;
                                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.wifi_schedule_end_time_iv);
                                            if (tPTwoLineItemView != null) {
                                                i10 = R.id.wifi_schedule_group;
                                                Group group2 = (Group) d.a(view2, R.id.wifi_schedule_group);
                                                if (group2 != null) {
                                                    i10 = R.id.wifi_schedule_introduction_tv;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.wifi_schedule_introduction_tv);
                                                    if (textView4 != null) {
                                                        i10 = R.id.wifi_schedule_iv;
                                                        ImageView imageView = (ImageView) d.a(view2, R.id.wifi_schedule_iv);
                                                        if (imageView != null) {
                                                            i10 = R.id.wifi_schedule_set_btn;
                                                            Button button = (Button) d.a(view2, R.id.wifi_schedule_set_btn);
                                                            if (button != null) {
                                                                i10 = R.id.wifi_schedule_start_time_iv;
                                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.wifi_schedule_start_time_iv);
                                                                if (tPTwoLineItemView2 != null) {
                                                                    i10 = R.id.wifi_schedule_time_end_time_picker;
                                                                    TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view2, R.id.wifi_schedule_time_end_time_picker);
                                                                    if (tPTimePickerView != null) {
                                                                        i10 = R.id.wifi_schedule_time_start_time_picker;
                                                                        TPTimePickerView tPTimePickerView2 = (TPTimePickerView) d.a(view2, R.id.wifi_schedule_time_start_time_picker);
                                                                        if (tPTimePickerView2 != null) {
                                                                            i10 = R.id.wifi_schedule_tips_tv;
                                                                            TextView textView5 = (TextView) d.a(view2, R.id.wifi_schedule_tips_tv);
                                                                            if (textView5 != null) {
                                                                                return new p7((ConstraintLayout) view2, group, tPConstraintCardView, tPSingleLineItemView, textView, textView2, textView3, tPConstraintCardView2, tPSingleLineItemView2, tPConstraintCardView3, tPTwoLineItemView, group2, textView4, imageView, button, tPTwoLineItemView2, tPTimePickerView, tPTimePickerView2, textView5);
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
    public static p7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wifi_schedule, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84374a;
    }
}
