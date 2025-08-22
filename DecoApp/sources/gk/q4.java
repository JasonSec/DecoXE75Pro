package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84628a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f84629b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84630c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84631d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f84632e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f84633f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84634g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f84635h;

    private q4(@NonNull ConstraintLayout constraintLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f84628a = constraintLayout;
        this.f84629b = tPListSectionView;
        this.f84630c = tPConstraintCardView;
        this.f84631d = tPTwoLineItemView;
        this.f84632e = materialCardView;
        this.f84633f = tPSingleLineItemView;
        this.f84634g = textView;
        this.f84635h = tPTwoLineItemView2;
    }

    @NonNull
    public static q4 a(@NonNull View view) {
        int i10 = R.id.alert_method_title;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.alert_method_title);
        if (tPListSectionView != null) {
            i10 = R.id.connection_alerts_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.connection_alerts_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.email_alerts_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.email_alerts_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.new_device_alerts_card;
                    MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.new_device_alerts_card);
                    if (materialCardView != null) {
                        i10 = R.id.new_device_alerts_sw;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.new_device_alerts_sw);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.new_device_alerts_tv;
                            TextView textView = (TextView) d.a(view, R.id.new_device_alerts_tv);
                            if (textView != null) {
                                i10 = R.id.push_notification_item;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.push_notification_item);
                                if (tPTwoLineItemView2 != null) {
                                    return new q4((ConstraintLayout) view, tPListSectionView, tPConstraintCardView, tPTwoLineItemView, materialCardView, tPSingleLineItemView, textView, tPTwoLineItemView2);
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
    public static q4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_new_device_alerts, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84628a;
    }
}
