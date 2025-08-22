package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86238a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final NestedScrollView f86239b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86240c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f86241d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f86242e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f86243f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f86244g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f86245h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f86246i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f86247j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f86248k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f86249l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f86250m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPBlankView f86251n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final RecyclerView f86252o;

    private wn(@NonNull ConstraintLayout constraintLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPListSectionView tPListSectionView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView) {
        this.f86238a = constraintLayout;
        this.f86239b = nestedScrollView;
        this.f86240c = tPConstraintCardView;
        this.f86241d = tPSingleLineItemView;
        this.f86242e = tPConstraintCardView2;
        this.f86243f = tPListSectionView;
        this.f86244g = tPSingleLineItemView2;
        this.f86245h = tPConstraintCardView3;
        this.f86246i = tPListSectionView2;
        this.f86247j = tPTwoLineItemView;
        this.f86248k = tPSingleLineItemView3;
        this.f86249l = tPSingleLineItemView4;
        this.f86250m = tPTwoLineItemView2;
        this.f86251n = tPBlankView;
        this.f86252o = recyclerView;
    }

    @NonNull
    public static wn a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.alert_detail_group;
        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.alert_detail_group);
        if (nestedScrollView != null) {
            i10 = R.id.alert_item_delete_action_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.alert_item_delete_action_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.alert_item_delete_action_item;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.alert_item_delete_action_item);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.alert_method_select_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.alert_method_select_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.alert_method_title;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.alert_method_title);
                        if (tPListSectionView != null) {
                            i10 = R.id.both_item;
                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.both_item);
                            if (tPSingleLineItemView2 != null) {
                                i10 = R.id.device_status_select_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.device_status_select_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.device_status_title;
                                    TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.device_status_title);
                                    if (tPListSectionView2 != null) {
                                        i10 = R.id.email_alerts_item;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.email_alerts_item);
                                        if (tPTwoLineItemView != null) {
                                            i10 = R.id.offline_item;
                                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.offline_item);
                                            if (tPSingleLineItemView3 != null) {
                                                i10 = R.id.online_item;
                                                TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.online_item);
                                                if (tPSingleLineItemView4 != null) {
                                                    i10 = R.id.push_notification_item;
                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.push_notification_item);
                                                    if (tPTwoLineItemView2 != null) {
                                                        i10 = R.id.select_device_empty;
                                                        TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.select_device_empty);
                                                        if (tPBlankView != null) {
                                                            i10 = R.id.select_device_rv;
                                                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.select_device_rv);
                                                            if (recyclerView != null) {
                                                                return new wn((ConstraintLayout) view2, nestedScrollView, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, tPListSectionView, tPSingleLineItemView2, tPConstraintCardView3, tPListSectionView2, tPTwoLineItemView, tPSingleLineItemView3, tPSingleLineItemView4, tPTwoLineItemView2, tPBlankView, recyclerView);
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
    public static wn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_connection_alert_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86238a;
    }
}
