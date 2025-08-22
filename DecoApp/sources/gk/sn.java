package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85317a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85318b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f85319c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f85320d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85321e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85322f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f85323g;

    private sn(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ConstraintLayout constraintLayout2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextView tPTextView) {
        this.f85317a = constraintLayout;
        this.f85318b = button;
        this.f85319c = constraintLayout2;
        this.f85320d = tPSingleLineItemView;
        this.f85321e = textView;
        this.f85322f = tPConstraintCardView;
        this.f85323g = tPTextView;
    }

    @NonNull
    public static sn a(@NonNull View view) {
        int i10 = R.id.confirm_btn;
        Button button = (Button) d.a(view, R.id.confirm_btn);
        if (button != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = R.id.item_region;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.item_region);
            if (tPSingleLineItemView != null) {
                i10 = R.id.note_tv;
                TextView textView = (TextView) d.a(view, R.id.note_tv);
                if (textView != null) {
                    i10 = R.id.region_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.region_cv);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                        if (tPTextView != null) {
                            return new sn(constraintLayout, button, constraintLayout, tPSingleLineItemView, textView, tPConstraintCardView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static sn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_confirm_region, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85317a;
    }
}
