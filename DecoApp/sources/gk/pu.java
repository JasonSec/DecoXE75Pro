package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pu implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final RelativeLayout B;
    @NonNull
    public final LinearLayout C;
    @NonNull
    public final TextView D;
    @NonNull
    public final RelativeLayout E;
    @NonNull
    public final TextView F;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f84545a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f84546b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84547c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84548d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84549e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84550f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f84551g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84552h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f84553i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f84554j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84555k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final RelativeLayout f84556l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final RelativeLayout f84557m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f84558n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f84559o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f84560p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f84561q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f84562r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f84563s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final LinearLayout f84564t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f84565u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f84566v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f84567w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final ImageView f84568x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final RelativeLayout f84569y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final Button f84570z;

    private pu(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TextView textView5, @NonNull LinearLayout linearLayout, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull ImageView imageView2, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull LinearLayout linearLayout2, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull ImageView imageView3, @NonNull RelativeLayout relativeLayout5, @NonNull Button button, @NonNull TextView textView16, @NonNull RelativeLayout relativeLayout6, @NonNull LinearLayout linearLayout3, @NonNull TextView textView17, @NonNull RelativeLayout relativeLayout7, @NonNull TextView textView18) {
        this.f84545a = relativeLayout;
        this.f84546b = relativeLayout2;
        this.f84547c = textView;
        this.f84548d = textView2;
        this.f84549e = textView3;
        this.f84550f = textView4;
        this.f84551g = imageView;
        this.f84552h = textView5;
        this.f84553i = linearLayout;
        this.f84554j = textView6;
        this.f84555k = textView7;
        this.f84556l = relativeLayout3;
        this.f84557m = relativeLayout4;
        this.f84558n = imageView2;
        this.f84559o = textView8;
        this.f84560p = textView9;
        this.f84561q = textView10;
        this.f84562r = textView11;
        this.f84563s = textView12;
        this.f84564t = linearLayout2;
        this.f84565u = textView13;
        this.f84566v = textView14;
        this.f84567w = textView15;
        this.f84568x = imageView3;
        this.f84569y = relativeLayout5;
        this.f84570z = button;
        this.A = textView16;
        this.B = relativeLayout6;
        this.C = linearLayout3;
        this.D = textView17;
        this.E = relativeLayout7;
        this.F = textView18;
    }

    @NonNull
    public static pu a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.already_login_view;
        RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.already_login_view);
        if (relativeLayout != null) {
            i10 = R.id.cpe_data_usage_tv;
            TextView textView = (TextView) d.a(view2, R.id.cpe_data_usage_tv);
            if (textView != null) {
                i10 = R.id.cpe_data_use_num_tv;
                TextView textView2 = (TextView) d.a(view2, R.id.cpe_data_use_num_tv);
                if (textView2 != null) {
                    i10 = R.id.cpe_download_speed_tv;
                    TextView textView3 = (TextView) d.a(view2, R.id.cpe_download_speed_tv);
                    if (textView3 != null) {
                        i10 = R.id.cpe_download_tv;
                        TextView textView4 = (TextView) d.a(view2, R.id.cpe_download_tv);
                        if (textView4 != null) {
                            i10 = R.id.cpe_limited_data_usage_indicator;
                            ImageView imageView = (ImageView) d.a(view2, R.id.cpe_limited_data_usage_indicator);
                            if (imageView != null) {
                                i10 = R.id.cpe_limited_upload_consult_tv;
                                TextView textView5 = (TextView) d.a(view2, R.id.cpe_limited_upload_consult_tv);
                                if (textView5 != null) {
                                    i10 = R.id.cpe_network_speed_item;
                                    LinearLayout linearLayout = (LinearLayout) d.a(view2, R.id.cpe_network_speed_item);
                                    if (linearLayout != null) {
                                        i10 = R.id.cpe_upload_speed_tv;
                                        TextView textView6 = (TextView) d.a(view2, R.id.cpe_upload_speed_tv);
                                        if (textView6 != null) {
                                            i10 = R.id.cpe_upload_tv;
                                            TextView textView7 = (TextView) d.a(view2, R.id.cpe_upload_tv);
                                            if (textView7 != null) {
                                                i10 = R.id.data_load_fail_view;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) d.a(view2, R.id.data_load_fail_view);
                                                if (relativeLayout2 != null) {
                                                    i10 = R.id.deco_connection_fail;
                                                    RelativeLayout relativeLayout3 = (RelativeLayout) d.a(view2, R.id.deco_connection_fail);
                                                    if (relativeLayout3 != null) {
                                                        i10 = R.id.deco_connection_fail_iv;
                                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.deco_connection_fail_iv);
                                                        if (imageView2 != null) {
                                                            i10 = R.id.deco_connection_fail_tv;
                                                            TextView textView8 = (TextView) d.a(view2, R.id.deco_connection_fail_tv);
                                                            if (textView8 != null) {
                                                                i10 = R.id.fail_cpe_data_use_num_tv;
                                                                TextView textView9 = (TextView) d.a(view2, R.id.fail_cpe_data_use_num_tv);
                                                                if (textView9 != null) {
                                                                    i10 = R.id.fail_cpe_download_speed_tv;
                                                                    TextView textView10 = (TextView) d.a(view2, R.id.fail_cpe_download_speed_tv);
                                                                    if (textView10 != null) {
                                                                        i10 = R.id.fail_cpe_limited_upload_consult_tv;
                                                                        TextView textView11 = (TextView) d.a(view2, R.id.fail_cpe_limited_upload_consult_tv);
                                                                        if (textView11 != null) {
                                                                            i10 = R.id.fail_cpe_upload_speed_tv;
                                                                            TextView textView12 = (TextView) d.a(view2, R.id.fail_cpe_upload_speed_tv);
                                                                            if (textView12 != null) {
                                                                                i10 = R.id.fail_network_speed_comp;
                                                                                LinearLayout linearLayout2 = (LinearLayout) d.a(view2, R.id.fail_network_speed_comp);
                                                                                if (linearLayout2 != null) {
                                                                                    i10 = R.id.fail_network_status_title_tv;
                                                                                    TextView textView13 = (TextView) d.a(view2, R.id.fail_network_status_title_tv);
                                                                                    if (textView13 != null) {
                                                                                        i10 = R.id.network_status2_title_tv;
                                                                                        TextView textView14 = (TextView) d.a(view2, R.id.network_status2_title_tv);
                                                                                        if (textView14 != null) {
                                                                                            i10 = R.id.network_status_title_tv;
                                                                                            TextView textView15 = (TextView) d.a(view2, R.id.network_status_title_tv);
                                                                                            if (textView15 != null) {
                                                                                                i10 = R.id.network_topology_iv;
                                                                                                ImageView imageView3 = (ImageView) d.a(view2, R.id.network_topology_iv);
                                                                                                if (imageView3 != null) {
                                                                                                    RelativeLayout relativeLayout4 = (RelativeLayout) view2;
                                                                                                    i10 = R.id.no_login_bt;
                                                                                                    Button button = (Button) d.a(view2, R.id.no_login_bt);
                                                                                                    if (button != null) {
                                                                                                        i10 = R.id.no_login_tip_tv;
                                                                                                        TextView textView16 = (TextView) d.a(view2, R.id.no_login_tip_tv);
                                                                                                        if (textView16 != null) {
                                                                                                            i10 = R.id.no_login_view;
                                                                                                            RelativeLayout relativeLayout5 = (RelativeLayout) d.a(view2, R.id.no_login_view);
                                                                                                            if (relativeLayout5 != null) {
                                                                                                                i10 = R.id.simple_network_speed_comp;
                                                                                                                LinearLayout linearLayout3 = (LinearLayout) d.a(view2, R.id.simple_network_speed_comp);
                                                                                                                if (linearLayout3 != null) {
                                                                                                                    i10 = R.id.simple_network_speed_download_speed_tv;
                                                                                                                    TextView textView17 = (TextView) d.a(view2, R.id.simple_network_speed_download_speed_tv);
                                                                                                                    if (textView17 != null) {
                                                                                                                        i10 = R.id.simple_network_speed_item;
                                                                                                                        RelativeLayout relativeLayout6 = (RelativeLayout) d.a(view2, R.id.simple_network_speed_item);
                                                                                                                        if (relativeLayout6 != null) {
                                                                                                                            i10 = R.id.simple_network_speed_upload_speed_tv;
                                                                                                                            TextView textView18 = (TextView) d.a(view2, R.id.simple_network_speed_upload_speed_tv);
                                                                                                                            if (textView18 != null) {
                                                                                                                                return new pu(relativeLayout4, relativeLayout, textView, textView2, textView3, textView4, imageView, textView5, linearLayout, textView6, textView7, relativeLayout2, relativeLayout3, imageView2, textView8, textView9, textView10, textView11, textView12, linearLayout2, textView13, textView14, textView15, imageView3, relativeLayout4, button, textView16, relativeLayout5, linearLayout3, textView17, relativeLayout6, textView18);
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
    public static pu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.widget_network_topology, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f84545a;
    }
}
