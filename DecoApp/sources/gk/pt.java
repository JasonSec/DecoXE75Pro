package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84531a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84532b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84533c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84534d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84535e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84536f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84537g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f84538h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f84539i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f84540j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84541k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f84542l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f84543m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextViewDrawable f84544n;

    private pt(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull TPTextViewDrawable tPTextViewDrawable2) {
        this.f84531a = nestedScrollView;
        this.f84532b = textView;
        this.f84533c = textView2;
        this.f84534d = textView3;
        this.f84535e = textView4;
        this.f84536f = textView5;
        this.f84537g = textView6;
        this.f84538h = tPTextViewDrawable;
        this.f84539i = textView7;
        this.f84540j = textView8;
        this.f84541k = textView9;
        this.f84542l = textView10;
        this.f84543m = textView11;
        this.f84544n = tPTextViewDrawable2;
    }

    @NonNull
    public static pt a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.tcp_description;
        TextView textView = (TextView) d.a(view2, R.id.tcp_description);
        if (textView != null) {
            i10 = R.id.tcp_recommended_scenarios;
            TextView textView2 = (TextView) d.a(view2, R.id.tcp_recommended_scenarios);
            if (textView2 != null) {
                i10 = R.id.tcp_tip1;
                TextView textView3 = (TextView) d.a(view2, R.id.tcp_tip1);
                if (textView3 != null) {
                    i10 = R.id.tcp_tip2;
                    TextView textView4 = (TextView) d.a(view2, R.id.tcp_tip2);
                    if (textView4 != null) {
                        i10 = R.id.tcp_tip3;
                        TextView textView5 = (TextView) d.a(view2, R.id.tcp_tip3);
                        if (textView5 != null) {
                            i10 = R.id.tcp_tip4;
                            TextView textView6 = (TextView) d.a(view2, R.id.tcp_tip4);
                            if (textView6 != null) {
                                i10 = R.id.tcp_title;
                                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.tcp_title);
                                if (tPTextViewDrawable != null) {
                                    i10 = R.id.udp_description;
                                    TextView textView7 = (TextView) d.a(view2, R.id.udp_description);
                                    if (textView7 != null) {
                                        i10 = R.id.udp_recommended_scenarios;
                                        TextView textView8 = (TextView) d.a(view2, R.id.udp_recommended_scenarios);
                                        if (textView8 != null) {
                                            i10 = R.id.udp_tip1;
                                            TextView textView9 = (TextView) d.a(view2, R.id.udp_tip1);
                                            if (textView9 != null) {
                                                i10 = R.id.udp_tip2;
                                                TextView textView10 = (TextView) d.a(view2, R.id.udp_tip2);
                                                if (textView10 != null) {
                                                    i10 = R.id.udp_tip3;
                                                    TextView textView11 = (TextView) d.a(view2, R.id.udp_tip3);
                                                    if (textView11 != null) {
                                                        i10 = R.id.udp_title;
                                                        TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.udp_title);
                                                        if (tPTextViewDrawable2 != null) {
                                                            return new pt((NestedScrollView) view2, textView, textView2, textView3, textView4, textView5, textView6, tPTextViewDrawable, textView7, textView8, textView9, textView10, textView11, tPTextViewDrawable2);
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
    public static pt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_protocol, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84531a;
    }
}
