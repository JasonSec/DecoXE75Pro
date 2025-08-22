package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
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

public final class qc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84717a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84718b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f84719c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f84720d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f84721e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84722f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f84723g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f84724h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f84725i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPUnderlineButton f84726j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f84727k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f84728l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f84729m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f84730n;

    private qc(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull Button button2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f84717a = constraintLayout;
        this.f84718b = button;
        this.f84719c = tPTextView;
        this.f84720d = button2;
        this.f84721e = imageView;
        this.f84722f = textView;
        this.f84723g = tPTextViewDrawable;
        this.f84724h = tPTextViewDrawable2;
        this.f84725i = tPTextViewDrawable3;
        this.f84726j = tPUnderlineButton;
        this.f84727k = gVar;
        this.f84728l = tPConstraintCardView;
        this.f84729m = tPTwoLineItemView;
        this.f84730n = tPTwoLineItemView2;
    }

    @NonNull
    public static qc a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.btn_retry;
        Button button = (Button) d.a(view2, R.id.btn_retry);
        if (button != null) {
            i10 = R.id.connect_wifi_title;
            TPTextView tPTextView = (TPTextView) d.a(view2, R.id.connect_wifi_title);
            if (tPTextView != null) {
                i10 = R.id.copy_password_btn;
                Button button2 = (Button) d.a(view2, R.id.copy_password_btn);
                if (button2 != null) {
                    i10 = R.id.error_iv;
                    ImageView imageView = (ImageView) d.a(view2, R.id.error_iv);
                    if (imageView != null) {
                        i10 = R.id.error_subtitle;
                        TextView textView = (TextView) d.a(view2, R.id.error_subtitle);
                        if (textView != null) {
                            i10 = R.id.error_tip_1;
                            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.error_tip_1);
                            if (tPTextViewDrawable != null) {
                                i10 = R.id.error_tip_2;
                                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.error_tip_2);
                                if (tPTextViewDrawable2 != null) {
                                    i10 = R.id.error_tip_3;
                                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, R.id.error_tip_3);
                                    if (tPTextViewDrawable3 != null) {
                                        i10 = R.id.feedback_btn;
                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.feedback_btn);
                                        if (tPUnderlineButton != null) {
                                            i10 = R.id.toolbar;
                                            View a10 = d.a(view2, R.id.toolbar);
                                            if (a10 != null) {
                                                g a11 = g.a(a10);
                                                i10 = R.id.wifi_info_cv;
                                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.wifi_info_cv);
                                                if (tPConstraintCardView != null) {
                                                    i10 = R.id.wifi_name_item;
                                                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.wifi_name_item);
                                                    if (tPTwoLineItemView != null) {
                                                        i10 = R.id.wifi_password_item;
                                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.wifi_password_item);
                                                        if (tPTwoLineItemView2 != null) {
                                                            return new qc((ConstraintLayout) view2, button, tPTextView, button2, imageView, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPUnderlineButton, a11, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2);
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
    public static qc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_wifi_connect_failed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84717a;
    }
}
