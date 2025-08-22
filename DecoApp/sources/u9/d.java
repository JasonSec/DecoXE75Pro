package u9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51993a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51994b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51995c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final BarChart f51996d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final BarChart f51997e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f51998f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51999g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f52000h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52001i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f52002j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f52003k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f52004l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f52005m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f52006n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPLoadingIndicator f52007o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPLoadingIndicator f52008p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ConstraintLayout f52009q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ConstraintLayout f52010r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ConstraintLayout f52011s;

    private d(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull BarChart barChart, @NonNull BarChart barChart2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull TextView textView5, @NonNull ImageView imageView4, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3) {
        this.f51993a = tPConstraintCardView;
        this.f51994b = textView;
        this.f51995c = textView2;
        this.f51996d = barChart;
        this.f51997e = barChart2;
        this.f51998f = imageView;
        this.f51999g = textView3;
        this.f52000h = imageView2;
        this.f52001i = textView4;
        this.f52002j = imageView3;
        this.f52003k = textView5;
        this.f52004l = imageView4;
        this.f52005m = textView6;
        this.f52006n = textView7;
        this.f52007o = tPLoadingIndicator;
        this.f52008p = tPLoadingIndicator2;
        this.f52009q = constraintLayout;
        this.f52010r = constraintLayout2;
        this.f52011s = constraintLayout3;
    }

    @NonNull
    public static d a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0364c.client_name_download_tv;
        TextView textView = (TextView) t1.d.a(view2, i10);
        if (textView != null) {
            i10 = c.C0364c.client_name_upload_tv;
            TextView textView2 = (TextView) t1.d.a(view2, i10);
            if (textView2 != null) {
                i10 = c.C0364c.client_usage_barchart_download;
                BarChart barChart = (BarChart) t1.d.a(view2, i10);
                if (barChart != null) {
                    i10 = c.C0364c.client_usage_barchart_upload;
                    BarChart barChart2 = (BarChart) t1.d.a(view2, i10);
                    if (barChart2 != null) {
                        i10 = c.C0364c.client_usage_download_iv;
                        ImageView imageView = (ImageView) t1.d.a(view2, i10);
                        if (imageView != null) {
                            i10 = c.C0364c.client_usage_download_tv;
                            TextView textView3 = (TextView) t1.d.a(view2, i10);
                            if (textView3 != null) {
                                i10 = c.C0364c.client_usage_upload_iv;
                                ImageView imageView2 = (ImageView) t1.d.a(view2, i10);
                                if (imageView2 != null) {
                                    i10 = c.C0364c.client_usage_upload_tv;
                                    TextView textView4 = (TextView) t1.d.a(view2, i10);
                                    if (textView4 != null) {
                                        i10 = c.C0364c.deco_logo_iv;
                                        ImageView imageView3 = (ImageView) t1.d.a(view2, i10);
                                        if (imageView3 != null) {
                                            i10 = c.C0364c.network_name_tv;
                                            TextView textView5 = (TextView) t1.d.a(view2, i10);
                                            if (textView5 != null) {
                                                i10 = c.C0364c.qrc_iv;
                                                ImageView imageView4 = (ImageView) t1.d.a(view2, i10);
                                                if (imageView4 != null) {
                                                    i10 = c.C0364c.str_welcome_tv;
                                                    TextView textView6 = (TextView) t1.d.a(view2, i10);
                                                    if (textView6 != null) {
                                                        i10 = c.C0364c.time_tv;
                                                        TextView textView7 = (TextView) t1.d.a(view2, i10);
                                                        if (textView7 != null) {
                                                            i10 = c.C0364c.title_loading_download;
                                                            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) t1.d.a(view2, i10);
                                                            if (tPLoadingIndicator != null) {
                                                                i10 = c.C0364c.title_loading_upload;
                                                                TPLoadingIndicator tPLoadingIndicator2 = (TPLoadingIndicator) t1.d.a(view2, i10);
                                                                if (tPLoadingIndicator2 != null) {
                                                                    i10 = c.C0364c.usage_ll;
                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) t1.d.a(view2, i10);
                                                                    if (constraintLayout != null) {
                                                                        i10 = c.C0364c.usage_text_download_cl;
                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) t1.d.a(view2, i10);
                                                                        if (constraintLayout2 != null) {
                                                                            i10 = c.C0364c.usage_text_upload_cl;
                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) t1.d.a(view2, i10);
                                                                            if (constraintLayout3 != null) {
                                                                                return new d((TPConstraintCardView) view2, textView, textView2, barChart, barChart2, imageView, textView3, imageView2, textView4, imageView3, textView5, imageView4, textView6, textView7, tPLoadingIndicator, tPLoadingIndicator2, constraintLayout, constraintLayout2, constraintLayout3);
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
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_fragment_traffic_usage_client_share, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51993a;
    }
}
