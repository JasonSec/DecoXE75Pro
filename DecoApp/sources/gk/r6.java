package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84941a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84942b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84943c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f84944d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f84945e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f84946f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84947g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f84948h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f84949i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f84950j;

    private r6(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f84941a = constraintLayout;
        this.f84942b = textView;
        this.f84943c = tPConstraintCardView;
        this.f84944d = tPSingleLineItemView;
        this.f84945e = tPTwoLineItemView;
        this.f84946f = tPTwoLineItemView2;
        this.f84947g = tPTwoLineItemView3;
        this.f84948h = tPTwoLineItemView4;
        this.f84949i = tPTwoLineItemView5;
        this.f84950j = tPConstraintCardView2;
    }

    @NonNull
    public static r6 a(@NonNull View view) {
        int i10 = R.id.setting_ftp_internet_tv;
        TextView textView = (TextView) d.a(view, R.id.setting_ftp_internet_tv);
        if (textView != null) {
            i10 = R.id.usb3_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.usb3_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.usb3_interference;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.usb3_interference);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.usb_ftp_internet;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.usb_ftp_internet);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.usb_ftp_local;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.usb_ftp_local);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.usb_media;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.usb_media);
                            if (tPTwoLineItemView3 != null) {
                                i10 = R.id.usb_network_neighborhood;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.usb_network_neighborhood);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = R.id.usb_server;
                                    TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view, R.id.usb_server);
                                    if (tPTwoLineItemView5 != null) {
                                        i10 = R.id.usb_server_card;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.usb_server_card);
                                        if (tPConstraintCardView2 != null) {
                                            return new r6((ConstraintLayout) view, textView, tPConstraintCardView, tPSingleLineItemView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPConstraintCardView2);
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
    public static r6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_usb_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84941a;
    }
}
