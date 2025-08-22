package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPIndicatorInnerErrorTextField;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rb implements c {
    @NonNull
    public final TPUnderlineButton A;
    @NonNull
    public final g B;
    @NonNull
    public final TPConstraintCardView C;
    @NonNull
    public final TPIndicatorInnerErrorTextField D;
    @NonNull
    public final TPInnerErrorTextField E;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84974a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f84975b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84976c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f84977d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84978e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f84979f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84980g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f84981h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f84982i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f84983j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f84984k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f84985l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84986m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f84987n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f84988o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f84989p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f84990q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTextView f84991r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f84992s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f84993t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPIndicatorInnerErrorTextField f84994u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPInnerErrorTextField f84995v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPConstraintCardView f84996w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TPIndicatorInnerErrorTextField f84997x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPInnerErrorTextField f84998y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final Button f84999z;

    private rb(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPTextView tPTextView2, @NonNull ConstraintLayout constraintLayout4, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TPTextView tPTextView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView8, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2, @NonNull TPInnerErrorTextField tPInnerErrorTextField2, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField3, @NonNull TPInnerErrorTextField tPInnerErrorTextField3) {
        this.f84974a = constraintLayout;
        this.f84975b = group;
        this.f84976c = tPConstraintCardView;
        this.f84977d = tPSingleLineItemView;
        this.f84978e = textView;
        this.f84979f = tPUnderlineButton;
        this.f84980g = textView2;
        this.f84981h = tPTextView;
        this.f84982i = constraintLayout2;
        this.f84983j = textView3;
        this.f84984k = constraintLayout3;
        this.f84985l = textView4;
        this.f84986m = textView5;
        this.f84987n = tPTextView2;
        this.f84988o = constraintLayout4;
        this.f84989p = textView6;
        this.f84990q = textView7;
        this.f84991r = tPTextView3;
        this.f84992s = tPConstraintCardView2;
        this.f84993t = textView8;
        this.f84994u = tPIndicatorInnerErrorTextField;
        this.f84995v = tPInnerErrorTextField;
        this.f84996w = tPConstraintCardView3;
        this.f84997x = tPIndicatorInnerErrorTextField2;
        this.f84998y = tPInnerErrorTextField2;
        this.f84999z = button;
        this.A = tPUnderlineButton2;
        this.B = gVar;
        this.C = tPConstraintCardView4;
        this.D = tPIndicatorInnerErrorTextField3;
        this.E = tPInnerErrorTextField3;
    }

    @NonNull
    public static rb a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.afc_group;
        Group group = (Group) d.a(view2, R.id.afc_group);
        if (group != null) {
            i10 = R.id.afc_switch_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.afc_switch_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.afc_switch_sw;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.afc_switch_sw);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.afc_tip;
                    TextView textView = (TextView) d.a(view2, R.id.afc_tip);
                    if (textView != null) {
                        i10 = R.id.afc_work_tip;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.afc_work_tip);
                        if (tPUnderlineButton != null) {
                            i10 = R.id.create_mlo_note;
                            TextView textView2 = (TextView) d.a(view2, R.id.create_mlo_note);
                            if (textView2 != null) {
                                i10 = R.id.create_mlo_title;
                                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.create_mlo_title);
                                if (tPTextView != null) {
                                    i10 = R.id.create_mlo_wifi_group;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.create_mlo_wifi_group);
                                    if (constraintLayout != null) {
                                        i10 = R.id.create_mlo_wifi_tip;
                                        TextView textView3 = (TextView) d.a(view2, R.id.create_mlo_wifi_tip);
                                        if (textView3 != null) {
                                            i10 = R.id.create_wifi_6g_group;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.create_wifi_6g_group);
                                            if (constraintLayout2 != null) {
                                                i10 = R.id.create_wifi_6g_note;
                                                TextView textView4 = (TextView) d.a(view2, R.id.create_wifi_6g_note);
                                                if (textView4 != null) {
                                                    i10 = R.id.create_wifi_6g_tip;
                                                    TextView textView5 = (TextView) d.a(view2, R.id.create_wifi_6g_tip);
                                                    if (textView5 != null) {
                                                        i10 = R.id.create_wifi_6g_title;
                                                        TPTextView tPTextView2 = (TPTextView) d.a(view2, R.id.create_wifi_6g_title);
                                                        if (tPTextView2 != null) {
                                                            i10 = R.id.create_wifi_group;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, R.id.create_wifi_group);
                                                            if (constraintLayout3 != null) {
                                                                i10 = R.id.create_wifi_note;
                                                                TextView textView6 = (TextView) d.a(view2, R.id.create_wifi_note);
                                                                if (textView6 != null) {
                                                                    i10 = R.id.create_wifi_tip;
                                                                    TextView textView7 = (TextView) d.a(view2, R.id.create_wifi_tip);
                                                                    if (textView7 != null) {
                                                                        i10 = R.id.create_wifi_title;
                                                                        TPTextView tPTextView3 = (TPTextView) d.a(view2, R.id.create_wifi_title);
                                                                        if (tPTextView3 != null) {
                                                                            i10 = R.id.mlo_network_et_card;
                                                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.mlo_network_et_card);
                                                                            if (tPConstraintCardView2 != null) {
                                                                                i10 = R.id.mlo_network_help_tv;
                                                                                TextView textView8 = (TextView) d.a(view2, R.id.mlo_network_help_tv);
                                                                                if (textView8 != null) {
                                                                                    i10 = R.id.mlo_network_password_et;
                                                                                    TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField = (TPIndicatorInnerErrorTextField) d.a(view2, R.id.mlo_network_password_et);
                                                                                    if (tPIndicatorInnerErrorTextField != null) {
                                                                                        i10 = R.id.mlo_network_ssid_et;
                                                                                        TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view2, R.id.mlo_network_ssid_et);
                                                                                        if (tPInnerErrorTextField != null) {
                                                                                            i10 = R.id.network_et_card;
                                                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.network_et_card);
                                                                                            if (tPConstraintCardView3 != null) {
                                                                                                i10 = R.id.network_password_et;
                                                                                                TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField2 = (TPIndicatorInnerErrorTextField) d.a(view2, R.id.network_password_et);
                                                                                                if (tPIndicatorInnerErrorTextField2 != null) {
                                                                                                    i10 = R.id.network_ssid_et;
                                                                                                    TPInnerErrorTextField tPInnerErrorTextField2 = (TPInnerErrorTextField) d.a(view2, R.id.network_ssid_et);
                                                                                                    if (tPInnerErrorTextField2 != null) {
                                                                                                        i10 = R.id.next_btn;
                                                                                                        Button button = (Button) d.a(view2, R.id.next_btn);
                                                                                                        if (button != null) {
                                                                                                            i10 = R.id.sync_btn;
                                                                                                            TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, R.id.sync_btn);
                                                                                                            if (tPUnderlineButton2 != null) {
                                                                                                                i10 = R.id.toolbar;
                                                                                                                View a10 = d.a(view2, R.id.toolbar);
                                                                                                                if (a10 != null) {
                                                                                                                    g a11 = g.a(a10);
                                                                                                                    i10 = R.id.wifi_6g_network_et_card;
                                                                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.wifi_6g_network_et_card);
                                                                                                                    if (tPConstraintCardView4 != null) {
                                                                                                                        i10 = R.id.wifi_6g_network_password_et;
                                                                                                                        TPIndicatorInnerErrorTextField tPIndicatorInnerErrorTextField3 = (TPIndicatorInnerErrorTextField) d.a(view2, R.id.wifi_6g_network_password_et);
                                                                                                                        if (tPIndicatorInnerErrorTextField3 != null) {
                                                                                                                            i10 = R.id.wifi_6g_network_ssid_et;
                                                                                                                            TPInnerErrorTextField tPInnerErrorTextField3 = (TPInnerErrorTextField) d.a(view2, R.id.wifi_6g_network_ssid_et);
                                                                                                                            if (tPInnerErrorTextField3 != null) {
                                                                                                                                return new rb((ConstraintLayout) view2, group, tPConstraintCardView, tPSingleLineItemView, textView, tPUnderlineButton, textView2, tPTextView, constraintLayout, textView3, constraintLayout2, textView4, textView5, tPTextView2, constraintLayout3, textView6, textView7, tPTextView3, tPConstraintCardView2, textView8, tPIndicatorInnerErrorTextField, tPInnerErrorTextField, tPConstraintCardView3, tPIndicatorInnerErrorTextField2, tPInnerErrorTextField2, button, tPUnderlineButton2, a11, tPConstraintCardView4, tPIndicatorInnerErrorTextField3, tPInnerErrorTextField3);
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
    public static rb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_wifi_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84974a;
    }
}
