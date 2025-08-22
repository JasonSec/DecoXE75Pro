package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82906a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82907b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f82908c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f82909d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f82910e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f82911f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f82912g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f82913h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f82914i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f82915j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f82916k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f82917l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f82918m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f82919n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f82920o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f82921p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPSingleLineItemView f82922q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f82923r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f82924s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPSingleLineItemView f82925t;

    private jc(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull TPTextView tPTextView2, @NonNull g gVar, @NonNull TPTextView tPTextView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPSingleLineItemView tPSingleLineItemView3) {
        this.f82906a = constraintLayout;
        this.f82907b = tPConstraintCardView;
        this.f82908c = tPTwoLineItemView;
        this.f82909d = tPTextView;
        this.f82910e = button;
        this.f82911f = tPTextView2;
        this.f82912g = gVar;
        this.f82913h = tPTextView3;
        this.f82914i = tPConstraintCardView2;
        this.f82915j = tPTwoLineItemView2;
        this.f82916k = tPTwoLineItemView3;
        this.f82917l = tPSingleLineItemView;
        this.f82918m = tPConstraintCardView3;
        this.f82919n = tPConstraintCardView4;
        this.f82920o = tPTwoLineItemView4;
        this.f82921p = tPTwoLineItemView5;
        this.f82922q = tPSingleLineItemView2;
        this.f82923r = tPTwoLineItemView6;
        this.f82924s = tPTwoLineItemView7;
        this.f82925t = tPSingleLineItemView3;
    }

    @NonNull
    public static jc a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.internet_connection_type_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.internet_connection_type_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.internet_connection_type_tw;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.internet_connection_type_tw);
            if (tPTwoLineItemView != null) {
                i10 = R.id.internet_title;
                TPTextView tPTextView = (TPTextView) d.a(view2, R.id.internet_title);
                if (tPTextView != null) {
                    i10 = R.id.next_btn;
                    Button button = (Button) d.a(view2, R.id.next_btn);
                    if (button != null) {
                        i10 = R.id.sync_config_title;
                        TPTextView tPTextView2 = (TPTextView) d.a(view2, R.id.sync_config_title);
                        if (tPTextView2 != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view2, R.id.toolbar);
                            if (a10 != null) {
                                g a11 = g.a(a10);
                                i10 = R.id.wifi_title;
                                TPTextView tPTextView3 = (TPTextView) d.a(view2, R.id.wifi_title);
                                if (tPTextView3 != null) {
                                    i10 = R.id.wireless_6g_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.wireless_6g_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.wireless_6g_password;
                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.wireless_6g_password);
                                        if (tPTwoLineItemView2 != null) {
                                            i10 = R.id.wireless_6g_ssid;
                                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.wireless_6g_ssid);
                                            if (tPTwoLineItemView3 != null) {
                                                i10 = R.id.wireless_6g_title;
                                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.wireless_6g_title);
                                                if (tPSingleLineItemView != null) {
                                                    i10 = R.id.wireless_card;
                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.wireless_card);
                                                    if (tPConstraintCardView3 != null) {
                                                        i10 = R.id.wireless_mlo_card;
                                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.wireless_mlo_card);
                                                        if (tPConstraintCardView4 != null) {
                                                            i10 = R.id.wireless_mlo_password;
                                                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.wireless_mlo_password);
                                                            if (tPTwoLineItemView4 != null) {
                                                                i10 = R.id.wireless_mlo_ssid;
                                                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.wireless_mlo_ssid);
                                                                if (tPTwoLineItemView5 != null) {
                                                                    i10 = R.id.wireless_mlo_title;
                                                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.wireless_mlo_title);
                                                                    if (tPSingleLineItemView2 != null) {
                                                                        i10 = R.id.wireless_password;
                                                                        TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, R.id.wireless_password);
                                                                        if (tPTwoLineItemView6 != null) {
                                                                            i10 = R.id.wireless_ssid;
                                                                            TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, R.id.wireless_ssid);
                                                                            if (tPTwoLineItemView7 != null) {
                                                                                i10 = R.id.wireless_title;
                                                                                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.wireless_title);
                                                                                if (tPSingleLineItemView3 != null) {
                                                                                    return new jc((ConstraintLayout) view2, tPConstraintCardView, tPTwoLineItemView, tPTextView, button, tPTextView2, a11, tPTextView3, tPConstraintCardView2, tPTwoLineItemView2, tPTwoLineItemView3, tPSingleLineItemView, tPConstraintCardView3, tPConstraintCardView4, tPTwoLineItemView4, tPTwoLineItemView5, tPSingleLineItemView2, tPTwoLineItemView6, tPTwoLineItemView7, tPSingleLineItemView3);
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
    public static jc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_sync_config_confirm, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82906a;
    }
}
