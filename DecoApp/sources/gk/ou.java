package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ou implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f84272a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f84273b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f84274c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f84275d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f84276e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84277f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f84278g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f84279h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f84280i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RelativeLayout f84281j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RelativeLayout f84282k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f84283l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84284m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f84285n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f84286o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final RelativeLayout f84287p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final LinearLayout f84288q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RelativeLayout f84289r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f84290s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f84291t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f84292u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f84293v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f84294w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f84295x;

    private ou(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull LinearLayout linearLayout, @NonNull RelativeLayout relativeLayout3, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull RelativeLayout relativeLayout4, @NonNull RelativeLayout relativeLayout5, @NonNull ImageView imageView5, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull RelativeLayout relativeLayout6, @NonNull LinearLayout linearLayout2, @NonNull RelativeLayout relativeLayout7, @NonNull ImageView imageView6, @NonNull TextView textView5, @NonNull ImageView imageView7, @NonNull TextView textView6, @NonNull ImageView imageView8, @NonNull TextView textView7) {
        this.f84272a = relativeLayout;
        this.f84273b = relativeLayout2;
        this.f84274c = linearLayout;
        this.f84275d = relativeLayout3;
        this.f84276e = imageView;
        this.f84277f = textView;
        this.f84278g = imageView2;
        this.f84279h = imageView3;
        this.f84280i = imageView4;
        this.f84281j = relativeLayout4;
        this.f84282k = relativeLayout5;
        this.f84283l = imageView5;
        this.f84284m = textView2;
        this.f84285n = textView3;
        this.f84286o = textView4;
        this.f84287p = relativeLayout6;
        this.f84288q = linearLayout2;
        this.f84289r = relativeLayout7;
        this.f84290s = imageView6;
        this.f84291t = textView5;
        this.f84292u = imageView7;
        this.f84293v = textView6;
        this.f84294w = imageView8;
        this.f84295x = textView7;
    }

    @NonNull
    public static ou a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.already_login_view;
        RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.already_login_view);
        if (relativeLayout != null) {
            i10 = R.id.data_load_fail_view;
            LinearLayout linearLayout = (LinearLayout) d.a(view2, R.id.data_load_fail_view);
            if (linearLayout != null) {
                i10 = R.id.deco_connection_fail;
                RelativeLayout relativeLayout2 = (RelativeLayout) d.a(view2, R.id.deco_connection_fail);
                if (relativeLayout2 != null) {
                    i10 = R.id.deco_connection_fail_iv;
                    ImageView imageView = (ImageView) d.a(view2, R.id.deco_connection_fail_iv);
                    if (imageView != null) {
                        i10 = R.id.deco_connection_fail_tv;
                        TextView textView = (TextView) d.a(view2, R.id.deco_connection_fail_tv);
                        if (textView != null) {
                            i10 = R.id.fail_network_flow_used_iv;
                            ImageView imageView2 = (ImageView) d.a(view2, R.id.fail_network_flow_used_iv);
                            if (imageView2 != null) {
                                i10 = R.id.fail_network_speed_download_iv;
                                ImageView imageView3 = (ImageView) d.a(view2, R.id.fail_network_speed_download_iv);
                                if (imageView3 != null) {
                                    i10 = R.id.fail_network_speed_upload_iv;
                                    ImageView imageView4 = (ImageView) d.a(view2, R.id.fail_network_speed_upload_iv);
                                    if (imageView4 != null) {
                                        RelativeLayout relativeLayout3 = (RelativeLayout) view2;
                                        i10 = R.id.no_internet_connection;
                                        RelativeLayout relativeLayout4 = (RelativeLayout) d.a(view2, R.id.no_internet_connection);
                                        if (relativeLayout4 != null) {
                                            i10 = R.id.no_internet_connection_iv;
                                            ImageView imageView5 = (ImageView) d.a(view2, R.id.no_internet_connection_iv);
                                            if (imageView5 != null) {
                                                i10 = R.id.no_internet_connection_tv;
                                                TextView textView2 = (TextView) d.a(view2, R.id.no_internet_connection_tv);
                                                if (textView2 != null) {
                                                    i10 = R.id.no_login_bt;
                                                    TextView textView3 = (TextView) d.a(view2, R.id.no_login_bt);
                                                    if (textView3 != null) {
                                                        i10 = R.id.no_login_tip_tv;
                                                        TextView textView4 = (TextView) d.a(view2, R.id.no_login_tip_tv);
                                                        if (textView4 != null) {
                                                            i10 = R.id.no_login_view;
                                                            RelativeLayout relativeLayout5 = (RelativeLayout) d.a(view2, R.id.no_login_view);
                                                            if (relativeLayout5 != null) {
                                                                i10 = R.id.normal_internet_connection;
                                                                LinearLayout linearLayout2 = (LinearLayout) d.a(view2, R.id.normal_internet_connection);
                                                                if (linearLayout2 != null) {
                                                                    i10 = R.id.simple_network_cpe_data;
                                                                    RelativeLayout relativeLayout6 = (RelativeLayout) d.a(view2, R.id.simple_network_cpe_data);
                                                                    if (relativeLayout6 != null) {
                                                                        i10 = R.id.simple_network_flow_used_iv;
                                                                        ImageView imageView6 = (ImageView) d.a(view2, R.id.simple_network_flow_used_iv);
                                                                        if (imageView6 != null) {
                                                                            i10 = R.id.simple_network_flow_used_tv;
                                                                            TextView textView5 = (TextView) d.a(view2, R.id.simple_network_flow_used_tv);
                                                                            if (textView5 != null) {
                                                                                i10 = R.id.simple_network_speed_download_iv;
                                                                                ImageView imageView7 = (ImageView) d.a(view2, R.id.simple_network_speed_download_iv);
                                                                                if (imageView7 != null) {
                                                                                    i10 = R.id.simple_network_speed_download_tv;
                                                                                    TextView textView6 = (TextView) d.a(view2, R.id.simple_network_speed_download_tv);
                                                                                    if (textView6 != null) {
                                                                                        i10 = R.id.simple_network_speed_upload_iv;
                                                                                        ImageView imageView8 = (ImageView) d.a(view2, R.id.simple_network_speed_upload_iv);
                                                                                        if (imageView8 != null) {
                                                                                            i10 = R.id.simple_network_speed_upload_tv;
                                                                                            TextView textView7 = (TextView) d.a(view2, R.id.simple_network_speed_upload_tv);
                                                                                            if (textView7 != null) {
                                                                                                return new ou(relativeLayout3, relativeLayout, linearLayout, relativeLayout2, imageView, textView, imageView2, imageView3, imageView4, relativeLayout3, relativeLayout4, imageView5, textView2, textView3, textView4, relativeLayout5, linearLayout2, relativeLayout6, imageView6, textView5, imageView7, textView6, imageView8, textView7);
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
    public static ou c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ou d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.widget_network_speed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f84272a;
    }
}
