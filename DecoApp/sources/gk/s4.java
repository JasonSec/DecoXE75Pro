package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85192a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85193b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f85194c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85195d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f85196e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85197f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f85198g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f85199h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f85200i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f85201j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85202k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final NestedScrollView f85203l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f85204m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f85205n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f85206o;

    private s4(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView2, @NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView3) {
        this.f85192a = constraintLayout;
        this.f85193b = tPConstraintCardView;
        this.f85194c = tPTwoLineItemView;
        this.f85195d = tPConstraintCardView2;
        this.f85196e = tPTwoLineItemView2;
        this.f85197f = textView;
        this.f85198g = tPConstraintCardView3;
        this.f85199h = recyclerView;
        this.f85200i = tPConstraintCardView4;
        this.f85201j = tPSingleLineItemView;
        this.f85202k = textView2;
        this.f85203l = nestedScrollView;
        this.f85204m = tPConstraintCardView5;
        this.f85205n = tPTwoLineItemView3;
        this.f85206o = textView3;
    }

    @NonNull
    public static s4 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.access_client_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.access_client_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.access_client_lv;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.access_client_lv);
            if (tPTwoLineItemView != null) {
                i10 = R.id.device_alert_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.device_alert_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.device_alert_lv;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.device_alert_lv);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.device_alert_tips;
                        TextView textView = (TextView) d.a(view2, R.id.device_alert_tips);
                        if (textView != null) {
                            i10 = R.id.notifications_list_card;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.notifications_list_card);
                            if (tPConstraintCardView3 != null) {
                                i10 = R.id.notify_item_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.notify_item_rv);
                                if (recyclerView != null) {
                                    i10 = R.id.promotion_message_card;
                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.promotion_message_card);
                                    if (tPConstraintCardView4 != null) {
                                        i10 = R.id.promotion_message_lv;
                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.promotion_message_lv);
                                        if (tPSingleLineItemView != null) {
                                            i10 = R.id.promotion_message_tips;
                                            TextView textView2 = (TextView) d.a(view2, R.id.promotion_message_tips);
                                            if (textView2 != null) {
                                                i10 = R.id.scroll_view;
                                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.scroll_view);
                                                if (nestedScrollView != null) {
                                                    i10 = R.id.system_notifications_card;
                                                    TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.system_notifications_card);
                                                    if (tPConstraintCardView5 != null) {
                                                        i10 = R.id.system_notifications_lv;
                                                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.system_notifications_lv);
                                                        if (tPTwoLineItemView3 != null) {
                                                            i10 = R.id.system_notifications_tips;
                                                            TextView textView3 = (TextView) d.a(view2, R.id.system_notifications_tips);
                                                            if (textView3 != null) {
                                                                return new s4((ConstraintLayout) view2, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPTwoLineItemView2, textView, tPConstraintCardView3, recyclerView, tPConstraintCardView4, tPSingleLineItemView, textView2, nestedScrollView, tPConstraintCardView5, tPTwoLineItemView3, textView3);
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
    public static s4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_notification_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85192a;
    }
}
