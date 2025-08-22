package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.layout.TPImmersiveCoordinatorLayout;
import com.tplink.design.layout.TPView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull
    public final ImageView A;
    @NonNull
    public final ImageView B;
    @NonNull
    public final TPListSectionView C;
    @NonNull
    public final TextView D;
    @NonNull
    public final TextView E;
    @NonNull
    public final ConstraintLayout F;
    @NonNull
    public final TPTwoLineItemView G;
    @NonNull
    public final RecyclerView H;
    @NonNull
    public final ImageView I;
    @NonNull
    public final TPTwoLineItemView J;
    @NonNull
    public final RecyclerView K;
    @NonNull
    public final Group L;
    @NonNull
    public final ImageView M;
    @NonNull
    public final ImageView P;
    @NonNull
    public final Button Q;
    @NonNull
    public final TextView S;
    @NonNull
    public final ConstraintLayout W;
    @NonNull
    public final MaterialToolbar X;
    @NonNull
    public final TextView Y;
    @NonNull
    public final Button Z;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPImmersiveCoordinatorLayout f49242a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f49243b;
    @NonNull

    /* renamed from: b1  reason: collision with root package name */
    public final ImageView f49244b1;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f49245c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49246d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f49247e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f49248f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49249g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f49250h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f49251i;
    @NonNull

    /* renamed from: i1  reason: collision with root package name */
    public final TextView f49252i1;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f49253j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f49254k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f49255l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f49256m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Button f49257n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Button f49258o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Button f49259p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPView f49260q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ConstraintLayout f49261r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPBlankView f49262s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f49263t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final RecyclerView f49264u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final Barrier f49265v;
    @NonNull

    /* renamed from: v1  reason: collision with root package name */
    public final Button f49266v1;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final Layer f49267w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final Group f49268x;
    @NonNull

    /* renamed from: x1  reason: collision with root package name */
    public final Button f49269x1;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final ConstraintLayout f49270y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final ConstraintLayout f49271z;

    private b(@NonNull TPImmersiveCoordinatorLayout tPImmersiveCoordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull Button button2, @NonNull Button button3, @NonNull TextView textView3, @NonNull Button button4, @NonNull ImageView imageView2, @NonNull TextView textView4, @NonNull Button button5, @NonNull Button button6, @NonNull Button button7, @NonNull TPView tPView, @NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull RecyclerView recyclerView, @NonNull Barrier barrier, @NonNull Layer layer, @NonNull Group group, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout4, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull RecyclerView recyclerView2, @NonNull ImageView imageView5, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull RecyclerView recyclerView3, @NonNull Group group2, @NonNull ImageView imageView6, @NonNull ImageView imageView7, @NonNull Button button8, @NonNull TextView textView7, @NonNull ConstraintLayout constraintLayout5, @NonNull MaterialToolbar materialToolbar, @NonNull TextView textView8, @NonNull Button button9, @NonNull ImageView imageView8, @NonNull TextView textView9, @NonNull Button button10, @NonNull Button button11) {
        this.f49242a = tPImmersiveCoordinatorLayout;
        this.f49243b = appBarLayout;
        this.f49245c = linearLayout;
        this.f49246d = textView;
        this.f49247e = button;
        this.f49248f = imageView;
        this.f49249g = textView2;
        this.f49250h = button2;
        this.f49251i = button3;
        this.f49253j = textView3;
        this.f49254k = button4;
        this.f49255l = imageView2;
        this.f49256m = textView4;
        this.f49257n = button5;
        this.f49258o = button6;
        this.f49259p = button7;
        this.f49260q = tPView;
        this.f49261r = constraintLayout;
        this.f49262s = tPBlankView;
        this.f49263t = tPTwoLineItemView;
        this.f49264u = recyclerView;
        this.f49265v = barrier;
        this.f49267w = layer;
        this.f49268x = group;
        this.f49270y = constraintLayout2;
        this.f49271z = constraintLayout3;
        this.A = imageView3;
        this.B = imageView4;
        this.C = tPListSectionView;
        this.D = textView5;
        this.E = textView6;
        this.F = constraintLayout4;
        this.G = tPTwoLineItemView2;
        this.H = recyclerView2;
        this.I = imageView5;
        this.J = tPTwoLineItemView3;
        this.K = recyclerView3;
        this.L = group2;
        this.M = imageView6;
        this.P = imageView7;
        this.Q = button8;
        this.S = textView7;
        this.W = constraintLayout5;
        this.X = materialToolbar;
        this.Y = textView8;
        this.Z = button9;
        this.f49244b1 = imageView8;
        this.f49252i1 = textView9;
        this.f49266v1 = button10;
        this.f49269x1 = button11;
    }

    @NonNull
    public static b a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0341c.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, i10);
        if (appBarLayout != null) {
            i10 = c.C0341c.device_secure_ll;
            LinearLayout linearLayout = (LinearLayout) d.a(view2, i10);
            if (linearLayout != null) {
                i10 = c.C0341c.intrusion_prevention_detail_tv;
                TextView textView = (TextView) d.a(view2, i10);
                if (textView != null) {
                    i10 = c.C0341c.intrusion_prevention_ignore_btn;
                    Button button = (Button) d.a(view2, i10);
                    if (button != null) {
                        i10 = c.C0341c.intrusion_prevention_iv;
                        ImageView imageView = (ImageView) d.a(view2, i10);
                        if (imageView != null) {
                            i10 = c.C0341c.intrusion_prevention_message_tv;
                            TextView textView2 = (TextView) d.a(view2, i10);
                            if (textView2 != null) {
                                i10 = c.C0341c.intrusion_prevention_turn_on_btn;
                                Button button2 = (Button) d.a(view2, i10);
                                if (button2 != null) {
                                    i10 = c.C0341c.intrusion_prevention_upgrade_btn;
                                    Button button3 = (Button) d.a(view2, i10);
                                    if (button3 != null) {
                                        i10 = c.C0341c.iot_protection_detail_tv;
                                        TextView textView3 = (TextView) d.a(view2, i10);
                                        if (textView3 != null) {
                                            i10 = c.C0341c.iot_protection_ignore_btn;
                                            Button button4 = (Button) d.a(view2, i10);
                                            if (button4 != null) {
                                                i10 = c.C0341c.iot_protection_iv;
                                                ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                if (imageView2 != null) {
                                                    i10 = c.C0341c.iot_protection_message_tv;
                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                    if (textView4 != null) {
                                                        i10 = c.C0341c.iot_protection_turn_on_btn;
                                                        Button button5 = (Button) d.a(view2, i10);
                                                        if (button5 != null) {
                                                            i10 = c.C0341c.iot_protection_upgrade_btn;
                                                            Button button6 = (Button) d.a(view2, i10);
                                                            if (button6 != null) {
                                                                i10 = c.C0341c.scan_again_button;
                                                                Button button7 = (Button) d.a(view2, i10);
                                                                if (button7 != null) {
                                                                    i10 = c.C0341c.scan_bg_iv;
                                                                    TPView tPView = (TPView) d.a(view2, i10);
                                                                    if (tPView != null) {
                                                                        i10 = c.C0341c.scan_detail_cv;
                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                                                        if (constraintLayout != null) {
                                                                            i10 = c.C0341c.scan_device_failed_bv;
                                                                            TPBlankView tPBlankView = (TPBlankView) d.a(view2, i10);
                                                                            if (tPBlankView != null) {
                                                                                i10 = c.C0341c.scan_device_security;
                                                                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                                                                                if (tPTwoLineItemView != null) {
                                                                                    i10 = c.C0341c.scan_device_security_rv;
                                                                                    RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                                                                                    if (recyclerView != null) {
                                                                                        i10 = c.C0341c.scan_result_barrier;
                                                                                        Barrier barrier = (Barrier) d.a(view2, i10);
                                                                                        if (barrier != null) {
                                                                                            i10 = c.C0341c.scan_result_cl;
                                                                                            Layer layer = (Layer) d.a(view2, i10);
                                                                                            if (layer != null) {
                                                                                                i10 = c.C0341c.scan_result_group;
                                                                                                Group group = (Group) d.a(view2, i10);
                                                                                                if (group != null) {
                                                                                                    i10 = c.C0341c.scan_result_intrusion_prevention_tip_cl;
                                                                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                                                                                    if (constraintLayout2 != null) {
                                                                                                        i10 = c.C0341c.scan_result_iot_protection_tip_cl;
                                                                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, i10);
                                                                                                        if (constraintLayout3 != null) {
                                                                                                            i10 = c.C0341c.scan_result_iv;
                                                                                                            ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                                                                            if (imageView3 != null) {
                                                                                                                i10 = c.C0341c.scan_result_pro_iv;
                                                                                                                ImageView imageView4 = (ImageView) d.a(view2, i10);
                                                                                                                if (imageView4 != null) {
                                                                                                                    i10 = c.C0341c.scan_result_security_tip_sv;
                                                                                                                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, i10);
                                                                                                                    if (tPListSectionView != null) {
                                                                                                                        i10 = c.C0341c.scan_result_tip_tv;
                                                                                                                        TextView textView5 = (TextView) d.a(view2, i10);
                                                                                                                        if (textView5 != null) {
                                                                                                                            i10 = c.C0341c.scan_result_tv;
                                                                                                                            TextView textView6 = (TextView) d.a(view2, i10);
                                                                                                                            if (textView6 != null) {
                                                                                                                                i10 = c.C0341c.scan_result_web_protection_tip_cl;
                                                                                                                                ConstraintLayout constraintLayout4 = (ConstraintLayout) d.a(view2, i10);
                                                                                                                                if (constraintLayout4 != null) {
                                                                                                                                    i10 = c.C0341c.scan_router_security;
                                                                                                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                    if (tPTwoLineItemView2 != null) {
                                                                                                                                        i10 = c.C0341c.scan_router_security_rv;
                                                                                                                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, i10);
                                                                                                                                        if (recyclerView2 != null) {
                                                                                                                                            i10 = c.C0341c.scan_shield_iv;
                                                                                                                                            ImageView imageView5 = (ImageView) d.a(view2, i10);
                                                                                                                                            if (imageView5 != null) {
                                                                                                                                                i10 = c.C0341c.scan_wireless_security;
                                                                                                                                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                                                                                if (tPTwoLineItemView3 != null) {
                                                                                                                                                    i10 = c.C0341c.scan_wireless_security_rv;
                                                                                                                                                    RecyclerView recyclerView3 = (RecyclerView) d.a(view2, i10);
                                                                                                                                                    if (recyclerView3 != null) {
                                                                                                                                                        i10 = c.C0341c.scanning_group;
                                                                                                                                                        Group group2 = (Group) d.a(view2, i10);
                                                                                                                                                        if (group2 != null) {
                                                                                                                                                            i10 = c.C0341c.scanning_iv;
                                                                                                                                                            ImageView imageView6 = (ImageView) d.a(view2, i10);
                                                                                                                                                            if (imageView6 != null) {
                                                                                                                                                                i10 = c.C0341c.scanning_shield_iv;
                                                                                                                                                                ImageView imageView7 = (ImageView) d.a(view2, i10);
                                                                                                                                                                if (imageView7 != null) {
                                                                                                                                                                    i10 = c.C0341c.scanning_stop_button;
                                                                                                                                                                    Button button8 = (Button) d.a(view2, i10);
                                                                                                                                                                    if (button8 != null) {
                                                                                                                                                                        i10 = c.C0341c.scanning_tv;
                                                                                                                                                                        TextView textView7 = (TextView) d.a(view2, i10);
                                                                                                                                                                        if (textView7 != null) {
                                                                                                                                                                            i10 = c.C0341c.tool_bar_content;
                                                                                                                                                                            ConstraintLayout constraintLayout5 = (ConstraintLayout) d.a(view2, i10);
                                                                                                                                                                            if (constraintLayout5 != null) {
                                                                                                                                                                                i10 = c.C0341c.toolbar;
                                                                                                                                                                                MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view2, i10);
                                                                                                                                                                                if (materialToolbar != null) {
                                                                                                                                                                                    i10 = c.C0341c.web_protection_detail_tv;
                                                                                                                                                                                    TextView textView8 = (TextView) d.a(view2, i10);
                                                                                                                                                                                    if (textView8 != null) {
                                                                                                                                                                                        i10 = c.C0341c.web_protection_ignore_btn;
                                                                                                                                                                                        Button button9 = (Button) d.a(view2, i10);
                                                                                                                                                                                        if (button9 != null) {
                                                                                                                                                                                            i10 = c.C0341c.web_protection_iv;
                                                                                                                                                                                            ImageView imageView8 = (ImageView) d.a(view2, i10);
                                                                                                                                                                                            if (imageView8 != null) {
                                                                                                                                                                                                i10 = c.C0341c.web_protection_message_tv;
                                                                                                                                                                                                TextView textView9 = (TextView) d.a(view2, i10);
                                                                                                                                                                                                if (textView9 != null) {
                                                                                                                                                                                                    i10 = c.C0341c.web_protection_turn_on_btn;
                                                                                                                                                                                                    Button button10 = (Button) d.a(view2, i10);
                                                                                                                                                                                                    if (button10 != null) {
                                                                                                                                                                                                        i10 = c.C0341c.web_protection_upgrade_btn;
                                                                                                                                                                                                        Button button11 = (Button) d.a(view2, i10);
                                                                                                                                                                                                        if (button11 != null) {
                                                                                                                                                                                                            return new b((TPImmersiveCoordinatorLayout) view2, appBarLayout, linearLayout, textView, button, imageView, textView2, button2, button3, textView3, button4, imageView2, textView4, button5, button6, button7, tPView, constraintLayout, tPBlankView, tPTwoLineItemView, recyclerView, barrier, layer, group, constraintLayout2, constraintLayout3, imageView3, imageView4, tPListSectionView, textView5, textView6, constraintLayout4, tPTwoLineItemView2, recyclerView2, imageView5, tPTwoLineItemView3, recyclerView3, group2, imageView6, imageView7, button8, textView7, constraintLayout5, materialToolbar, textView8, button9, imageView8, textView9, button10, button11);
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
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.activity_antivirus_security_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPImmersiveCoordinatorLayout getRoot() {
        return this.f49242a;
    }
}
