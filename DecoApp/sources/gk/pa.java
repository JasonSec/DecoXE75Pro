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
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84406a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84407b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f84408c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f84409d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f84410e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f84411f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f84412g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f84413h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f84414i;

    private pa(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull Button button2, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f84406a = constraintLayout;
        this.f84407b = textView;
        this.f84408c = tPTextView;
        this.f84409d = button;
        this.f84410e = button2;
        this.f84411f = gVar;
        this.f84412g = tPConstraintCardView;
        this.f84413h = tPTwoLineItemView;
        this.f84414i = tPTwoLineItemView2;
    }

    @NonNull
    public static pa a(@NonNull View view) {
        int i10 = R.id.connect_wifi_note;
        TextView textView = (TextView) d.a(view, R.id.connect_wifi_note);
        if (textView != null) {
            i10 = R.id.connect_wifi_title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.connect_wifi_title);
            if (tPTextView != null) {
                i10 = R.id.copy_password_btn;
                Button button = (Button) d.a(view, R.id.copy_password_btn);
                if (button != null) {
                    i10 = R.id.next_btn;
                    Button button2 = (Button) d.a(view, R.id.next_btn);
                    if (button2 != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            g a11 = g.a(a10);
                            i10 = R.id.wifi_info_cv;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.wifi_info_cv);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.wifi_name_item;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.wifi_name_item);
                                if (tPTwoLineItemView != null) {
                                    i10 = R.id.wifi_password_item;
                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.wifi_password_item);
                                    if (tPTwoLineItemView2 != null) {
                                        return new pa((ConstraintLayout) view, textView, tPTextView, button, button2, a11, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2);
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
    public static pa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_wifi_connect, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84406a;
    }
}
