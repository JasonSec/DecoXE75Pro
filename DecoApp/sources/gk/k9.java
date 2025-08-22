package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.view.DeviceTopologyView;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class k9 implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final ImageView B;
    @NonNull
    public final TextView C;
    @NonNull
    public final MaterialDivider D;
    @NonNull
    public final TextView E;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83149a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f83150b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f83151c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83152d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83153e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83154f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f83155g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f83156h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83157i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f83158j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f83159k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final LinearProgressIndicator f83160l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83161m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f83162n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final LinearLayout f83163o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ConstraintLayout f83164p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final DeviceTopologyView f83165q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final MaterialDivider f83166r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f83167s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ConstraintLayout f83168t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f83169u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f83170v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f83171w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final Barrier f83172x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final PAGView f83173y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final Group f83174z;

    private k9(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout3, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout4, @NonNull LinearProgressIndicator linearProgressIndicator, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull LinearLayout linearLayout2, @NonNull ConstraintLayout constraintLayout5, @NonNull DeviceTopologyView deviceTopologyView, @NonNull MaterialDivider materialDivider, @NonNull TextView textView7, @NonNull ConstraintLayout constraintLayout6, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull Barrier barrier, @NonNull PAGView pAGView, @NonNull Group group, @NonNull TextView textView11, @NonNull ImageView imageView3, @NonNull TextView textView12, @NonNull MaterialDivider materialDivider2, @NonNull TextView textView13) {
        this.f83149a = constraintLayout;
        this.f83150b = linearLayout;
        this.f83151c = constraintLayout2;
        this.f83152d = imageView;
        this.f83153e = textView;
        this.f83154f = textView2;
        this.f83155g = constraintLayout3;
        this.f83156h = imageView2;
        this.f83157i = textView3;
        this.f83158j = textView4;
        this.f83159k = constraintLayout4;
        this.f83160l = linearProgressIndicator;
        this.f83161m = textView5;
        this.f83162n = textView6;
        this.f83163o = linearLayout2;
        this.f83164p = constraintLayout5;
        this.f83165q = deviceTopologyView;
        this.f83166r = materialDivider;
        this.f83167s = textView7;
        this.f83168t = constraintLayout6;
        this.f83169u = textView8;
        this.f83170v = textView9;
        this.f83171w = textView10;
        this.f83172x = barrier;
        this.f83173y = pAGView;
        this.f83174z = group;
        this.A = textView11;
        this.B = imageView3;
        this.C = textView12;
        this.D = materialDivider2;
        this.E = textView13;
    }

    @NonNull
    public static k9 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cpe_data_cl;
        LinearLayout linearLayout = (LinearLayout) d.a(view2, R.id.cpe_data_cl);
        if (linearLayout != null) {
            i10 = R.id.cpe_download_cv;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.cpe_download_cv);
            if (constraintLayout != null) {
                i10 = R.id.cpe_download_iv;
                ImageView imageView = (ImageView) d.a(view2, R.id.cpe_download_iv);
                if (imageView != null) {
                    i10 = R.id.cpe_download_speed_tv;
                    TextView textView = (TextView) d.a(view2, R.id.cpe_download_speed_tv);
                    if (textView != null) {
                        i10 = R.id.cpe_download_tv;
                        TextView textView2 = (TextView) d.a(view2, R.id.cpe_download_tv);
                        if (textView2 != null) {
                            i10 = R.id.cpe_upload_cv;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.cpe_upload_cv);
                            if (constraintLayout2 != null) {
                                i10 = R.id.cpe_upload_iv;
                                ImageView imageView2 = (ImageView) d.a(view2, R.id.cpe_upload_iv);
                                if (imageView2 != null) {
                                    i10 = R.id.cpe_upload_speed_tv;
                                    TextView textView3 = (TextView) d.a(view2, R.id.cpe_upload_speed_tv);
                                    if (textView3 != null) {
                                        i10 = R.id.cpe_upload_tv;
                                        TextView textView4 = (TextView) d.a(view2, R.id.cpe_upload_tv);
                                        if (textView4 != null) {
                                            i10 = R.id.data_usage_cl;
                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, R.id.data_usage_cl);
                                            if (constraintLayout3 != null) {
                                                i10 = R.id.data_usage_indicator;
                                                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) d.a(view2, R.id.data_usage_indicator);
                                                if (linearProgressIndicator != null) {
                                                    i10 = R.id.data_usage_tv;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.data_usage_tv);
                                                    if (textView5 != null) {
                                                        i10 = R.id.data_use_num_tv;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.data_use_num_tv);
                                                        if (textView6 != null) {
                                                            i10 = R.id.device_speed_cl;
                                                            LinearLayout linearLayout2 = (LinearLayout) d.a(view2, R.id.device_speed_cl);
                                                            if (linearLayout2 != null) {
                                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) view2;
                                                                i10 = R.id.device_topology_v;
                                                                DeviceTopologyView deviceTopologyView = (DeviceTopologyView) d.a(view2, R.id.device_topology_v);
                                                                if (deviceTopologyView != null) {
                                                                    i10 = R.id.download_speed_divider;
                                                                    MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.download_speed_divider);
                                                                    if (materialDivider != null) {
                                                                        i10 = R.id.download_tv;
                                                                        TextView textView7 = (TextView) d.a(view2, R.id.download_tv);
                                                                        if (textView7 != null) {
                                                                            i10 = R.id.loading_indicator;
                                                                            ConstraintLayout constraintLayout5 = (ConstraintLayout) d.a(view2, R.id.loading_indicator);
                                                                            if (constraintLayout5 != null) {
                                                                                i10 = R.id.network_connect_error_title_tv;
                                                                                TextView textView8 = (TextView) d.a(view2, R.id.network_connect_error_title_tv);
                                                                                if (textView8 != null) {
                                                                                    i10 = R.id.network_status1_title_tv;
                                                                                    TextView textView9 = (TextView) d.a(view2, R.id.network_status1_title_tv);
                                                                                    if (textView9 != null) {
                                                                                        i10 = R.id.network_status2_title_tv;
                                                                                        TextView textView10 = (TextView) d.a(view2, R.id.network_status2_title_tv);
                                                                                        if (textView10 != null) {
                                                                                            i10 = R.id.network_status_barrier;
                                                                                            Barrier barrier = (Barrier) d.a(view2, R.id.network_status_barrier);
                                                                                            if (barrier != null) {
                                                                                                i10 = R.id.network_status_loading;
                                                                                                PAGView pAGView = (PAGView) d.a(view2, R.id.network_status_loading);
                                                                                                if (pAGView != null) {
                                                                                                    i10 = R.id.network_status_loading_group;
                                                                                                    Group group = (Group) d.a(view2, R.id.network_status_loading_group);
                                                                                                    if (group != null) {
                                                                                                        i10 = R.id.network_status_loading_tv;
                                                                                                        TextView textView11 = (TextView) d.a(view2, R.id.network_status_loading_tv);
                                                                                                        if (textView11 != null) {
                                                                                                            i10 = R.id.network_status_next_iv;
                                                                                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.network_status_next_iv);
                                                                                                            if (imageView3 != null) {
                                                                                                                i10 = R.id.network_status_title_tv;
                                                                                                                TextView textView12 = (TextView) d.a(view2, R.id.network_status_title_tv);
                                                                                                                if (textView12 != null) {
                                                                                                                    i10 = R.id.upload_speed_divider;
                                                                                                                    MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.upload_speed_divider);
                                                                                                                    if (materialDivider2 != null) {
                                                                                                                        i10 = R.id.upload_tv;
                                                                                                                        TextView textView13 = (TextView) d.a(view2, R.id.upload_tv);
                                                                                                                        if (textView13 != null) {
                                                                                                                            return new k9(constraintLayout4, linearLayout, constraintLayout, imageView, textView, textView2, constraintLayout2, imageView2, textView3, textView4, constraintLayout3, linearProgressIndicator, textView5, textView6, linearLayout2, constraintLayout4, deviceTopologyView, materialDivider, textView7, constraintLayout5, textView8, textView9, textView10, barrier, pAGView, group, textView11, imageView3, textView12, materialDivider2, textView13);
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
    public static k9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_device_topology_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83149a;
    }
}
