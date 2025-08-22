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
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ab implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80477a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f80478b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80479c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f80480d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f80481e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f80482f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f80483g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f80484h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f80485i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f80486j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f80487k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f80488l;

    private ab(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextView tPTextView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button2, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f80477a = constraintLayout;
        this.f80478b = button;
        this.f80479c = textView;
        this.f80480d = tPTextViewDrawable;
        this.f80481e = tPTextViewDrawable2;
        this.f80482f = tPTextView;
        this.f80483g = tPUnderlineButton;
        this.f80484h = button2;
        this.f80485i = gVar;
        this.f80486j = tPConstraintCardView;
        this.f80487k = tPTwoLineItemView;
        this.f80488l = tPTwoLineItemView2;
    }

    @NonNull
    public static ab a(@NonNull View view) {
        int i10 = R.id.connect_btn;
        Button button = (Button) d.a(view, R.id.connect_btn);
        if (button != null) {
            i10 = R.id.connect_wifi_subtitle;
            TextView textView = (TextView) d.a(view, R.id.connect_wifi_subtitle);
            if (textView != null) {
                i10 = R.id.connect_wifi_tip1;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.connect_wifi_tip1);
                if (tPTextViewDrawable != null) {
                    i10 = R.id.connect_wifi_tip2;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.connect_wifi_tip2);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.connect_wifi_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.connect_wifi_title);
                        if (tPTextView != null) {
                            i10 = R.id.link_btn;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.link_btn);
                            if (tPUnderlineButton != null) {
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
                                                    return new ab((ConstraintLayout) view, button, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextView, tPUnderlineButton, button2, a11, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2);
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
    public static ab c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ab d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_disconnection_error, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80477a;
    }
}
