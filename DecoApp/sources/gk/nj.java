package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83922a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPCheckbox f83923b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f83924c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f83925d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f83926e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83927f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f83928g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83929h;

    private nj(@NonNull ConstraintLayout constraintLayout, @NonNull TPCheckbox tPCheckbox, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2) {
        this.f83922a = constraintLayout;
        this.f83923b = tPCheckbox;
        this.f83924c = tPTextViewDrawable;
        this.f83925d = button;
        this.f83926e = tPConstraintCardView;
        this.f83927f = textView;
        this.f83928g = recyclerView;
        this.f83929h = textView2;
    }

    @NonNull
    public static nj a(@NonNull View view) {
        int i10 = R.id.auto_update_box;
        TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, R.id.auto_update_box);
        if (tPCheckbox != null) {
            i10 = R.id.auto_update_tip;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.auto_update_tip);
            if (tPTextViewDrawable != null) {
                i10 = R.id.btn_bottom_content;
                Button button = (Button) d.a(view, R.id.btn_bottom_content);
                if (button != null) {
                    i10 = R.id.cv_update_info;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.cv_update_info);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.incompatible_oversized_firmware_tv;
                        TextView textView = (TextView) d.a(view, R.id.incompatible_oversized_firmware_tv);
                        if (textView != null) {
                            i10 = R.id.rv_update_info_list;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.rv_update_info_list);
                            if (recyclerView != null) {
                                i10 = R.id.tv_info_tip;
                                TextView textView2 = (TextView) d.a(view, R.id.tv_info_tip);
                                if (textView2 != null) {
                                    return new nj((ConstraintLayout) view, tPCheckbox, tPTextViewDrawable, button, tPConstraintCardView, textView, recyclerView, textView2);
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
    public static nj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firmware_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83922a;
    }
}
