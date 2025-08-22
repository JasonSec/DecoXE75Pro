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

public final class ru implements c {
    @NonNull
    public final RelativeLayout A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TextView C;
    @NonNull
    public final RelativeLayout D;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f85121a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f85122b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85123c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85124d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f85125e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f85126f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f85127g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f85128h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85129i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RelativeLayout f85130j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85131k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f85132l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f85133m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f85134n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f85135o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f85136p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final RelativeLayout f85137q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f85138r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f85139s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final RelativeLayout f85140t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f85141u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f85142v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f85143w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f85144x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f85145y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final ImageView f85146z;

    private ru(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull RelativeLayout relativeLayout5, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull RelativeLayout relativeLayout6, @NonNull TextView textView4, @NonNull ImageView imageView2, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull RelativeLayout relativeLayout7, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull RelativeLayout relativeLayout8, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull ImageView imageView3, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull ImageView imageView4, @NonNull RelativeLayout relativeLayout9, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull RelativeLayout relativeLayout10) {
        this.f85121a = relativeLayout;
        this.f85122b = relativeLayout2;
        this.f85123c = textView;
        this.f85124d = textView2;
        this.f85125e = relativeLayout3;
        this.f85126f = relativeLayout4;
        this.f85127g = relativeLayout5;
        this.f85128h = imageView;
        this.f85129i = textView3;
        this.f85130j = relativeLayout6;
        this.f85131k = textView4;
        this.f85132l = imageView2;
        this.f85133m = textView5;
        this.f85134n = textView6;
        this.f85135o = textView7;
        this.f85136p = textView8;
        this.f85137q = relativeLayout7;
        this.f85138r = textView9;
        this.f85139s = textView10;
        this.f85140t = relativeLayout8;
        this.f85141u = textView11;
        this.f85142v = textView12;
        this.f85143w = imageView3;
        this.f85144x = textView13;
        this.f85145y = textView14;
        this.f85146z = imageView4;
        this.A = relativeLayout9;
        this.B = textView15;
        this.C = textView16;
        this.D = relativeLayout10;
    }

    @NonNull
    public static ru a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.already_login_view;
        RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.already_login_view);
        if (relativeLayout != null) {
            i10 = R.id.create_profile_btn;
            TextView textView = (TextView) d.a(view2, R.id.create_profile_btn);
            if (textView != null) {
                i10 = R.id.create_profile_tip;
                TextView textView2 = (TextView) d.a(view2, R.id.create_profile_tip);
                if (textView2 != null) {
                    i10 = R.id.create_profile_view;
                    RelativeLayout relativeLayout2 = (RelativeLayout) d.a(view2, R.id.create_profile_view);
                    if (relativeLayout2 != null) {
                        i10 = R.id.data_load_fail_view;
                        RelativeLayout relativeLayout3 = (RelativeLayout) d.a(view2, R.id.data_load_fail_view);
                        if (relativeLayout3 != null) {
                            i10 = R.id.deco_connection_fail;
                            RelativeLayout relativeLayout4 = (RelativeLayout) d.a(view2, R.id.deco_connection_fail);
                            if (relativeLayout4 != null) {
                                i10 = R.id.deco_connection_fail_iv;
                                ImageView imageView = (ImageView) d.a(view2, R.id.deco_connection_fail_iv);
                                if (imageView != null) {
                                    i10 = R.id.deco_connection_fail_tv;
                                    TextView textView3 = (TextView) d.a(view2, R.id.deco_connection_fail_tv);
                                    if (textView3 != null) {
                                        i10 = R.id.is_pro_view;
                                        RelativeLayout relativeLayout5 = (RelativeLayout) d.a(view2, R.id.is_pro_view);
                                        if (relativeLayout5 != null) {
                                            i10 = R.id.load_fail_member_name;
                                            TextView textView4 = (TextView) d.a(view2, R.id.load_fail_member_name);
                                            if (textView4 != null) {
                                                i10 = R.id.load_fail_member_portrait;
                                                ImageView imageView2 = (ImageView) d.a(view2, R.id.load_fail_member_portrait);
                                                if (imageView2 != null) {
                                                    i10 = R.id.load_fail_no_pro_divider;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.load_fail_no_pro_divider);
                                                    if (textView5 != null) {
                                                        i10 = R.id.load_fail_online_time;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.load_fail_online_time);
                                                        if (textView6 != null) {
                                                            i10 = R.id.load_fail__online_time;
                                                            TextView textView7 = (TextView) d.a(view2, R.id.load_fail__online_time);
                                                            if (textView7 != null) {
                                                                i10 = R.id.load_fail_online_time_title;
                                                                TextView textView8 = (TextView) d.a(view2, R.id.load_fail_online_time_title);
                                                                if (textView8 != null) {
                                                                    i10 = R.id.no_found_profile_view;
                                                                    RelativeLayout relativeLayout6 = (RelativeLayout) d.a(view2, R.id.no_found_profile_view);
                                                                    if (relativeLayout6 != null) {
                                                                        i10 = R.id.no_login_bt;
                                                                        TextView textView9 = (TextView) d.a(view2, R.id.no_login_bt);
                                                                        if (textView9 != null) {
                                                                            i10 = R.id.no_login_tip_tv;
                                                                            TextView textView10 = (TextView) d.a(view2, R.id.no_login_tip_tv);
                                                                            if (textView10 != null) {
                                                                                i10 = R.id.no_login_view;
                                                                                RelativeLayout relativeLayout7 = (RelativeLayout) d.a(view2, R.id.no_login_view);
                                                                                if (relativeLayout7 != null) {
                                                                                    i10 = R.id.no_pro_divider;
                                                                                    TextView textView11 = (TextView) d.a(view2, R.id.no_pro_divider);
                                                                                    if (textView11 != null) {
                                                                                        i10 = R.id.no_pro_member_name;
                                                                                        TextView textView12 = (TextView) d.a(view2, R.id.no_pro_member_name);
                                                                                        if (textView12 != null) {
                                                                                            i10 = R.id.no_pro_member_portrait;
                                                                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.no_pro_member_portrait);
                                                                                            if (imageView3 != null) {
                                                                                                i10 = R.id.no_pro_online_time;
                                                                                                TextView textView13 = (TextView) d.a(view2, R.id.no_pro_online_time);
                                                                                                if (textView13 != null) {
                                                                                                    i10 = R.id.no_pro_online_time_title;
                                                                                                    TextView textView14 = (TextView) d.a(view2, R.id.no_pro_online_time_title);
                                                                                                    if (textView14 != null) {
                                                                                                        i10 = R.id.no_pro_user_status_iv;
                                                                                                        ImageView imageView4 = (ImageView) d.a(view2, R.id.no_pro_user_status_iv);
                                                                                                        if (imageView4 != null) {
                                                                                                            i10 = R.id.no_pro_view;
                                                                                                            RelativeLayout relativeLayout8 = (RelativeLayout) d.a(view2, R.id.no_pro_view);
                                                                                                            if (relativeLayout8 != null) {
                                                                                                                i10 = R.id.not_found_profile_tv;
                                                                                                                TextView textView15 = (TextView) d.a(view2, R.id.not_found_profile_tv);
                                                                                                                if (textView15 != null) {
                                                                                                                    i10 = R.id.online_devices;
                                                                                                                    TextView textView16 = (TextView) d.a(view2, R.id.online_devices);
                                                                                                                    if (textView16 != null) {
                                                                                                                        RelativeLayout relativeLayout9 = (RelativeLayout) view2;
                                                                                                                        return new ru(relativeLayout9, relativeLayout, textView, textView2, relativeLayout2, relativeLayout3, relativeLayout4, imageView, textView3, relativeLayout5, textView4, imageView2, textView5, textView6, textView7, textView8, relativeLayout6, textView9, textView10, relativeLayout7, textView11, textView12, imageView3, textView13, textView14, imageView4, relativeLayout8, textView15, textView16, relativeLayout9);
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
    public static ru c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ru d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.widget_parent_control_small, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f85121a;
    }
}
