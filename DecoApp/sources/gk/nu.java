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

public final class nu implements c {
    @NonNull
    public final RelativeLayout A;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f83976a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f83977b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RelativeLayout f83978c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RelativeLayout f83979d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f83980e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83981f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f83982g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83983h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RelativeLayout f83984i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f83985j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f83986k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f83987l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f83988m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final RelativeLayout f83989n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f83990o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final RelativeLayout f83991p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f83992q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ImageView f83993r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f83994s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final RelativeLayout f83995t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final RelativeLayout f83996u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final ImageView f83997v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f83998w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f83999x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f84000y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f84001z;

    private nu(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout5, @NonNull ImageView imageView3, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView4, @NonNull RelativeLayout relativeLayout6, @NonNull TextView textView5, @NonNull RelativeLayout relativeLayout7, @NonNull TextView textView6, @NonNull ImageView imageView5, @NonNull TextView textView7, @NonNull RelativeLayout relativeLayout8, @NonNull RelativeLayout relativeLayout9, @NonNull ImageView imageView6, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull RelativeLayout relativeLayout10) {
        this.f83976a = relativeLayout;
        this.f83977b = relativeLayout2;
        this.f83978c = relativeLayout3;
        this.f83979d = relativeLayout4;
        this.f83980e = imageView;
        this.f83981f = textView;
        this.f83982g = imageView2;
        this.f83983h = textView2;
        this.f83984i = relativeLayout5;
        this.f83985j = imageView3;
        this.f83986k = textView3;
        this.f83987l = textView4;
        this.f83988m = imageView4;
        this.f83989n = relativeLayout6;
        this.f83990o = textView5;
        this.f83991p = relativeLayout7;
        this.f83992q = textView6;
        this.f83993r = imageView5;
        this.f83994s = textView7;
        this.f83995t = relativeLayout8;
        this.f83996u = relativeLayout9;
        this.f83997v = imageView6;
        this.f83998w = textView8;
        this.f83999x = textView9;
        this.f84000y = textView10;
        this.f84001z = textView11;
        this.A = relativeLayout10;
    }

    @NonNull
    public static nu a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.already_login_view;
        RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.already_login_view);
        if (relativeLayout != null) {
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
                        TextView textView = (TextView) d.a(view2, R.id.deco_connection_fail_tv);
                        if (textView != null) {
                            i10 = R.id.fail_enabled_switch_bt;
                            ImageView imageView2 = (ImageView) d.a(view2, R.id.fail_enabled_switch_bt);
                            if (imageView2 != null) {
                                i10 = R.id.fail_guest_network_title;
                                TextView textView2 = (TextView) d.a(view2, R.id.fail_guest_network_title);
                                if (textView2 != null) {
                                    i10 = R.id.fail_network_runtime_item;
                                    RelativeLayout relativeLayout4 = (RelativeLayout) d.a(view2, R.id.fail_network_runtime_item);
                                    if (relativeLayout4 != null) {
                                        i10 = R.id.fail_network_runtime_iv;
                                        ImageView imageView3 = (ImageView) d.a(view2, R.id.fail_network_runtime_iv);
                                        if (imageView3 != null) {
                                            i10 = R.id.fail_passwd_title_tv;
                                            TextView textView3 = (TextView) d.a(view2, R.id.fail_passwd_title_tv);
                                            if (textView3 != null) {
                                                i10 = R.id.fail_passwd_tv;
                                                TextView textView4 = (TextView) d.a(view2, R.id.fail_passwd_tv);
                                                if (textView4 != null) {
                                                    i10 = R.id.guest_network_enabled_switch_bt;
                                                    ImageView imageView4 = (ImageView) d.a(view2, R.id.guest_network_enabled_switch_bt);
                                                    if (imageView4 != null) {
                                                        i10 = R.id.guest_network_loading_progress;
                                                        RelativeLayout relativeLayout5 = (RelativeLayout) d.a(view2, R.id.guest_network_loading_progress);
                                                        if (relativeLayout5 != null) {
                                                            i10 = R.id.guest_network_passwd_off_root_view;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.guest_network_passwd_off_root_view);
                                                            if (textView5 != null) {
                                                                i10 = R.id.guest_network_passwd_on_root_view;
                                                                RelativeLayout relativeLayout6 = (RelativeLayout) d.a(view2, R.id.guest_network_passwd_on_root_view);
                                                                if (relativeLayout6 != null) {
                                                                    i10 = R.id.guest_network_passwd_tv;
                                                                    TextView textView6 = (TextView) d.a(view2, R.id.guest_network_passwd_tv);
                                                                    if (textView6 != null) {
                                                                        i10 = R.id.guest_network_password_switch_bt;
                                                                        ImageView imageView5 = (ImageView) d.a(view2, R.id.guest_network_password_switch_bt);
                                                                        if (imageView5 != null) {
                                                                            i10 = R.id.guest_network_password_tv;
                                                                            TextView textView7 = (TextView) d.a(view2, R.id.guest_network_password_tv);
                                                                            if (textView7 != null) {
                                                                                RelativeLayout relativeLayout7 = (RelativeLayout) view2;
                                                                                i10 = R.id.guest_network_runtime;
                                                                                RelativeLayout relativeLayout8 = (RelativeLayout) d.a(view2, R.id.guest_network_runtime);
                                                                                if (relativeLayout8 != null) {
                                                                                    i10 = R.id.guest_network_runtime_iv;
                                                                                    ImageView imageView6 = (ImageView) d.a(view2, R.id.guest_network_runtime_iv);
                                                                                    if (imageView6 != null) {
                                                                                        i10 = R.id.guest_network_runtime_tv;
                                                                                        TextView textView8 = (TextView) d.a(view2, R.id.guest_network_runtime_tv);
                                                                                        if (textView8 != null) {
                                                                                            i10 = R.id.guest_network_title_tv;
                                                                                            TextView textView9 = (TextView) d.a(view2, R.id.guest_network_title_tv);
                                                                                            if (textView9 != null) {
                                                                                                i10 = R.id.no_login_bt;
                                                                                                TextView textView10 = (TextView) d.a(view2, R.id.no_login_bt);
                                                                                                if (textView10 != null) {
                                                                                                    i10 = R.id.no_login_tip_tv;
                                                                                                    TextView textView11 = (TextView) d.a(view2, R.id.no_login_tip_tv);
                                                                                                    if (textView11 != null) {
                                                                                                        i10 = R.id.no_login_view;
                                                                                                        RelativeLayout relativeLayout9 = (RelativeLayout) d.a(view2, R.id.no_login_view);
                                                                                                        if (relativeLayout9 != null) {
                                                                                                            return new nu(relativeLayout7, relativeLayout, relativeLayout2, relativeLayout3, imageView, textView, imageView2, textView2, relativeLayout4, imageView3, textView3, textView4, imageView4, relativeLayout5, textView5, relativeLayout6, textView6, imageView5, textView7, relativeLayout7, relativeLayout8, imageView6, textView8, textView9, textView10, textView11, relativeLayout9);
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
    public static nu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.widget_guest_network, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f83976a;
    }
}
