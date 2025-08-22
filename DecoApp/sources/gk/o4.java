package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class o4 implements c {
    @NonNull
    public final TPListSectionView A;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f84060a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f84061b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f84062c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f84063d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f84064e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final GridLayout f84065f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ek f84066g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ek f84067h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f84068i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f84069j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84070k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPListSectionView f84071l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84072m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Button f84073n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Group f84074o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f84075p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f84076q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f84077r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final MaterialDivider f84078s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final Group f84079t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPConstraintCardView f84080u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final RecyclerView f84081v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPConstraintCardView f84082w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPSingleLineItemView f84083x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f84084y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPConstraintCardView f84085z;

    private o4(@NonNull LinearLayout linearLayout, @NonNull Group group, @NonNull TPListSectionView tPListSectionView, @NonNull Group group2, @NonNull TPBlankView tPBlankView, @NonNull GridLayout gridLayout, @NonNull ek ekVar, @NonNull ek ekVar2, @NonNull LinearLayout linearLayout2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPListSectionView tPListSectionView2, @NonNull TextView textView2, @NonNull Button button, @NonNull Group group3, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull MaterialDivider materialDivider, @NonNull Group group4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView5, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPListSectionView tPListSectionView3) {
        this.f84060a = linearLayout;
        this.f84061b = group;
        this.f84062c = tPListSectionView;
        this.f84063d = group2;
        this.f84064e = tPBlankView;
        this.f84065f = gridLayout;
        this.f84066g = ekVar;
        this.f84067h = ekVar2;
        this.f84068i = linearLayout2;
        this.f84069j = recyclerView;
        this.f84070k = textView;
        this.f84071l = tPListSectionView2;
        this.f84072m = textView2;
        this.f84073n = button;
        this.f84074o = group3;
        this.f84075p = textView3;
        this.f84076q = textView4;
        this.f84077r = tPConstraintCardView;
        this.f84078s = materialDivider;
        this.f84079t = group4;
        this.f84080u = tPConstraintCardView2;
        this.f84081v = recyclerView2;
        this.f84082w = tPConstraintCardView3;
        this.f84083x = tPSingleLineItemView;
        this.f84084y = textView5;
        this.f84085z = tPConstraintCardView4;
        this.A = tPListSectionView3;
    }

    @NonNull
    public static o4 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.add_device_group;
        Group group = (Group) d.a(view2, R.id.add_device_group);
        if (group != null) {
            i10 = R.id.add_device_title;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.add_device_title);
            if (tPListSectionView != null) {
                i10 = R.id.bandwidth_set_group;
                Group group2 = (Group) d.a(view2, R.id.bandwidth_set_group);
                if (group2 != null) {
                    i10 = R.id.empty_bv;
                    TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.empty_bv);
                    if (tPBlankView != null) {
                        i10 = R.id.gl_bandwidth;
                        GridLayout gridLayout = (GridLayout) d.a(view2, R.id.gl_bandwidth);
                        if (gridLayout != null) {
                            i10 = R.id.manager_note_layout;
                            View a10 = d.a(view2, R.id.manager_note_layout);
                            if (a10 != null) {
                                ek a11 = ek.a(a10);
                                i10 = R.id.manager_tip_layout;
                                View a12 = d.a(view2, R.id.manager_tip_layout);
                                if (a12 != null) {
                                    ek a13 = ek.a(a12);
                                    LinearLayout linearLayout = (LinearLayout) view2;
                                    i10 = R.id.mode_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.mode_rv);
                                    if (recyclerView != null) {
                                        i10 = R.id.mode_tips_tv;
                                        TextView textView = (TextView) d.a(view2, R.id.mode_tips_tv);
                                        if (textView != null) {
                                            i10 = R.id.mode_title_tv;
                                            TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.mode_title_tv);
                                            if (tPListSectionView2 != null) {
                                                i10 = R.id.qos_download_value;
                                                TextView textView2 = (TextView) d.a(view2, R.id.qos_download_value);
                                                if (textView2 != null) {
                                                    i10 = R.id.qos_enable_bt;
                                                    Button button = (Button) d.a(view2, R.id.qos_enable_bt);
                                                    if (button != null) {
                                                        i10 = R.id.qos_enable_group;
                                                        Group group3 = (Group) d.a(view2, R.id.qos_enable_group);
                                                        if (group3 != null) {
                                                            i10 = R.id.qos_enable_illusion_tv;
                                                            TextView textView3 = (TextView) d.a(view2, R.id.qos_enable_illusion_tv);
                                                            if (textView3 != null) {
                                                                i10 = R.id.qos_illusion_tv;
                                                                TextView textView4 = (TextView) d.a(view2, R.id.qos_illusion_tv);
                                                                if (textView4 != null) {
                                                                    i10 = R.id.qos_mode_ccv;
                                                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.qos_mode_ccv);
                                                                    if (tPConstraintCardView != null) {
                                                                        i10 = R.id.qos_mode_divider;
                                                                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.qos_mode_divider);
                                                                        if (materialDivider != null) {
                                                                            i10 = R.id.qos_mode_group;
                                                                            Group group4 = (Group) d.a(view2, R.id.qos_mode_group);
                                                                            if (group4 != null) {
                                                                                i10 = R.id.qos_priority_devices_ccv;
                                                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.qos_priority_devices_ccv);
                                                                                if (tPConstraintCardView2 != null) {
                                                                                    i10 = R.id.qos_priority_devices_rv;
                                                                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.qos_priority_devices_rv);
                                                                                    if (recyclerView2 != null) {
                                                                                        i10 = R.id.qos_switch_ccv;
                                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.qos_switch_ccv);
                                                                                        if (tPConstraintCardView3 != null) {
                                                                                            i10 = R.id.qos_switch_lv;
                                                                                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.qos_switch_lv);
                                                                                            if (tPSingleLineItemView != null) {
                                                                                                i10 = R.id.qos_upload_value;
                                                                                                TextView textView5 = (TextView) d.a(view2, R.id.qos_upload_value);
                                                                                                if (textView5 != null) {
                                                                                                    i10 = R.id.total_bandwidth_setting_ccv;
                                                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.total_bandwidth_setting_ccv);
                                                                                                    if (tPConstraintCardView4 != null) {
                                                                                                        i10 = R.id.total_bandwidth_title;
                                                                                                        TPListSectionView tPListSectionView3 = (TPListSectionView) d.a(view2, R.id.total_bandwidth_title);
                                                                                                        if (tPListSectionView3 != null) {
                                                                                                            return new o4(linearLayout, group, tPListSectionView, group2, tPBlankView, gridLayout, a11, a13, linearLayout, recyclerView, textView, tPListSectionView2, textView2, button, group3, textView3, textView4, tPConstraintCardView, materialDivider, group4, tPConstraintCardView2, recyclerView2, tPConstraintCardView3, tPSingleLineItemView, textView5, tPConstraintCardView4, tPListSectionView3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_network_qos_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f84060a;
    }
}
