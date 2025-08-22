package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52092a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f52093b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f52094c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52095d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f52096e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f52097f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f52098g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPListSectionView f52099h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f52100i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f52101j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f52102k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f52103l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f52104m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52105n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPListSectionView f52106o;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView, @NonNull TPListSectionView tPListSectionView2, @NonNull RecyclerView recyclerView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView2, @NonNull Group group, @NonNull TextView textView3, @NonNull TPListSectionView tPListSectionView3) {
        this.f52092a = constraintLayout;
        this.f52093b = recyclerView;
        this.f52094c = tPConstraintCardView;
        this.f52095d = textView;
        this.f52096e = tPTwoLineItemView;
        this.f52097f = tPTwoLineItemView2;
        this.f52098g = tPConstraintCardView2;
        this.f52099h = tPListSectionView;
        this.f52100i = tPListSectionView2;
        this.f52101j = recyclerView2;
        this.f52102k = tPConstraintCardView3;
        this.f52103l = textView2;
        this.f52104m = group;
        this.f52105n = textView3;
        this.f52106o = tPListSectionView3;
    }

    @NonNull
    public static a a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.band_item_list;
        RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
        if (recyclerView != null) {
            i10 = c.e.band_item_list_ccv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
            if (tPConstraintCardView != null) {
                i10 = c.e.band_priority_tip_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.e.current_band_lv;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                    if (tPTwoLineItemView != null) {
                        i10 = c.e.current_device_lv;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                        if (tPTwoLineItemView2 != null) {
                            i10 = c.e.current_wireless_ccv;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                            if (tPConstraintCardView2 != null) {
                                i10 = c.e.current_wireless_title;
                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, i10);
                                if (tPListSectionView != null) {
                                    i10 = c.e.device_select_title;
                                    TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, i10);
                                    if (tPListSectionView2 != null) {
                                        i10 = c.e.devices_item_list;
                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, i10);
                                        if (recyclerView2 != null) {
                                            i10 = c.e.devices_item_list_ccv;
                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                            if (tPConstraintCardView3 != null) {
                                                i10 = c.e.link_priority_tip_tv;
                                                TextView textView2 = (TextView) d.a(view2, i10);
                                                if (textView2 != null) {
                                                    i10 = c.e.prefer_device_group;
                                                    Group group = (Group) d.a(view2, i10);
                                                    if (group != null) {
                                                        i10 = c.e.prefer_device_tip_tv;
                                                        TextView textView3 = (TextView) d.a(view2, i10);
                                                        if (textView3 != null) {
                                                            i10 = c.e.wireless_band_select_title;
                                                            TPListSectionView tPListSectionView3 = (TPListSectionView) d.a(view2, i10);
                                                            if (tPListSectionView3 != null) {
                                                                return new a((ConstraintLayout) view2, recyclerView, tPConstraintCardView, textView, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView2, tPListSectionView, tPListSectionView2, recyclerView2, tPConstraintCardView3, textView2, group, textView3, tPListSectionView3);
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
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_client_link_priority, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52092a;
    }
}
