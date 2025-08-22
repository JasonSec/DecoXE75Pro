package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPWheelView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80414a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80415b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80416c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f80417d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f80418e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f80419f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80420g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPWheelView f80421h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f80422i;

    private a3(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TPWheelView tPWheelView, @NonNull g gVar) {
        this.f80414a = constraintLayout;
        this.f80415b = tPConstraintCardView;
        this.f80416c = textView;
        this.f80417d = tPTwoLineItemView;
        this.f80418e = tPTwoLineItemView2;
        this.f80419f = tPConstraintCardView2;
        this.f80420g = textView2;
        this.f80421h = tPWheelView;
        this.f80422i = gVar;
    }

    @NonNull
    public static a3 a(@NonNull View view) {
        int i10 = R.id.auto_enabled_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.auto_enabled_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.auto_enabled_tip;
            TextView textView = (TextView) d.a(view, R.id.auto_enabled_tip);
            if (textView != null) {
                i10 = R.id.auto_update_enable;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.auto_update_enable);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.auto_update_time;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.auto_update_time);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.auto_update_time_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.auto_update_time_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.auto_update_time_tip;
                            TextView textView2 = (TextView) d.a(view, R.id.auto_update_time_tip);
                            if (textView2 != null) {
                                i10 = R.id.loop_view;
                                TPWheelView tPWheelView = (TPWheelView) d.a(view, R.id.loop_view);
                                if (tPWheelView != null) {
                                    i10 = R.id.toolbar;
                                    View a10 = d.a(view, R.id.toolbar);
                                    if (a10 != null) {
                                        return new a3((ConstraintLayout) view, tPConstraintCardView, textView, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView2, textView2, tPWheelView, g.a(a10));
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
    public static a3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_firmware_auto_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80414a;
    }
}
