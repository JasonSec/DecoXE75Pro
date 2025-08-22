package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.report.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.tablayout.TPTabLayout;
import t1.c;
import t1.d;

public final class s implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TextView C;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48788a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final v f48789b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final v f48790c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final v f48791d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Barrier f48792e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Barrier f48793f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final BarChart f48794g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPBlankView f48795h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f48796i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialDivider f48797j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialDivider f48798k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final MaterialDivider f48799l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f48800m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f48801n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Layer f48802o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPConstraintCardView f48803p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final RecyclerView f48804q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RecyclerView f48805r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final RecyclerView f48806s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTabLayout f48807t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f48808u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f48809v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f48810w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f48811x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f48812y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f48813z;

    private s(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull v vVar, @NonNull v vVar2, @NonNull v vVar3, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull BarChart barChart, @NonNull TPBlankView tPBlankView, @NonNull Button button, @NonNull MaterialDivider materialDivider, @NonNull MaterialDivider materialDivider2, @NonNull MaterialDivider materialDivider3, @NonNull Group group, @NonNull TextView textView, @NonNull Layer layer, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull RecyclerView recyclerView3, @NonNull TPTabLayout tPTabLayout, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10) {
        this.f48788a = tPConstraintCardView;
        this.f48789b = vVar;
        this.f48790c = vVar2;
        this.f48791d = vVar3;
        this.f48792e = barrier;
        this.f48793f = barrier2;
        this.f48794g = barChart;
        this.f48795h = tPBlankView;
        this.f48796i = button;
        this.f48797j = materialDivider;
        this.f48798k = materialDivider2;
        this.f48799l = materialDivider3;
        this.f48800m = group;
        this.f48801n = textView;
        this.f48802o = layer;
        this.f48803p = tPConstraintCardView2;
        this.f48804q = recyclerView;
        this.f48805r = recyclerView2;
        this.f48806s = recyclerView3;
        this.f48807t = tPTabLayout;
        this.f48808u = textView2;
        this.f48809v = textView3;
        this.f48810w = textView4;
        this.f48811x = textView5;
        this.f48812y = textView6;
        this.f48813z = textView7;
        this.A = textView8;
        this.B = textView9;
        this.C = textView10;
    }

    @NonNull
    public static s a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.app_category_1;
        View a10 = d.a(view2, i10);
        if (a10 != null) {
            v a11 = v.a(a10);
            i10 = c.e.app_category_2;
            View a12 = d.a(view2, i10);
            if (a12 != null) {
                v a13 = v.a(a12);
                i10 = c.e.app_category_3;
                View a14 = d.a(view2, i10);
                if (a14 != null) {
                    v a15 = v.a(a14);
                    i10 = c.e.app_category_barrier;
                    Barrier barrier = (Barrier) d.a(view2, i10);
                    if (barrier != null) {
                        i10 = c.e.app_title_barrier;
                        Barrier barrier2 = (Barrier) d.a(view2, i10);
                        if (barrier2 != null) {
                            i10 = c.e.barchart_usage_analysis;
                            BarChart barChart = (BarChart) d.a(view2, i10);
                            if (barChart != null) {
                                i10 = c.e.blank_view;
                                TPBlankView tPBlankView = (TPBlankView) d.a(view2, i10);
                                if (tPBlankView != null) {
                                    i10 = c.e.btn_transform_weekend;
                                    Button button = (Button) d.a(view2, i10);
                                    if (button != null) {
                                        i10 = c.e.divider;
                                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                                        if (materialDivider != null) {
                                            i10 = c.e.divider_2;
                                            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, i10);
                                            if (materialDivider2 != null) {
                                                i10 = c.e.divider_3;
                                                MaterialDivider materialDivider3 = (MaterialDivider) d.a(view2, i10);
                                                if (materialDivider3 != null) {
                                                    i10 = c.e.group_behavior_data;
                                                    Group group = (Group) d.a(view2, i10);
                                                    if (group != null) {
                                                        i10 = c.e.internet_usage_title;
                                                        TextView textView = (TextView) d.a(view2, i10);
                                                        if (textView != null) {
                                                            i10 = c.e.layer_tl_owners;
                                                            Layer layer = (Layer) d.a(view2, i10);
                                                            if (layer != null) {
                                                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view2;
                                                                i10 = c.e.rv_most_blocked;
                                                                RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                                                                if (recyclerView != null) {
                                                                    i10 = c.e.rv_most_used_app;
                                                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view2, i10);
                                                                    if (recyclerView2 != null) {
                                                                        i10 = c.e.rv_most_visited;
                                                                        RecyclerView recyclerView3 = (RecyclerView) d.a(view2, i10);
                                                                        if (recyclerView3 != null) {
                                                                            i10 = c.e.tl_owners;
                                                                            TPTabLayout tPTabLayout = (TPTabLayout) d.a(view2, i10);
                                                                            if (tPTabLayout != null) {
                                                                                i10 = c.e.tv_app_flow;
                                                                                TextView textView2 = (TextView) d.a(view2, i10);
                                                                                if (textView2 != null) {
                                                                                    i10 = c.e.tv_app_time;
                                                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                                                    if (textView3 != null) {
                                                                                        i10 = c.e.tv_example_tag_device;
                                                                                        TextView textView4 = (TextView) d.a(view2, i10);
                                                                                        if (textView4 != null) {
                                                                                            i10 = c.e.tv_online_flow;
                                                                                            TextView textView5 = (TextView) d.a(view2, i10);
                                                                                            if (textView5 != null) {
                                                                                                i10 = c.e.tv_online_time;
                                                                                                TextView textView6 = (TextView) d.a(view2, i10);
                                                                                                if (textView6 != null) {
                                                                                                    i10 = c.e.tv_title_most_blocked;
                                                                                                    TextView textView7 = (TextView) d.a(view2, i10);
                                                                                                    if (textView7 != null) {
                                                                                                        i10 = c.e.tv_title_most_used_app;
                                                                                                        TextView textView8 = (TextView) d.a(view2, i10);
                                                                                                        if (textView8 != null) {
                                                                                                            i10 = c.e.tv_title_most_visited;
                                                                                                            TextView textView9 = (TextView) d.a(view2, i10);
                                                                                                            if (textView9 != null) {
                                                                                                                i10 = c.e.tv_title_online_time_ranking;
                                                                                                                TextView textView10 = (TextView) d.a(view2, i10);
                                                                                                                if (textView10 != null) {
                                                                                                                    return new s(tPConstraintCardView, a11, a13, a15, barrier, barrier2, barChart, tPBlankView, button, materialDivider, materialDivider2, materialDivider3, group, textView, layer, tPConstraintCardView, recyclerView, recyclerView2, recyclerView3, tPTabLayout, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_home_care_avira_report_owner, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48788a;
    }
}
