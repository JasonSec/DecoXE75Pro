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
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86619a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86620b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f86621c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPInnerErrorTextField f86622d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPInnerErrorTextField f86623e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f86624f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f86625g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ConstraintLayout f86626h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPUnderlineButton f86627i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f86628j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f86629k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f86630l;

    private y8(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPInnerErrorTextField tPInnerErrorTextField, @NonNull TPInnerErrorTextField tPInnerErrorTextField2, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull g gVar, @NonNull TPTextView tPTextView, @NonNull TextView textView) {
        this.f86619a = constraintLayout;
        this.f86620b = button;
        this.f86621c = tPUnderlineButton;
        this.f86622d = tPInnerErrorTextField;
        this.f86623e = tPInnerErrorTextField2;
        this.f86624f = imageView;
        this.f86625g = tPConstraintCardView;
        this.f86626h = constraintLayout2;
        this.f86627i = tPUnderlineButton2;
        this.f86628j = gVar;
        this.f86629k = tPTextView;
        this.f86630l = textView;
    }

    @NonNull
    public static y8 a(@NonNull View view) {
        int i10 = R.id.btn_primary;
        Button button = (Button) d.a(view, R.id.btn_primary);
        if (button != null) {
            i10 = R.id.btn_text;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_text);
            if (tPUnderlineButton != null) {
                i10 = R.id.edit_name;
                TPInnerErrorTextField tPInnerErrorTextField = (TPInnerErrorTextField) d.a(view, R.id.edit_name);
                if (tPInnerErrorTextField != null) {
                    i10 = R.id.edit_password;
                    TPInnerErrorTextField tPInnerErrorTextField2 = (TPInnerErrorTextField) d.a(view, R.id.edit_password);
                    if (tPInnerErrorTextField2 != null) {
                        i10 = R.id.error_iv;
                        ImageView imageView = (ImageView) d.a(view, R.id.error_iv);
                        if (imageView != null) {
                            i10 = R.id.input_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.input_card);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.ll_content;
                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.ll_content);
                                if (constraintLayout != null) {
                                    i10 = R.id.need_diff_name;
                                    TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view, R.id.need_diff_name);
                                    if (tPUnderlineButton2 != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            g a11 = g.a(a10);
                                            i10 = R.id.tv_head;
                                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.tv_head);
                                            if (tPTextView != null) {
                                                i10 = R.id.tv_tip;
                                                TextView textView = (TextView) d.a(view, R.id.tv_tip);
                                                if (textView != null) {
                                                    return new y8((ConstraintLayout) view, button, tPUnderlineButton, tPInnerErrorTextField, tPInnerErrorTextField2, imageView, tPConstraintCardView, constraintLayout, tPUnderlineButton2, a11, tPTextView, textView);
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
    public static y8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_create_wifi_same_ssid_v2, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86619a;
    }
}
