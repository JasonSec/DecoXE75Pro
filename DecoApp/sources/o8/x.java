package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f49458a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f49459b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49460c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49461d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49462e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49463f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49464g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f49465h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f49466i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f49467j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f49468k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f49469l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f49470m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f49471n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f49472o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f49473p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f49474q;

    private x(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull TextView textView14, @NonNull TextView textView15, @NonNull TextView textView16) {
        this.f49458a = nestedScrollView;
        this.f49459b = textView;
        this.f49460c = textView2;
        this.f49461d = textView3;
        this.f49462e = textView4;
        this.f49463f = textView5;
        this.f49464g = textView6;
        this.f49465h = textView7;
        this.f49466i = textView8;
        this.f49467j = textView9;
        this.f49468k = textView10;
        this.f49469l = textView11;
        this.f49470m = textView12;
        this.f49471n = textView13;
        this.f49472o = textView14;
        this.f49473p = textView15;
        this.f49474q = textView16;
    }

    @NonNull
    public static x a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0341c.device_security_content;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.C0341c.device_security_title;
            TextView textView2 = (TextView) d.a(view2, i10);
            if (textView2 != null) {
                i10 = c.C0341c.firmware_update_content;
                TextView textView3 = (TextView) d.a(view2, i10);
                if (textView3 != null) {
                    i10 = c.C0341c.firmware_update_title;
                    TextView textView4 = (TextView) d.a(view2, i10);
                    if (textView4 != null) {
                        i10 = c.C0341c.guest_network_content;
                        TextView textView5 = (TextView) d.a(view2, i10);
                        if (textView5 != null) {
                            i10 = c.C0341c.guest_network_title;
                            TextView textView6 = (TextView) d.a(view2, i10);
                            if (textView6 != null) {
                                i10 = c.C0341c.multi_ssid_content;
                                TextView textView7 = (TextView) d.a(view2, i10);
                                if (textView7 != null) {
                                    i10 = c.C0341c.multi_ssid_title;
                                    TextView textView8 = (TextView) d.a(view2, i10);
                                    if (textView8 != null) {
                                        i10 = c.C0341c.port_forward_content;
                                        TextView textView9 = (TextView) d.a(view2, i10);
                                        if (textView9 != null) {
                                            i10 = c.C0341c.port_forward_title;
                                            TextView textView10 = (TextView) d.a(view2, i10);
                                            if (textView10 != null) {
                                                i10 = c.C0341c.router_security_title;
                                                TextView textView11 = (TextView) d.a(view2, i10);
                                                if (textView11 != null) {
                                                    i10 = c.C0341c.wireless_encryption_content;
                                                    TextView textView12 = (TextView) d.a(view2, i10);
                                                    if (textView12 != null) {
                                                        i10 = c.C0341c.wireless_encryption_title;
                                                        TextView textView13 = (TextView) d.a(view2, i10);
                                                        if (textView13 != null) {
                                                            i10 = c.C0341c.wireless_password_content;
                                                            TextView textView14 = (TextView) d.a(view2, i10);
                                                            if (textView14 != null) {
                                                                i10 = c.C0341c.wireless_password_title;
                                                                TextView textView15 = (TextView) d.a(view2, i10);
                                                                if (textView15 != null) {
                                                                    i10 = c.C0341c.wireless_security_title;
                                                                    TextView textView16 = (TextView) d.a(view2, i10);
                                                                    if (textView16 != null) {
                                                                        return new x((NestedScrollView) view2, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16);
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
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_security_scan_note, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f49458a;
    }
}
