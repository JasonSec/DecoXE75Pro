package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81991a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f81992b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81993c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81994d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f81995e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f81996f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f81997g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPListSectionView f81998h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f81999i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f82000j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f82001k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82002l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f82003m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82004n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPListSectionView f82005o;

    private g1(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView, @NonNull TPListSectionView tPListSectionView2, @NonNull RecyclerView recyclerView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView2, @NonNull Group group, @NonNull TextView textView3, @NonNull TPListSectionView tPListSectionView3) {
        this.f81991a = constraintLayout;
        this.f81992b = recyclerView;
        this.f81993c = tPConstraintCardView;
        this.f81994d = textView;
        this.f81995e = tPTwoLineItemView;
        this.f81996f = tPTwoLineItemView2;
        this.f81997g = tPConstraintCardView2;
        this.f81998h = tPListSectionView;
        this.f81999i = tPListSectionView2;
        this.f82000j = recyclerView2;
        this.f82001k = tPConstraintCardView3;
        this.f82002l = textView2;
        this.f82003m = group;
        this.f82004n = textView3;
        this.f82005o = tPListSectionView3;
    }

    @NonNull
    public static g1 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.band_item_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.band_item_list);
        if (recyclerView != null) {
            i10 = R.id.band_item_list_ccv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.band_item_list_ccv);
            if (tPConstraintCardView != null) {
                i10 = R.id.band_priority_tip_tv;
                TextView textView = (TextView) d.a(view2, R.id.band_priority_tip_tv);
                if (textView != null) {
                    i10 = R.id.current_band_lv;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.current_band_lv);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.current_device_lv;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.current_device_lv);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.current_wireless_ccv;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.current_wireless_ccv);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.current_wireless_title;
                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.current_wireless_title);
                                if (tPListSectionView != null) {
                                    i10 = R.id.device_select_title;
                                    TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.device_select_title);
                                    if (tPListSectionView2 != null) {
                                        i10 = R.id.devices_item_list;
                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.devices_item_list);
                                        if (recyclerView2 != null) {
                                            i10 = R.id.devices_item_list_ccv;
                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.devices_item_list_ccv);
                                            if (tPConstraintCardView3 != null) {
                                                i10 = R.id.link_priority_tip_tv;
                                                TextView textView2 = (TextView) d.a(view2, R.id.link_priority_tip_tv);
                                                if (textView2 != null) {
                                                    i10 = R.id.prefer_device_group;
                                                    Group group = (Group) d.a(view2, R.id.prefer_device_group);
                                                    if (group != null) {
                                                        i10 = R.id.prefer_device_tip_tv;
                                                        TextView textView3 = (TextView) d.a(view2, R.id.prefer_device_tip_tv);
                                                        if (textView3 != null) {
                                                            i10 = R.id.wireless_band_select_title;
                                                            TPListSectionView tPListSectionView3 = (TPListSectionView) d.a(view2, R.id.wireless_band_select_title);
                                                            if (tPListSectionView3 != null) {
                                                                return new g1((ConstraintLayout) view2, recyclerView, tPConstraintCardView, textView, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView2, tPListSectionView, tPListSectionView2, recyclerView2, tPConstraintCardView3, textView2, group, textView3, tPListSectionView3);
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
    public static g1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_link_priority, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81991a;
    }
}
