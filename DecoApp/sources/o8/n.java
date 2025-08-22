package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49378a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f49379b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f49380c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ProgressBar f49381d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49382e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49383f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49384g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ProgressBar f49385h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final BarChart f49386i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f49387j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Layer f49388k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f49389l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Barrier f49390m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Barrier f49391n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f49392o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Group f49393p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f49394q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f49395r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTextView f49396s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final Group f49397t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f49398u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f49399v;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull Layer layer, @NonNull MaterialDivider materialDivider, @NonNull ProgressBar progressBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ProgressBar progressBar2, @NonNull BarChart barChart, @NonNull TextView textView4, @NonNull Layer layer2, @NonNull TextView textView5, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull ImageView imageView, @NonNull Group group, @NonNull ImageView imageView2, @NonNull TextView textView6, @NonNull TPTextView tPTextView, @NonNull Group group2, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f49378a = constraintLayout;
        this.f49379b = layer;
        this.f49380c = materialDivider;
        this.f49381d = progressBar;
        this.f49382e = textView;
        this.f49383f = textView2;
        this.f49384g = textView3;
        this.f49385h = progressBar2;
        this.f49386i = barChart;
        this.f49387j = textView4;
        this.f49388k = layer2;
        this.f49389l = textView5;
        this.f49390m = barrier;
        this.f49391n = barrier2;
        this.f49392o = imageView;
        this.f49393p = group;
        this.f49394q = imageView2;
        this.f49395r = textView6;
        this.f49396s = tPTextView;
        this.f49397t = group2;
        this.f49398u = textView7;
        this.f49399v = textView8;
    }

    @NonNull
    public static n a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0341c.cl_protect_time;
        Layer layer = (Layer) d.a(view2, i10);
        if (layer != null) {
            i10 = c.C0341c.divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
            if (materialDivider != null) {
                i10 = c.C0341c.in_total_progress_bar;
                ProgressBar progressBar = (ProgressBar) d.a(view2, i10);
                if (progressBar != null) {
                    i10 = c.C0341c.in_total_times_tv;
                    TextView textView = (TextView) d.a(view2, i10);
                    if (textView != null) {
                        i10 = c.C0341c.in_total_tv;
                        TextView textView2 = (TextView) d.a(view2, i10);
                        if (textView2 != null) {
                            i10 = c.C0341c.last_week_days_tv;
                            TextView textView3 = (TextView) d.a(view2, i10);
                            if (textView3 != null) {
                                i10 = c.C0341c.last_week_progress_bar;
                                ProgressBar progressBar2 = (ProgressBar) d.a(view2, i10);
                                if (progressBar2 != null) {
                                    i10 = c.C0341c.last_week_time_chart;
                                    BarChart barChart = (BarChart) d.a(view2, i10);
                                    if (barChart != null) {
                                        i10 = c.C0341c.last_week_times_tv;
                                        TextView textView4 = (TextView) d.a(view2, i10);
                                        if (textView4 != null) {
                                            i10 = c.C0341c.layer_web_protection_times;
                                            Layer layer2 = (Layer) d.a(view2, i10);
                                            if (layer2 != null) {
                                                i10 = c.C0341c.no_antivirus_tv;
                                                TextView textView5 = (TextView) d.a(view2, i10);
                                                if (textView5 != null) {
                                                    i10 = c.C0341c.times_barrier;
                                                    Barrier barrier = (Barrier) d.a(view2, i10);
                                                    if (barrier != null) {
                                                        i10 = c.C0341c.web_protection_barrier;
                                                        Barrier barrier2 = (Barrier) d.a(view2, i10);
                                                        if (barrier2 != null) {
                                                            i10 = c.C0341c.web_protection_iv;
                                                            ImageView imageView = (ImageView) d.a(view2, i10);
                                                            if (imageView != null) {
                                                                i10 = c.C0341c.web_protection_last_year_group;
                                                                Group group = (Group) d.a(view2, i10);
                                                                if (group != null) {
                                                                    i10 = c.C0341c.web_protection_note_iv;
                                                                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                                    if (imageView2 != null) {
                                                                        i10 = c.C0341c.web_protection_times_tv;
                                                                        TextView textView6 = (TextView) d.a(view2, i10);
                                                                        if (textView6 != null) {
                                                                            i10 = c.C0341c.web_protection_title_tv;
                                                                            TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                                            if (tPTextView != null) {
                                                                                i10 = c.C0341c.web_protection_total_group;
                                                                                Group group2 = (Group) d.a(view2, i10);
                                                                                if (group2 != null) {
                                                                                    i10 = c.C0341c.web_protection_total_tv;
                                                                                    TextView textView7 = (TextView) d.a(view2, i10);
                                                                                    if (textView7 != null) {
                                                                                        i10 = c.C0341c.web_protection_tv;
                                                                                        TextView textView8 = (TextView) d.a(view2, i10);
                                                                                        if (textView8 != null) {
                                                                                            return new n((ConstraintLayout) view2, layer, materialDivider, progressBar, textView, textView2, textView3, progressBar2, barChart, textView4, layer2, textView5, barrier, barrier2, imageView, group, imageView2, textView6, tPTextView, group2, textView7, textView8);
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
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_web_protection_total_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49378a;
    }
}
