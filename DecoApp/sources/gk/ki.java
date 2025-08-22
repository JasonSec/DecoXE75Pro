package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ki implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83221a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83222b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f83223c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f83224d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f83225e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f83226f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f83227g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83228h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f83229i;

    private ki(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView3) {
        this.f83221a = constraintLayout;
        this.f83222b = tPConstraintCardView;
        this.f83223c = group;
        this.f83224d = tPSingleLineItemView;
        this.f83225e = tPTwoLineItemView;
        this.f83226f = tPSingleLineItemView2;
        this.f83227g = tPTwoLineItemView2;
        this.f83228h = textView;
        this.f83229i = tPSingleLineItemView3;
    }

    @NonNull
    public static ki a(@NonNull View view) {
        int i10 = R.id.agent_band_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.agent_band_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.agent_band_group;
            Group group = (Group) d.a(view, R.id.agent_band_group);
            if (group != null) {
                i10 = R.id.agent_band_off;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.agent_band_off);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.agent_band_password;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.agent_band_password);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.agent_band_share;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.agent_band_share);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.agent_band_ssid;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.agent_band_ssid);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.agent_band_tip;
                                TextView textView = (TextView) d.a(view, R.id.agent_band_tip);
                                if (textView != null) {
                                    i10 = R.id.agent_band_title;
                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, R.id.agent_band_title);
                                    if (tPSingleLineItemView3 != null) {
                                        return new ki((ConstraintLayout) view, tPConstraintCardView, group, tPSingleLineItemView, tPTwoLineItemView, tPSingleLineItemView2, tPTwoLineItemView2, textView, tPSingleLineItemView3);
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
    public static ki c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ki d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_wireless_band, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83221a;
    }
}
