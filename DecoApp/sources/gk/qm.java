package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84790a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84791b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84792c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f84793d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84794e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f84795f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84796g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f84797h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f84798i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f84799j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84800k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f84801l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84802m;

    private qm(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f84790a = nestedScrollView;
        this.f84791b = tPTwoLineItemView;
        this.f84792c = tPConstraintCardView;
        this.f84793d = tPTwoLineItemView2;
        this.f84794e = textView;
        this.f84795f = tPTwoLineItemView3;
        this.f84796g = tPTwoLineItemView4;
        this.f84797h = tPSingleLineItemView;
        this.f84798i = tPSingleLineItemView2;
        this.f84799j = tPConstraintCardView2;
        this.f84800k = textView2;
        this.f84801l = textView3;
        this.f84802m = textView4;
    }

    @NonNull
    public static qm a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.call_number;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.call_number);
        if (tPTwoLineItemView != null) {
            i10 = R.id.call_number_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.call_number_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.call_type;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.call_type);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.calling_time_tv;
                    TextView textView = (TextView) d.a(view2, R.id.calling_time_tv);
                    if (textView != null) {
                        i10 = R.id.device;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.device);
                        if (tPTwoLineItemView3 != null) {
                            i10 = R.id.device_number;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.device_number);
                            if (tPTwoLineItemView4 != null) {
                                i10 = R.id.exist_contact_tv;
                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.exist_contact_tv);
                                if (tPSingleLineItemView != null) {
                                    i10 = R.id.new_contact_tv;
                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.new_contact_tv);
                                    if (tPSingleLineItemView2 != null) {
                                        i10 = R.id.number_card;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.number_card);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = R.id.number_info_tv;
                                            TextView textView2 = (TextView) d.a(view2, R.id.number_info_tv);
                                            if (textView2 != null) {
                                                i10 = R.id.number_tv;
                                                TextView textView3 = (TextView) d.a(view2, R.id.number_tv);
                                                if (textView3 != null) {
                                                    i10 = R.id.transfer_info_tv;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.transfer_info_tv);
                                                    if (textView4 != null) {
                                                        return new qm((NestedScrollView) view2, tPTwoLineItemView, tPConstraintCardView, tPTwoLineItemView2, textView, tPTwoLineItemView3, tPTwoLineItemView4, tPSingleLineItemView, tPSingleLineItemView2, tPConstraintCardView2, textView2, textView3, textView4);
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
    public static qm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_call_log_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84790a;
    }
}
