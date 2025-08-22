package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85969a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85970b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85971c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f85972d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f85973e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85974f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f85975g;

    private vh(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f85969a = constraintLayout;
        this.f85970b = tPConstraintCardView;
        this.f85971c = tPSingleLineItemView;
        this.f85972d = tPTextViewDrawable;
        this.f85973e = tPTextViewDrawable2;
        this.f85974f = tPTwoLineItemView;
        this.f85975g = tPConstraintCardView2;
    }

    @NonNull
    public static vh a(@NonNull View view) {
        int i10 = R.id.config_file_content_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.config_file_content_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.config_file_content_sw;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.config_file_content_sw);
            if (tPSingleLineItemView != null) {
                i10 = R.id.config_file_tip1;
                TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.config_file_tip1);
                if (tPTextViewDrawable != null) {
                    i10 = R.id.config_file_tip2;
                    TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.config_file_tip2);
                    if (tPTextViewDrawable2 != null) {
                        i10 = R.id.open_config_file_tw;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.open_config_file_tw);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.server_open_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.server_open_card);
                            if (tPConstraintCardView2 != null) {
                                return new vh((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPTextViewDrawable, tPTextViewDrawable2, tPTwoLineItemView, tPConstraintCardView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_third_party_upload_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85969a;
    }
}
