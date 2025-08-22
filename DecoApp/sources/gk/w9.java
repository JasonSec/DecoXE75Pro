package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86126a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86127b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86128c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86129d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86130e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f86131f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPWheelView f86132g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final NestedScrollView f86133h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f86134i;

    private w9(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TPWheelView tPWheelView, @NonNull NestedScrollView nestedScrollView2, @NonNull Button button) {
        this.f86126a = nestedScrollView;
        this.f86127b = tPTwoLineItemView;
        this.f86128c = tPConstraintCardView;
        this.f86129d = textView;
        this.f86130e = textView2;
        this.f86131f = tPTextView;
        this.f86132g = tPWheelView;
        this.f86133h = nestedScrollView2;
        this.f86134i = button;
    }

    @NonNull
    public static w9 a(@NonNull View view) {
        int i10 = R.id.auto_update_time;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.auto_update_time);
        if (tPTwoLineItemView != null) {
            i10 = R.id.auto_update_time_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.auto_update_time_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.auto_update_time_note;
                TextView textView = (TextView) d.a(view, R.id.auto_update_time_note);
                if (textView != null) {
                    i10 = R.id.auto_update_time_tips_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.auto_update_time_tips_tv);
                    if (textView2 != null) {
                        i10 = R.id.auto_update_time_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.auto_update_time_title);
                        if (tPTextView != null) {
                            i10 = R.id.loop_view;
                            TPWheelView tPWheelView = (TPWheelView) d.a(view, R.id.loop_view);
                            if (tPWheelView != null) {
                                NestedScrollView nestedScrollView = (NestedScrollView) view;
                                i10 = R.id.update_enable_btn;
                                Button button = (Button) d.a(view, R.id.update_enable_btn);
                                if (button != null) {
                                    return new w9(nestedScrollView, tPTwoLineItemView, tPConstraintCardView, textView, textView2, tPTextView, tPWheelView, nestedScrollView, button);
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
    public static w9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_firmware_auto_upgrade, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86126a;
    }
}
