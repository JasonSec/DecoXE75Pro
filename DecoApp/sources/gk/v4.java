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
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class v4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85836a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f85837b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85838c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f85839d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ek f85840e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85841f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85842g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85843h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85844i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f85845j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f85846k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f85847l;

    private v4(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull g gVar) {
        this.f85836a = constraintLayout;
        this.f85837b = tPSingleLineItemView;
        this.f85838c = tPSingleLineItemView2;
        this.f85839d = tPTwoLineItemView;
        this.f85840e = ekVar;
        this.f85841f = tPConstraintCardView;
        this.f85842g = textView;
        this.f85843h = tPConstraintCardView2;
        this.f85844i = textView2;
        this.f85845j = tPTwoLineItemView2;
        this.f85846k = tPTwoLineItemView3;
        this.f85847l = gVar;
    }

    @NonNull
    public static v4 a(@NonNull View view) {
        int i10 = R.id.detection_mode_dual;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.detection_mode_dual);
        if (tPSingleLineItemView != null) {
            i10 = R.id.detection_mode_single;
            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.detection_mode_single);
            if (tPSingleLineItemView2 != null) {
                i10 = R.id.dns_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.dns_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.manager_tip_layout;
                    View a10 = d.a(view, R.id.manager_tip_layout);
                    if (a10 != null) {
                        ek a11 = ek.a(a10);
                        i10 = R.id.offline_detection_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.offline_detection_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.offline_detection_disable_hint;
                            TextView textView = (TextView) d.a(view, R.id.offline_detection_disable_hint);
                            if (textView != null) {
                                i10 = R.id.offline_detection_mode_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.offline_detection_mode_card);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.offline_detection_mode_tips_tv;
                                    TextView textView2 = (TextView) d.a(view, R.id.offline_detection_mode_tips_tv);
                                    if (textView2 != null) {
                                        i10 = R.id.ping_ipv4_item;
                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.ping_ipv4_item);
                                        if (tPTwoLineItemView2 != null) {
                                            i10 = R.id.ping_ipv6_item;
                                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.ping_ipv6_item);
                                            if (tPTwoLineItemView3 != null) {
                                                i10 = R.id.toolbar;
                                                View a12 = d.a(view, R.id.toolbar);
                                                if (a12 != null) {
                                                    return new v4((ConstraintLayout) view, tPSingleLineItemView, tPSingleLineItemView2, tPTwoLineItemView, a11, tPConstraintCardView, textView, tPConstraintCardView2, textView2, tPTwoLineItemView2, tPTwoLineItemView3, g.a(a12));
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
    public static v4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_offline_detection, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85836a;
    }
}
