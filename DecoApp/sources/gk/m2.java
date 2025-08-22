package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83631a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f83632b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83633c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f83634d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83635e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f83636f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83637g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83638h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f83639i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f83640j;

    private m2(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2, @NonNull TextView textView, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TextView textView2, @NonNull TPTextField tPTextField5, @NonNull g gVar) {
        this.f83631a = constraintLayout;
        this.f83632b = tPTextField;
        this.f83633c = tPConstraintCardView;
        this.f83634d = tPTextField2;
        this.f83635e = textView;
        this.f83636f = tPTextField3;
        this.f83637g = tPTextField4;
        this.f83638h = textView2;
        this.f83639i = tPTextField5;
        this.f83640j = gVar;
    }

    @NonNull
    public static m2 a(@NonNull View view) {
        int i10 = R.id.dhcp_default_gateway;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.dhcp_default_gateway);
        if (tPTextField != null) {
            i10 = R.id.dhcp_edit;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dhcp_edit);
            if (tPConstraintCardView != null) {
                i10 = R.id.dhcp_end_ip;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.dhcp_end_ip);
                if (tPTextField2 != null) {
                    i10 = R.id.dhcp_ip_amount_tv;
                    TextView textView = (TextView) d.a(view, R.id.dhcp_ip_amount_tv);
                    if (textView != null) {
                        i10 = R.id.dhcp_pri_dns;
                        TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.dhcp_pri_dns);
                        if (tPTextField3 != null) {
                            i10 = R.id.dhcp_sec_dns;
                            TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.dhcp_sec_dns);
                            if (tPTextField4 != null) {
                                i10 = R.id.dhcp_setting_disable_hint;
                                TextView textView2 = (TextView) d.a(view, R.id.dhcp_setting_disable_hint);
                                if (textView2 != null) {
                                    i10 = R.id.dhcp_start_ip;
                                    TPTextField tPTextField5 = (TPTextField) d.a(view, R.id.dhcp_start_ip);
                                    if (tPTextField5 != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            return new m2((ConstraintLayout) view, tPTextField, tPConstraintCardView, tPTextField2, textView, tPTextField3, tPTextField4, textView2, tPTextField5, g.a(a10));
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
    public static m2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_dhcp_server_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83631a;
    }
}
