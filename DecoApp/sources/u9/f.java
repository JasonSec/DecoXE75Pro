package u9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f52036a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f52037b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f52038c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f52039d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52040e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final BarChart f52041f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f52042g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52043h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f52044i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52045j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f52046k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f52047l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f52048m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52049n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f52050o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f52051p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f52052q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f52053r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ConstraintLayout f52054s;

    private f(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull Barrier barrier2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull BarChart barChart, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull ImageView imageView3, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView4, @NonNull TextView textView4, @NonNull ImageView imageView5, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull ConstraintLayout constraintLayout2) {
        this.f52036a = tPConstraintCardView;
        this.f52037b = barrier;
        this.f52038c = barrier2;
        this.f52039d = recyclerView;
        this.f52040e = textView;
        this.f52041f = barChart;
        this.f52042g = imageView;
        this.f52043h = textView2;
        this.f52044i = imageView2;
        this.f52045j = textView3;
        this.f52046k = imageView3;
        this.f52047l = constraintLayout;
        this.f52048m = imageView4;
        this.f52049n = textView4;
        this.f52050o = imageView5;
        this.f52051p = textView5;
        this.f52052q = textView6;
        this.f52053r = textView7;
        this.f52054s = constraintLayout2;
    }

    @NonNull
    public static f a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0364c.barrier;
        Barrier barrier = (Barrier) d.a(view2, i10);
        if (barrier != null) {
            i10 = c.C0364c.barrier_list;
            Barrier barrier2 = (Barrier) d.a(view2, i10);
            if (barrier2 != null) {
                i10 = c.C0364c.client_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                if (recyclerView != null) {
                    i10 = c.C0364c.client_name_tv;
                    TextView textView = (TextView) d.a(view2, i10);
                    if (textView != null) {
                        i10 = c.C0364c.client_usage_barchart;
                        BarChart barChart = (BarChart) d.a(view2, i10);
                        if (barChart != null) {
                            i10 = c.C0364c.client_usage_download_iv;
                            ImageView imageView = (ImageView) d.a(view2, i10);
                            if (imageView != null) {
                                i10 = c.C0364c.client_usage_download_tv;
                                TextView textView2 = (TextView) d.a(view2, i10);
                                if (textView2 != null) {
                                    i10 = c.C0364c.client_usage_upload_iv;
                                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                                    if (imageView2 != null) {
                                        i10 = c.C0364c.client_usage_upload_tv;
                                        TextView textView3 = (TextView) d.a(view2, i10);
                                        if (textView3 != null) {
                                            i10 = c.C0364c.deco_logo_iv;
                                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                                            if (imageView3 != null) {
                                                i10 = c.C0364c.list_empty_cl;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                                if (constraintLayout != null) {
                                                    i10 = c.C0364c.list_empty_iv;
                                                    ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                    if (imageView4 != null) {
                                                        i10 = c.C0364c.network_name_tv;
                                                        TextView textView4 = (TextView) d.a(view2, i10);
                                                        if (textView4 != null) {
                                                            i10 = c.C0364c.qrc_iv;
                                                            ImageView imageView5 = (ImageView) d.a(view2, i10);
                                                            if (imageView5 != null) {
                                                                i10 = c.C0364c.str_welcome_tv;
                                                                TextView textView5 = (TextView) d.a(view2, i10);
                                                                if (textView5 != null) {
                                                                    i10 = c.C0364c.subtitle_ranking;
                                                                    TextView textView6 = (TextView) d.a(view2, i10);
                                                                    if (textView6 != null) {
                                                                        i10 = c.C0364c.time_tv;
                                                                        TextView textView7 = (TextView) d.a(view2, i10);
                                                                        if (textView7 != null) {
                                                                            i10 = c.C0364c.usage_ll;
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                                                            if (constraintLayout2 != null) {
                                                                                return new f((TPConstraintCardView) view2, barrier, barrier2, recyclerView, textView, barChart, imageView, textView2, imageView2, textView3, imageView3, constraintLayout, imageView4, textView4, imageView5, textView5, textView6, textView7, constraintLayout2);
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
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_fragment_traffic_usage_share, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f52036a;
    }
}
