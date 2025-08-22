package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80441a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f80442b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f80443c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f80444d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f80445e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f80446f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f80447g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ll f80448h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ek f80449i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f80450j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f80451k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f80452l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f80453m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f80454n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPListSectionView f80455o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final MaterialDivider f80456p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTimePickerView f80457q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTimePickerView f80458r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f80459s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f80460t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPTwoLineItemView f80461u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPListSectionView f80462v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final MaterialDivider f80463w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPTimePickerView f80464x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPTimePickerView f80465y;

    private a7(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull Group group, @NonNull Group group2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull Group group3, @NonNull Group group4, @NonNull ll llVar, @NonNull ek ekVar, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPListSectionView tPListSectionView, @NonNull MaterialDivider materialDivider, @NonNull TPTimePickerView tPTimePickerView, @NonNull TPTimePickerView tPTimePickerView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPListSectionView tPListSectionView2, @NonNull MaterialDivider materialDivider2, @NonNull TPTimePickerView tPTimePickerView3, @NonNull TPTimePickerView tPTimePickerView4) {
        this.f80441a = constraintLayout;
        this.f80442b = tPSingleLineItemView;
        this.f80443c = group;
        this.f80444d = group2;
        this.f80445e = tPSingleLineItemView2;
        this.f80446f = group3;
        this.f80447g = group4;
        this.f80448h = llVar;
        this.f80449i = ekVar;
        this.f80450j = tPSingleLineItemView3;
        this.f80451k = tPConstraintCardView;
        this.f80452l = tPConstraintCardView2;
        this.f80453m = tPTwoLineItemView;
        this.f80454n = tPTwoLineItemView2;
        this.f80455o = tPListSectionView;
        this.f80456p = materialDivider;
        this.f80457q = tPTimePickerView;
        this.f80458r = tPTimePickerView2;
        this.f80459s = tPConstraintCardView3;
        this.f80460t = tPTwoLineItemView3;
        this.f80461u = tPTwoLineItemView4;
        this.f80462v = tPListSectionView2;
        this.f80463w = materialDivider2;
        this.f80464x = tPTimePickerView3;
        this.f80465y = tPTimePickerView4;
    }

    @NonNull
    public static a7 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.dnd_weekday_sw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.dnd_weekday_sw);
        if (tPSingleLineItemView != null) {
            i10 = R.id.dnd_weekday_time_group;
            Group group = (Group) d.a(view2, R.id.dnd_weekday_time_group);
            if (group != null) {
                i10 = R.id.dnd_weekday_time_picker_group;
                Group group2 = (Group) d.a(view2, R.id.dnd_weekday_time_picker_group);
                if (group2 != null) {
                    i10 = R.id.dnd_weekend_sw;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.dnd_weekend_sw);
                    if (tPSingleLineItemView2 != null) {
                        i10 = R.id.dnd_weekend_time_group;
                        Group group3 = (Group) d.a(view2, R.id.dnd_weekend_time_group);
                        if (group3 != null) {
                            i10 = R.id.dnd_weekend_time_picker_group;
                            Group group4 = (Group) d.a(view2, R.id.dnd_weekend_time_picker_group);
                            if (group4 != null) {
                                i10 = R.id.dnd_work_select_layout;
                                View a10 = d.a(view2, R.id.dnd_work_select_layout);
                                if (a10 != null) {
                                    ll a11 = ll.a(a10);
                                    i10 = R.id.manager_tip_layout;
                                    View a12 = d.a(view2, R.id.manager_tip_layout);
                                    if (a12 != null) {
                                        ek a13 = ek.a(a12);
                                        i10 = R.id.total_title;
                                        TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.total_title);
                                        if (tPSingleLineItemView3 != null) {
                                            i10 = R.id.total_title_card;
                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.total_title_card);
                                            if (tPConstraintCardView != null) {
                                                i10 = R.id.weekday_card;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.weekday_card);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.weekday_end_time;
                                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.weekday_end_time);
                                                    if (tPTwoLineItemView != null) {
                                                        i10 = R.id.weekday_start_time;
                                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.weekday_start_time);
                                                        if (tPTwoLineItemView2 != null) {
                                                            i10 = R.id.weekday_title_tv;
                                                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.weekday_title_tv);
                                                            if (tPListSectionView != null) {
                                                                i10 = R.id.weekdays_divider;
                                                                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.weekdays_divider);
                                                                if (materialDivider != null) {
                                                                    i10 = R.id.weekdays_end_tp;
                                                                    TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view2, R.id.weekdays_end_tp);
                                                                    if (tPTimePickerView != null) {
                                                                        i10 = R.id.weekdays_start_tp;
                                                                        TPTimePickerView tPTimePickerView2 = (TPTimePickerView) d.a(view2, R.id.weekdays_start_tp);
                                                                        if (tPTimePickerView2 != null) {
                                                                            i10 = R.id.weekend_card;
                                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.weekend_card);
                                                                            if (tPConstraintCardView3 != null) {
                                                                                i10 = R.id.weekend_end_time;
                                                                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.weekend_end_time);
                                                                                if (tPTwoLineItemView3 != null) {
                                                                                    i10 = R.id.weekend_start_time;
                                                                                    TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.weekend_start_time);
                                                                                    if (tPTwoLineItemView4 != null) {
                                                                                        i10 = R.id.weekend_title_tv;
                                                                                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.weekend_title_tv);
                                                                                        if (tPListSectionView2 != null) {
                                                                                            i10 = R.id.weekends_divider;
                                                                                            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.weekends_divider);
                                                                                            if (materialDivider2 != null) {
                                                                                                i10 = R.id.weekends_end_tp;
                                                                                                TPTimePickerView tPTimePickerView3 = (TPTimePickerView) d.a(view2, R.id.weekends_end_tp);
                                                                                                if (tPTimePickerView3 != null) {
                                                                                                    i10 = R.id.weekends_start_tp;
                                                                                                    TPTimePickerView tPTimePickerView4 = (TPTimePickerView) d.a(view2, R.id.weekends_start_tp);
                                                                                                    if (tPTimePickerView4 != null) {
                                                                                                        return new a7((ConstraintLayout) view2, tPSingleLineItemView, group, group2, tPSingleLineItemView2, group3, group4, a11, a13, tPSingleLineItemView3, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, tPTwoLineItemView2, tPListSectionView, materialDivider, tPTimePickerView, tPTimePickerView2, tPConstraintCardView3, tPTwoLineItemView3, tPTwoLineItemView4, tPListSectionView2, materialDivider2, tPTimePickerView3, tPTimePickerView4);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voip_do_not_disturb, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80441a;
    }
}
