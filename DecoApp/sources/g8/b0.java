package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTwoLineItemView f47145a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47146b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f47147c;

    private b0(@NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f47145a = tPTwoLineItemView;
        this.f47146b = textView;
        this.f47147c = tPTwoLineItemView2;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        int i10 = c.d.describe_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) view;
            return new b0(tPTwoLineItemView, textView, tPTwoLineItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_list_with_description, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPTwoLineItemView getRoot() {
        return this.f47145a;
    }
}
