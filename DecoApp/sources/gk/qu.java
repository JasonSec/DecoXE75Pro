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

public final class qu implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final ImageView C;
    @NonNull
    public final TextView D;
    @NonNull
    public final TextView E;
    @NonNull
    public final ImageView F;
    @NonNull
    public final RelativeLayout G;
    @NonNull
    public final TextView H;
    @NonNull
    public final TextView I;
    @NonNull
    public final RelativeLayout J;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f84846a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f84847b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84848c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f84849d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84850e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f84851f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f84852g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RelativeLayout f84853h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f84854i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f84855j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84856k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f84857l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f84858m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f84859n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f84860o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ImageView f84861p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final RelativeLayout f84862q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f84863r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ImageView f84864s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f84865t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f84866u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f84867v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final RelativeLayout f84868w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f84869x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f84870y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final RelativeLayout f84871z;

    private qu(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout3, @NonNull RelativeLayout relativeLayout4, @NonNull RelativeLayout relativeLayout5, @NonNull ImageView imageView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ImageView imageView5, @NonNull RelativeLayout relativeLayout6, @NonNull TextView textView7, @NonNull ImageView imageView6, @NonNull ImageView imageView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull RelativeLayout relativeLayout7, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull RelativeLayout relativeLayout8, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull ImageView imageView8, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull ImageView imageView9, @NonNull RelativeLayout relativeLayout9, @NonNull TextView textView16, @NonNull TextView textView17, @NonNull RelativeLayout relativeLayout10) {
        this.f84846a = relativeLayout;
        this.f84847b = relativeLayout2;
        this.f84848c = textView;
        this.f84849d = imageView;
        this.f84850e = textView2;
        this.f84851f = relativeLayout3;
        this.f84852g = relativeLayout4;
        this.f84853h = relativeLayout5;
        this.f84854i = imageView2;
        this.f84855j = textView3;
        this.f84856k = textView4;
        this.f84857l = imageView3;
        this.f84858m = imageView4;
        this.f84859n = textView5;
        this.f84860o = textView6;
        this.f84861p = imageView5;
        this.f84862q = relativeLayout6;
        this.f84863r = textView7;
        this.f84864s = imageView6;
        this.f84865t = imageView7;
        this.f84866u = textView8;
        this.f84867v = textView9;
        this.f84868w = relativeLayout7;
        this.f84869x = textView10;
        this.f84870y = textView11;
        this.f84871z = relativeLayout8;
        this.A = textView12;
        this.B = textView13;
        this.C = imageView8;
        this.D = textView14;
        this.E = textView15;
        this.F = imageView9;
        this.G = relativeLayout9;
        this.H = textView16;
        this.I = textView17;
        this.J = relativeLayout10;
    }

    @NonNull
    public static qu a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.already_login_view;
        RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.already_login_view);
        if (relativeLayout != null) {
            i10 = R.id.create_profile_btn;
            TextView textView = (TextView) d.a(view2, R.id.create_profile_btn);
            if (textView != null) {
                i10 = R.id.create_profile_iv;
                ImageView imageView = (ImageView) d.a(view2, R.id.create_profile_iv);
                if (imageView != null) {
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
                                    ImageView imageView2 = (ImageView) d.a(view2, R.id.deco_connection_fail_iv);
                                    if (imageView2 != null) {
                                        i10 = R.id.deco_connection_fail_tv;
                                        TextView textView3 = (TextView) d.a(view2, R.id.deco_connection_fail_tv);
                                        if (textView3 != null) {
                                            i10 = R.id.is_pro_member_name;
                                            TextView textView4 = (TextView) d.a(view2, R.id.is_pro_member_name);
                                            if (textView4 != null) {
                                                i10 = R.id.is_pro_member_online_details;
                                                ImageView imageView3 = (ImageView) d.a(view2, R.id.is_pro_member_online_details);
                                                if (imageView3 != null) {
                                                    i10 = R.id.is_pro_member_portrait;
                                                    ImageView imageView4 = (ImageView) d.a(view2, R.id.is_pro_member_portrait);
                                                    if (imageView4 != null) {
                                                        i10 = R.id.is_pro_online_devices;
                                                        TextView textView5 = (TextView) d.a(view2, R.id.is_pro_online_devices);
                                                        if (textView5 != null) {
                                                            i10 = R.id.is_pro_online_time;
                                                            TextView textView6 = (TextView) d.a(view2, R.id.is_pro_online_time);
                                                            if (textView6 != null) {
                                                                i10 = R.id.is_pro_user_status_iv;
                                                                ImageView imageView5 = (ImageView) d.a(view2, R.id.is_pro_user_status_iv);
                                                                if (imageView5 != null) {
                                                                    i10 = R.id.is_pro_view;
                                                                    RelativeLayout relativeLayout5 = (RelativeLayout) d.a(view2, R.id.is_pro_view);
                                                                    if (relativeLayout5 != null) {
                                                                        i10 = R.id.load_fail_member_name;
                                                                        TextView textView7 = (TextView) d.a(view2, R.id.load_fail_member_name);
                                                                        if (textView7 != null) {
                                                                            i10 = R.id.load_fail_member_online_details;
                                                                            ImageView imageView6 = (ImageView) d.a(view2, R.id.load_fail_member_online_details);
                                                                            if (imageView6 != null) {
                                                                                i10 = R.id.load_fail_member_portrait;
                                                                                ImageView imageView7 = (ImageView) d.a(view2, R.id.load_fail_member_portrait);
                                                                                if (imageView7 != null) {
                                                                                    i10 = R.id.load_fail_online_devices;
                                                                                    TextView textView8 = (TextView) d.a(view2, R.id.load_fail_online_devices);
                                                                                    if (textView8 != null) {
                                                                                        i10 = R.id.load_fail_online_time;
                                                                                        TextView textView9 = (TextView) d.a(view2, R.id.load_fail_online_time);
                                                                                        if (textView9 != null) {
                                                                                            i10 = R.id.no_found_profile_view;
                                                                                            RelativeLayout relativeLayout6 = (RelativeLayout) d.a(view2, R.id.no_found_profile_view);
                                                                                            if (relativeLayout6 != null) {
                                                                                                i10 = R.id.no_login_bt;
                                                                                                TextView textView10 = (TextView) d.a(view2, R.id.no_login_bt);
                                                                                                if (textView10 != null) {
                                                                                                    i10 = R.id.no_login_tip_tv;
                                                                                                    TextView textView11 = (TextView) d.a(view2, R.id.no_login_tip_tv);
                                                                                                    if (textView11 != null) {
                                                                                                        i10 = R.id.no_login_view;
                                                                                                        RelativeLayout relativeLayout7 = (RelativeLayout) d.a(view2, R.id.no_login_view);
                                                                                                        if (relativeLayout7 != null) {
                                                                                                            i10 = R.id.no_pro_divider;
                                                                                                            TextView textView12 = (TextView) d.a(view2, R.id.no_pro_divider);
                                                                                                            if (textView12 != null) {
                                                                                                                i10 = R.id.no_pro_member_name;
                                                                                                                TextView textView13 = (TextView) d.a(view2, R.id.no_pro_member_name);
                                                                                                                if (textView13 != null) {
                                                                                                                    i10 = R.id.no_pro_member_portrait;
                                                                                                                    ImageView imageView8 = (ImageView) d.a(view2, R.id.no_pro_member_portrait);
                                                                                                                    if (imageView8 != null) {
                                                                                                                        i10 = R.id.no_pro_online_time;
                                                                                                                        TextView textView14 = (TextView) d.a(view2, R.id.no_pro_online_time);
                                                                                                                        if (textView14 != null) {
                                                                                                                            i10 = R.id.no_pro_online_time_title;
                                                                                                                            TextView textView15 = (TextView) d.a(view2, R.id.no_pro_online_time_title);
                                                                                                                            if (textView15 != null) {
                                                                                                                                i10 = R.id.no_pro_user_status_iv;
                                                                                                                                ImageView imageView9 = (ImageView) d.a(view2, R.id.no_pro_user_status_iv);
                                                                                                                                if (imageView9 != null) {
                                                                                                                                    i10 = R.id.no_pro_view;
                                                                                                                                    RelativeLayout relativeLayout8 = (RelativeLayout) d.a(view2, R.id.no_pro_view);
                                                                                                                                    if (relativeLayout8 != null) {
                                                                                                                                        i10 = R.id.not_found_profile_tv;
                                                                                                                                        TextView textView16 = (TextView) d.a(view2, R.id.not_found_profile_tv);
                                                                                                                                        if (textView16 != null) {
                                                                                                                                            i10 = R.id.online_devices;
                                                                                                                                            TextView textView17 = (TextView) d.a(view2, R.id.online_devices);
                                                                                                                                            if (textView17 != null) {
                                                                                                                                                RelativeLayout relativeLayout9 = (RelativeLayout) view2;
                                                                                                                                                return new qu(relativeLayout9, relativeLayout, textView, imageView, textView2, relativeLayout2, relativeLayout3, relativeLayout4, imageView2, textView3, textView4, imageView3, imageView4, textView5, textView6, imageView5, relativeLayout5, textView7, imageView6, imageView7, textView8, textView9, relativeLayout6, textView10, textView11, relativeLayout7, textView12, textView13, imageView8, textView14, textView15, imageView9, relativeLayout8, textView16, textView17, relativeLayout9);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.widget_parent_control, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f84846a;
    }
}
