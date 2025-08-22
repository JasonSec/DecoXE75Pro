package gk;

import a7.g;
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
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.charts.LineChart;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j2 implements c {
    @NonNull
    public final g A;
    @NonNull
    public final ImageView B;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82783a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82784b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82785c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LineChart f82786d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Barrier f82787e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f82788f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialDivider f82789g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f82790h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f82791i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82792j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82793k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82794l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final NestedScrollView f82795m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82796n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final View f82797o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f82798p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Layer f82799q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f82800r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ProgressBar f82801s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f82802t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPConstraintCardView f82803u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f82804v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f82805w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPSingleLineItemView f82806x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPConstraintCardView f82807y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TPTextViewDrawable f82808z;

    private j2(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull LineChart lineChart, @NonNull Barrier barrier, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView5, @NonNull View view, @NonNull TextView textView6, @NonNull Layer layer, @NonNull TextView textView7, @NonNull ProgressBar progressBar, @NonNull TextView textView8, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull g gVar, @NonNull ImageView imageView2) {
        this.f82783a = constraintLayout;
        this.f82784b = textView;
        this.f82785c = tPConstraintCardView;
        this.f82786d = lineChart;
        this.f82787e = barrier;
        this.f82788f = tPConstraintCardView2;
        this.f82789g = materialDivider;
        this.f82790h = imageView;
        this.f82791i = recyclerView;
        this.f82792j = textView2;
        this.f82793k = textView3;
        this.f82794l = textView4;
        this.f82795m = nestedScrollView;
        this.f82796n = textView5;
        this.f82797o = view;
        this.f82798p = textView6;
        this.f82799q = layer;
        this.f82800r = textView7;
        this.f82801s = progressBar;
        this.f82802t = textView8;
        this.f82803u = tPConstraintCardView3;
        this.f82804v = textView9;
        this.f82805w = textView10;
        this.f82806x = tPSingleLineItemView;
        this.f82807y = tPConstraintCardView4;
        this.f82808z = tPTextViewDrawable;
        this.A = gVar;
        this.B = imageView2;
    }

    @NonNull
    public static j2 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cpu_title;
        TextView textView = (TextView) d.a(view2, R.id.cpu_title);
        if (textView != null) {
            i10 = R.id.cpu_usage_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.cpu_usage_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.cpu_usage_chart;
                LineChart lineChart = (LineChart) d.a(view2, R.id.cpu_usage_chart);
                if (lineChart != null) {
                    i10 = R.id.device_barrier;
                    Barrier barrier = (Barrier) d.a(view2, R.id.device_barrier);
                    if (barrier != null) {
                        i10 = R.id.device_cv;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.device_cv);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.device_divider;
                            MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.device_divider);
                            if (materialDivider != null) {
                                i10 = R.id.device_icon_iv;
                                ImageView imageView = (ImageView) d.a(view2, R.id.device_icon_iv);
                                if (imageView != null) {
                                    i10 = R.id.device_item_rv;
                                    RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.device_item_rv);
                                    if (recyclerView != null) {
                                        i10 = R.id.device_model_tv;
                                        TextView textView2 = (TextView) d.a(view2, R.id.device_model_tv);
                                        if (textView2 != null) {
                                            i10 = R.id.device_name_tv;
                                            TextView textView3 = (TextView) d.a(view2, R.id.device_name_tv);
                                            if (textView3 != null) {
                                                i10 = R.id.device_resource;
                                                TextView textView4 = (TextView) d.a(view2, R.id.device_resource);
                                                if (textView4 != null) {
                                                    i10 = R.id.device_scroll_view;
                                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.device_scroll_view);
                                                    if (nestedScrollView != null) {
                                                        i10 = R.id.device_status_tv;
                                                        TextView textView5 = (TextView) d.a(view2, R.id.device_status_tv);
                                                        if (textView5 != null) {
                                                            i10 = R.id.empty_view;
                                                            View a10 = d.a(view2, R.id.empty_view);
                                                            if (a10 != null) {
                                                                i10 = R.id.last_online_time_tv;
                                                                TextView textView6 = (TextView) d.a(view2, R.id.last_online_time_tv);
                                                                if (textView6 != null) {
                                                                    i10 = R.id.layer_device_info;
                                                                    Layer layer = (Layer) d.a(view2, R.id.layer_device_info);
                                                                    if (layer != null) {
                                                                        i10 = R.id.main_tag;
                                                                        TextView textView7 = (TextView) d.a(view2, R.id.main_tag);
                                                                        if (textView7 != null) {
                                                                            i10 = R.id.memory_progress;
                                                                            ProgressBar progressBar = (ProgressBar) d.a(view2, R.id.memory_progress);
                                                                            if (progressBar != null) {
                                                                                i10 = R.id.memory_title;
                                                                                TextView textView8 = (TextView) d.a(view2, R.id.memory_title);
                                                                                if (textView8 != null) {
                                                                                    i10 = R.id.memory_usage_card;
                                                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.memory_usage_card);
                                                                                    if (tPConstraintCardView3 != null) {
                                                                                        i10 = R.id.online_time_tv;
                                                                                        TextView textView9 = (TextView) d.a(view2, R.id.online_time_tv);
                                                                                        if (textView9 != null) {
                                                                                            i10 = R.id.progress_tv;
                                                                                            TextView textView10 = (TextView) d.a(view2, R.id.progress_tv);
                                                                                            if (textView10 != null) {
                                                                                                i10 = R.id.reboot_btn;
                                                                                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.reboot_btn);
                                                                                                if (tPSingleLineItemView != null) {
                                                                                                    i10 = R.id.reboot_cv;
                                                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.reboot_cv);
                                                                                                    if (tPConstraintCardView4 != null) {
                                                                                                        i10 = R.id.runtime_tv;
                                                                                                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.runtime_tv);
                                                                                                        if (tPTextViewDrawable != null) {
                                                                                                            i10 = R.id.toolbar;
                                                                                                            View a11 = d.a(view2, R.id.toolbar);
                                                                                                            if (a11 != null) {
                                                                                                                g a12 = g.a(a11);
                                                                                                                i10 = R.id.wifi_off_iv;
                                                                                                                ImageView imageView2 = (ImageView) d.a(view2, R.id.wifi_off_iv);
                                                                                                                if (imageView2 != null) {
                                                                                                                    return new j2((ConstraintLayout) view2, textView, tPConstraintCardView, lineChart, barrier, tPConstraintCardView2, materialDivider, imageView, recyclerView, textView2, textView3, textView4, nestedScrollView, textView5, a10, textView6, layer, textView7, progressBar, textView8, tPConstraintCardView3, textView9, textView10, tPSingleLineItemView, tPConstraintCardView4, tPTextViewDrawable, a12, imageView2);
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
    public static j2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_device_resource_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82783a;
    }
}
