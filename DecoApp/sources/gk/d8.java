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
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class d8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81253a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f81254b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81255c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f81256d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f81257e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f81258f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81259g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81260h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f81261i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f81262j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPBlankView f81263k;

    private d8(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPBlankView tPBlankView) {
        this.f81253a = constraintLayout;
        this.f81254b = ekVar;
        this.f81255c = textView;
        this.f81256d = tPConstraintCardView;
        this.f81257e = group;
        this.f81258f = tPSingleLineItemView;
        this.f81259g = textView2;
        this.f81260h = textView3;
        this.f81261i = recyclerView;
        this.f81262j = tPConstraintCardView2;
        this.f81263k = tPBlankView;
    }

    @NonNull
    public static d8 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.wps_content_tv;
            TextView textView = (TextView) d.a(view, R.id.wps_content_tv);
            if (textView != null) {
                i10 = R.id.wps_enable_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.wps_enable_cv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.wps_enable_group;
                    Group group = (Group) d.a(view, R.id.wps_enable_group);
                    if (group != null) {
                        i10 = R.id.wps_enable_switch;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.wps_enable_switch);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.wps_enable_tip_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.wps_enable_tip_tv);
                            if (textView2 != null) {
                                i10 = R.id.wps_has_not_support;
                                TextView textView3 = (TextView) d.a(view, R.id.wps_has_not_support);
                                if (textView3 != null) {
                                    i10 = R.id.wps_list;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.wps_list);
                                    if (recyclerView != null) {
                                        i10 = R.id.wps_list_card;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.wps_list_card);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = R.id.wps_loading;
                                            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.wps_loading);
                                            if (tPBlankView != null) {
                                                return new d8((ConstraintLayout) view, a11, textView, tPConstraintCardView, group, tPSingleLineItemView, textView2, textView3, recyclerView, tPConstraintCardView2, tPBlankView);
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
    public static d8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wps_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81253a;
    }
}
