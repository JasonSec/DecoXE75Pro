package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.topbar.TPTopBar;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final Layer B;
    @NonNull
    public final TPRefreshLayout C;
    @NonNull
    public final Button D;
    @NonNull
    public final TPSingleLineItemView E;
    @NonNull
    public final RecyclerView F;
    @NonNull
    public final TPTwoLineItemView G;
    @NonNull
    public final TextView H;
    @NonNull
    public final TPUnderlineButton I;
    @NonNull
    public final ImageView J;
    @NonNull
    public final TextView K;
    @NonNull
    public final TPConstraintCardView L;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPRefreshLayout f47530a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f47531b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f47532c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f47533d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f47534e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f47535f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final BarChart f47536g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageButton f47537h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f47538i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f47539j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTopBar f47540k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final MaterialDivider f47541l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageButton f47542m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f47543n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f47544o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f47545p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f47546q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPSingleLineItemView f47547r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPLoadingIndicator f47548s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f47549t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPSingleLineItemView f47550u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final RecyclerView f47551v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final NestedScrollView f47552w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final MaterialDivider f47553x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f47554y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final BarChart f47555z;

    private r(@NonNull TPRefreshLayout tPRefreshLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView2, @NonNull BarChart barChart, @NonNull ImageButton imageButton, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView, @NonNull TPTopBar tPTopBar, @NonNull MaterialDivider materialDivider, @NonNull ImageButton imageButton2, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull RecyclerView recyclerView3, @NonNull NestedScrollView nestedScrollView, @NonNull MaterialDivider materialDivider2, @NonNull TextView textView4, @NonNull BarChart barChart2, @NonNull TextView textView5, @NonNull Layer layer, @NonNull TPRefreshLayout tPRefreshLayout2, @NonNull Button button, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull RecyclerView recyclerView4, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView6, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull ImageView imageView2, @NonNull TextView textView7, @NonNull TPConstraintCardView tPConstraintCardView6) {
        this.f47530a = tPRefreshLayout;
        this.f47531b = tPConstraintCardView;
        this.f47532c = tPSingleLineItemView;
        this.f47533d = recyclerView;
        this.f47534e = tPConstraintCardView2;
        this.f47535f = recyclerView2;
        this.f47536g = barChart;
        this.f47537h = imageButton;
        this.f47538i = tPConstraintCardView3;
        this.f47539j = textView;
        this.f47540k = tPTopBar;
        this.f47541l = materialDivider;
        this.f47542m = imageButton2;
        this.f47543n = tPConstraintCardView4;
        this.f47544o = imageView;
        this.f47545p = textView2;
        this.f47546q = textView3;
        this.f47547r = tPSingleLineItemView2;
        this.f47548s = tPLoadingIndicator;
        this.f47549t = tPConstraintCardView5;
        this.f47550u = tPSingleLineItemView3;
        this.f47551v = recyclerView3;
        this.f47552w = nestedScrollView;
        this.f47553x = materialDivider2;
        this.f47554y = textView4;
        this.f47555z = barChart2;
        this.A = textView5;
        this.B = layer;
        this.C = tPRefreshLayout2;
        this.D = button;
        this.E = tPSingleLineItemView4;
        this.F = recyclerView4;
        this.G = tPTwoLineItemView;
        this.H = textView6;
        this.I = tPUnderlineButton;
        this.J = imageView2;
        this.K = textView7;
        this.L = tPConstraintCardView6;
    }

    @NonNull
    public static r a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.block_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.d.block_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
            if (tPSingleLineItemView != null) {
                i10 = c.d.block_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                if (recyclerView != null) {
                    i10 = c.d.chart_cv;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                    if (tPConstraintCardView2 != null) {
                        i10 = c.d.client_rv;
                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, i10);
                        if (recyclerView2 != null) {
                            i10 = c.d.daily_upgrade_chart;
                            BarChart barChart = (BarChart) d.a(view2, i10);
                            if (barChart != null) {
                                i10 = c.d.daily_upgrade_close_iv;
                                ImageButton imageButton = (ImageButton) d.a(view2, i10);
                                if (imageButton != null) {
                                    i10 = c.d.daily_upgrade_cv;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = c.d.daily_upgrade_tv;
                                        TextView textView = (TextView) d.a(view2, i10);
                                        if (textView != null) {
                                            i10 = c.d.date_select_top_bar;
                                            TPTopBar tPTopBar = (TPTopBar) d.a(view2, i10);
                                            if (tPTopBar != null) {
                                                i10 = c.d.divider;
                                                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                                                if (materialDivider != null) {
                                                    i10 = c.d.free_upgrade_close_iv;
                                                    ImageButton imageButton2 = (ImageButton) d.a(view2, i10);
                                                    if (imageButton2 != null) {
                                                        i10 = c.d.free_upgrade_cv;
                                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                                                        if (tPConstraintCardView4 != null) {
                                                            i10 = c.d.free_upgrade_iv;
                                                            ImageView imageView = (ImageView) d.a(view2, i10);
                                                            if (imageView != null) {
                                                                i10 = c.d.free_upgrade_note_tv;
                                                                TextView textView2 = (TextView) d.a(view2, i10);
                                                                if (textView2 != null) {
                                                                    i10 = c.d.free_upgrade_title_tv;
                                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                                    if (textView3 != null) {
                                                                        i10 = c.d.history_item;
                                                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
                                                                        if (tPSingleLineItemView2 != null) {
                                                                            i10 = c.d.loading_indicator;
                                                                            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                                                                            if (tPLoadingIndicator != null) {
                                                                                i10 = c.d.most_used_cv;
                                                                                TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, i10);
                                                                                if (tPConstraintCardView5 != null) {
                                                                                    i10 = c.d.most_used_item;
                                                                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, i10);
                                                                                    if (tPSingleLineItemView3 != null) {
                                                                                        i10 = c.d.most_used_rv;
                                                                                        RecyclerView recyclerView3 = (RecyclerView) d.a(view2, i10);
                                                                                        if (recyclerView3 != null) {
                                                                                            i10 = c.d.nested_scroll_view;
                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, i10);
                                                                                            if (nestedScrollView != null) {
                                                                                                i10 = c.d.online_divider;
                                                                                                MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, i10);
                                                                                                if (materialDivider2 != null) {
                                                                                                    i10 = c.d.online_item;
                                                                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                                                                    if (textView4 != null) {
                                                                                                        i10 = c.d.online_time_chart;
                                                                                                        BarChart barChart2 = (BarChart) d.a(view2, i10);
                                                                                                        if (barChart2 != null) {
                                                                                                            i10 = c.d.online_time_tv;
                                                                                                            TextView textView5 = (TextView) d.a(view2, i10);
                                                                                                            if (textView5 != null) {
                                                                                                                i10 = c.d.parent_control_time_info_cl;
                                                                                                                Layer layer = (Layer) d.a(view2, i10);
                                                                                                                if (layer != null) {
                                                                                                                    TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) view2;
                                                                                                                    i10 = c.d.show_more_btn;
                                                                                                                    Button button = (Button) d.a(view2, i10);
                                                                                                                    if (button != null) {
                                                                                                                        i10 = c.d.top_visited_item;
                                                                                                                        TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, i10);
                                                                                                                        if (tPSingleLineItemView4 != null) {
                                                                                                                            i10 = c.d.top_visited_rv;
                                                                                                                            RecyclerView recyclerView4 = (RecyclerView) d.a(view2, i10);
                                                                                                                            if (recyclerView4 != null) {
                                                                                                                                i10 = c.d.total_online_time_item;
                                                                                                                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                if (tPTwoLineItemView != null) {
                                                                                                                                    i10 = c.d.upgrade_tv;
                                                                                                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                                                                                                    if (textView6 != null) {
                                                                                                                                        i10 = c.d.used_switch_btn;
                                                                                                                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                                                                                                                                        if (tPUnderlineButton != null) {
                                                                                                                                            i10 = c.d.variation_iv;
                                                                                                                                            ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                                                                                                            if (imageView2 != null) {
                                                                                                                                                i10 = c.d.variation_tv;
                                                                                                                                                TextView textView7 = (TextView) d.a(view2, i10);
                                                                                                                                                if (textView7 != null) {
                                                                                                                                                    i10 = c.d.visited_websites_cv;
                                                                                                                                                    TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, i10);
                                                                                                                                                    if (tPConstraintCardView6 != null) {
                                                                                                                                                        return new r(tPRefreshLayout, tPConstraintCardView, tPSingleLineItemView, recyclerView, tPConstraintCardView2, recyclerView2, barChart, imageButton, tPConstraintCardView3, textView, tPTopBar, materialDivider, imageButton2, tPConstraintCardView4, imageView, textView2, textView3, tPSingleLineItemView2, tPLoadingIndicator, tPConstraintCardView5, tPSingleLineItemView3, recyclerView3, nestedScrollView, materialDivider2, textView4, barChart2, textView5, layer, tPRefreshLayout, button, tPSingleLineItemView4, recyclerView4, tPTwoLineItemView, textView6, tPUnderlineButton, imageView2, textView7, tPConstraintCardView6);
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
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_parent_control_insight_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPRefreshLayout getRoot() {
        return this.f47530a;
    }
}
