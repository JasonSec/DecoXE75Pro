package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class su implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f85367a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f85368b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85369c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f85370d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f85371e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f85372f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85373g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RelativeLayout f85374h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f85375i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f85376j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85377k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85378l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f85379m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f85380n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final RelativeLayout f85381o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final RelativeLayout f85382p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ImageView f85383q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final RelativeLayout f85384r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f85385s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final RelativeLayout f85386t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f85387u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f85388v;

    private su(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout5, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull RelativeLayout relativeLayout6, @NonNull RelativeLayout relativeLayout7, @NonNull ImageView imageView3, @NonNull RelativeLayout relativeLayout8, @NonNull TextView textView8, @NonNull RelativeLayout relativeLayout9, @NonNull TextView textView9, @NonNull TextView textView10) {
        this.f85367a = relativeLayout;
        this.f85368b = relativeLayout2;
        this.f85369c = textView;
        this.f85370d = relativeLayout3;
        this.f85371e = relativeLayout4;
        this.f85372f = imageView;
        this.f85373g = textView2;
        this.f85374h = relativeLayout5;
        this.f85375i = imageView2;
        this.f85376j = textView3;
        this.f85377k = textView4;
        this.f85378l = textView5;
        this.f85379m = textView6;
        this.f85380n = textView7;
        this.f85381o = relativeLayout6;
        this.f85382p = relativeLayout7;
        this.f85383q = imageView3;
        this.f85384r = relativeLayout8;
        this.f85385s = textView8;
        this.f85386t = relativeLayout9;
        this.f85387u = textView9;
        this.f85388v = textView10;
    }

    @NonNull
    public static su a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.already_login_view;
        RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.already_login_view);
        if (relativeLayout != null) {
            i10 = R.id.create_vpn_tv;
            TextView textView = (TextView) d.a(view2, R.id.create_vpn_tv);
            if (textView != null) {
                i10 = R.id.data_load_fail_view;
                RelativeLayout relativeLayout2 = (RelativeLayout) d.a(view2, R.id.data_load_fail_view);
                if (relativeLayout2 != null) {
                    i10 = R.id.deco_connection_fail;
                    RelativeLayout relativeLayout3 = (RelativeLayout) d.a(view2, R.id.deco_connection_fail);
                    if (relativeLayout3 != null) {
                        i10 = R.id.deco_connection_fail_iv;
                        ImageView imageView = (ImageView) d.a(view2, R.id.deco_connection_fail_iv);
                        if (imageView != null) {
                            i10 = R.id.deco_connection_fail_tv;
                            TextView textView2 = (TextView) d.a(view2, R.id.deco_connection_fail_tv);
                            if (textView2 != null) {
                                i10 = R.id.fail_vpn_client_create_root_view;
                                RelativeLayout relativeLayout4 = (RelativeLayout) d.a(view2, R.id.fail_vpn_client_create_root_view);
                                if (relativeLayout4 != null) {
                                    i10 = R.id.fail_vpn_client_enabled_switch_bt;
                                    ImageView imageView2 = (ImageView) d.a(view2, R.id.fail_vpn_client_enabled_switch_bt);
                                    if (imageView2 != null) {
                                        i10 = R.id.fail_vpn_client_name_tv;
                                        TextView textView3 = (TextView) d.a(view2, R.id.fail_vpn_client_name_tv);
                                        if (textView3 != null) {
                                            i10 = R.id.fail_vpn_client_server_name;
                                            TextView textView4 = (TextView) d.a(view2, R.id.fail_vpn_client_server_name);
                                            if (textView4 != null) {
                                                i10 = R.id.fail_vpn_client_status_tv;
                                                TextView textView5 = (TextView) d.a(view2, R.id.fail_vpn_client_status_tv);
                                                if (textView5 != null) {
                                                    i10 = R.id.no_login_bt;
                                                    TextView textView6 = (TextView) d.a(view2, R.id.no_login_bt);
                                                    if (textView6 != null) {
                                                        i10 = R.id.no_login_tip_tv;
                                                        TextView textView7 = (TextView) d.a(view2, R.id.no_login_tip_tv);
                                                        if (textView7 != null) {
                                                            i10 = R.id.no_login_view;
                                                            RelativeLayout relativeLayout5 = (RelativeLayout) d.a(view2, R.id.no_login_view);
                                                            if (relativeLayout5 != null) {
                                                                i10 = R.id.vpn_client_create_root_view;
                                                                RelativeLayout relativeLayout6 = (RelativeLayout) d.a(view2, R.id.vpn_client_create_root_view);
                                                                if (relativeLayout6 != null) {
                                                                    i10 = R.id.vpn_client_enabled_switch_bt;
                                                                    ImageView imageView3 = (ImageView) d.a(view2, R.id.vpn_client_enabled_switch_bt);
                                                                    if (imageView3 != null) {
                                                                        i10 = R.id.vpn_client_loading_progress;
                                                                        RelativeLayout relativeLayout7 = (RelativeLayout) d.a(view2, R.id.vpn_client_loading_progress);
                                                                        if (relativeLayout7 != null) {
                                                                            i10 = R.id.vpn_client_name_tv;
                                                                            TextView textView8 = (TextView) d.a(view2, R.id.vpn_client_name_tv);
                                                                            if (textView8 != null) {
                                                                                RelativeLayout relativeLayout8 = (RelativeLayout) view2;
                                                                                i10 = R.id.vpn_client_server_name;
                                                                                TextView textView9 = (TextView) d.a(view2, R.id.vpn_client_server_name);
                                                                                if (textView9 != null) {
                                                                                    i10 = R.id.vpn_client_status_tv;
                                                                                    TextView textView10 = (TextView) d.a(view2, R.id.vpn_client_status_tv);
                                                                                    if (textView10 != null) {
                                                                                        return new su(relativeLayout8, relativeLayout, textView, relativeLayout2, relativeLayout3, imageView, textView2, relativeLayout4, imageView2, textView3, textView4, textView5, textView6, textView7, relativeLayout5, relativeLayout6, imageView3, relativeLayout7, textView8, relativeLayout8, textView9, textView10);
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
    public static su c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static su d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.widget_vpn_client, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f85367a;
    }
}
