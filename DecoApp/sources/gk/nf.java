package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83908a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f83909b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f83910c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83911d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f83912e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f83913f;

    private nf(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4) {
        this.f83908a = tPConstraintCardView;
        this.f83909b = tPTwoLineItemView;
        this.f83910c = tPTwoLineItemView2;
        this.f83911d = textView;
        this.f83912e = tPTwoLineItemView3;
        this.f83913f = tPTwoLineItemView4;
    }

    @NonNull
    public static nf a(@NonNull View view) {
        int i10 = R.id.firmware_info_title;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.firmware_info_title);
        if (tPTwoLineItemView != null) {
            i10 = R.id.firmware_location_item;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.firmware_location_item);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.firmware_new_content_note;
                TextView textView = (TextView) d.a(view, R.id.firmware_new_content_note);
                if (textView != null) {
                    i10 = R.id.firmware_new_item;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.firmware_new_item);
                    if (tPTwoLineItemView3 != null) {
                        i10 = R.id.firmware_version_item;
                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.firmware_version_item);
                        if (tPTwoLineItemView4 != null) {
                            return new nf((TPConstraintCardView) view, tPTwoLineItemView, tPTwoLineItemView2, textView, tPTwoLineItemView3, tPTwoLineItemView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static nf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_firmware_info_v4, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83908a;
    }
}
