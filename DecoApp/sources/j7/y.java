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

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33617a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTimePickerView f33618b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33619c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f33620d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f33621e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f33622f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33623g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f33624h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTimePickerView f33625i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f33626j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33627k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f33628l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f33629m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f33630n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f33631o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f33632p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Button f33633q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Button f33634r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f33635s;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull TPTimePickerView tPTimePickerView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Group group, @NonNull Button button, @NonNull Group group2, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPTimePickerView tPTimePickerView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull Button button2, @NonNull Button button3, @NonNull TextView textView4) {
        this.f33617a = constraintLayout;
        this.f33618b = tPTimePickerView;
        this.f33619c = tPTwoLineItemView;
        this.f33620d = group;
        this.f33621e = button;
        this.f33622f = group2;
        this.f33623g = textView;
        this.f33624h = tPTextView;
        this.f33625i = tPTimePickerView2;
        this.f33626j = tPTwoLineItemView2;
        this.f33627k = textView2;
        this.f33628l = tPSingleLineItemView;
        this.f33629m = tPConstraintCardView;
        this.f33630n = textView3;
        this.f33631o = tPConstraintCardView2;
        this.f33632p = imageView;
        this.f33633q = button2;
        this.f33634r = button3;
        this.f33635s = textView4;
    }

    @NonNull
    public static y a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.from_picker_view;
        TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view2, i10);
        if (tPTimePickerView != null) {
            i10 = c.e.from_tw;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.e.guide_group;
                Group group = (Group) d.a(view2, i10);
                if (group != null) {
                    i10 = c.e.next_btn;
                    Button button = (Button) d.a(view2, i10);
                    if (button != null) {
                        i10 = c.e.set_cl;
                        Group group2 = (Group) d.a(view2, i10);
                        if (group2 != null) {
                            i10 = c.e.tips_tv;
                            TextView textView = (TextView) d.a(view2, i10);
                            if (textView != null) {
                                i10 = c.e.title_tv;
                                TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                if (tPTextView != null) {
                                    i10 = c.e.to_picker_view;
                                    TPTimePickerView tPTimePickerView2 = (TPTimePickerView) d.a(view2, i10);
                                    if (tPTimePickerView2 != null) {
                                        i10 = c.e.to_tw;
                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                        if (tPTwoLineItemView2 != null) {
                                            i10 = c.e.wifi_off_tip;
                                            TextView textView2 = (TextView) d.a(view2, i10);
                                            if (textView2 != null) {
                                                i10 = c.e.wifi_schedule_24_btn;
                                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                                                if (tPSingleLineItemView != null) {
                                                    i10 = c.e.wifi_schedule_24_btn_cv;
                                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                                                    if (tPConstraintCardView != null) {
                                                        i10 = c.e.wifi_schedule_24_tips_tv;
                                                        TextView textView3 = (TextView) d.a(view2, i10);
                                                        if (textView3 != null) {
                                                            i10 = c.e.wifi_schedule_cv;
                                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                                            if (tPConstraintCardView2 != null) {
                                                                i10 = c.e.wifi_schedule_iv;
                                                                ImageView imageView = (ImageView) d.a(view2, i10);
                                                                if (imageView != null) {
                                                                    i10 = c.e.wifi_schedule_off_tv;
                                                                    Button button2 = (Button) d.a(view2, i10);
                                                                    if (button2 != null) {
                                                                        i10 = c.e.wifi_schedule_set_btn;
                                                                        Button button3 = (Button) d.a(view2, i10);
                                                                        if (button3 != null) {
                                                                            i10 = c.e.wifi_schedule_tips_tv;
                                                                            TextView textView4 = (TextView) d.a(view2, i10);
                                                                            if (textView4 != null) {
                                                                                return new y((ConstraintLayout) view2, tPTimePickerView, tPTwoLineItemView, group, button, group2, textView, tPTextView, tPTimePickerView2, tPTwoLineItemView2, textView2, tPSingleLineItemView, tPConstraintCardView, textView3, tPConstraintCardView2, imageView, button2, button3, textView4);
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
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_wifi_schedule_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33617a;
    }
}
