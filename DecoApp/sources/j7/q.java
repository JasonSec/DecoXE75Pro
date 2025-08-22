package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33484a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f33485b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTimePickerView f33486c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33487d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f33488e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f33489f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33490g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f33491h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f33492i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f33493j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33494k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPThreeLineItemView f33495l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f33496m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f33497n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Group f33498o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f33499p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTextView f33500q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTimePickerView f33501r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f33502s;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTimePickerView tPTimePickerView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView, @NonNull TPThreeLineItemView tPThreeLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull Group group2, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TPTimePickerView tPTimePickerView2, @NonNull TPTwoLineItemView tPTwoLineItemView4) {
        this.f33484a = constraintLayout;
        this.f33485b = tPSingleLineItemView;
        this.f33486c = tPTimePickerView;
        this.f33487d = tPTwoLineItemView;
        this.f33488e = tPConstraintCardView;
        this.f33489f = button;
        this.f33490g = tPTwoLineItemView2;
        this.f33491h = tPConstraintCardView2;
        this.f33492i = group;
        this.f33493j = tPSingleLineItemView2;
        this.f33494k = textView;
        this.f33495l = tPThreeLineItemView;
        this.f33496m = tPTwoLineItemView3;
        this.f33497n = tPConstraintCardView3;
        this.f33498o = group2;
        this.f33499p = textView2;
        this.f33500q = tPTextView;
        this.f33501r = tPTimePickerView2;
        this.f33502s = tPTwoLineItemView4;
    }

    @NonNull
    public static q a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.always_on_tw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
        if (tPSingleLineItemView != null) {
            i10 = c.e.from_picker_view;
            TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view2, i10);
            if (tPTimePickerView != null) {
                i10 = c.e.from_tw;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.e.mode_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.e.next_btn;
                        Button button = (Button) d.a(view2, i10);
                        if (button != null) {
                            i10 = c.e.normal_tw;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView2 != null) {
                                i10 = c.e.period_cv;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                if (tPConstraintCardView2 != null) {
                                    i10 = c.e.period_group;
                                    Group group = (Group) d.a(view2, i10);
                                    if (group != null) {
                                        i10 = c.e.period_on_tw;
                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
                                        if (tPSingleLineItemView2 != null) {
                                            i10 = c.e.period_set_tip_tv;
                                            TextView textView = (TextView) d.a(view2, i10);
                                            if (textView != null) {
                                                i10 = c.e.power_tw;
                                                TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) d.a(view2, i10);
                                                if (tPThreeLineItemView != null) {
                                                    i10 = c.e.superpower_tw;
                                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView3 != null) {
                                                        i10 = c.e.time_cv;
                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                        if (tPConstraintCardView3 != null) {
                                                            i10 = c.e.time_group;
                                                            Group group2 = (Group) d.a(view2, i10);
                                                            if (group2 != null) {
                                                                i10 = c.e.time_set_tip_tv;
                                                                TextView textView2 = (TextView) d.a(view2, i10);
                                                                if (textView2 != null) {
                                                                    i10 = c.e.title_tv;
                                                                    TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                                    if (tPTextView != null) {
                                                                        i10 = c.e.to_picker_view;
                                                                        TPTimePickerView tPTimePickerView2 = (TPTimePickerView) d.a(view2, i10);
                                                                        if (tPTimePickerView2 != null) {
                                                                            i10 = c.e.to_tw;
                                                                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                                                                            if (tPTwoLineItemView4 != null) {
                                                                                return new q((ConstraintLayout) view2, tPSingleLineItemView, tPTimePickerView, tPTwoLineItemView, tPConstraintCardView, button, tPTwoLineItemView2, tPConstraintCardView2, group, tPSingleLineItemView2, textView, tPThreeLineItemView, tPTwoLineItemView3, tPConstraintCardView3, group2, textView2, tPTextView, tPTimePickerView2, tPTwoLineItemView4);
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
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_mode_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33484a;
    }
}
