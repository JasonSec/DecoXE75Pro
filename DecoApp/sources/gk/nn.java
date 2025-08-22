package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83943a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83944b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f83945c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f83946d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83947e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83948f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83949g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83950h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f83951i;

    private nn(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TPBlankView tPBlankView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull Button button2) {
        this.f83943a = nestedScrollView;
        this.f83944b = button;
        this.f83945c = tPBlankView;
        this.f83946d = materialCardView;
        this.f83947e = recyclerView;
        this.f83948f = textView;
        this.f83949g = textView2;
        this.f83950h = textView3;
        this.f83951i = button2;
    }

    @NonNull
    public static nn a(@NonNull View view) {
        int i10 = R.id.add_client_btn;
        Button button = (Button) d.a(view, R.id.add_client_btn);
        if (button != null) {
            i10 = R.id.client_empty_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.client_empty_view);
            if (tPBlankView != null) {
                i10 = R.id.client_list_device_card;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.client_list_device_card);
                if (materialCardView != null) {
                    i10 = R.id.client_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.client_list_rv);
                    if (recyclerView != null) {
                        i10 = R.id.select_all_tv;
                        TextView textView = (TextView) d.a(view, R.id.select_all_tv);
                        if (textView != null) {
                            i10 = R.id.select_client_tip_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.select_client_tip_tv);
                            if (textView2 != null) {
                                i10 = R.id.select_client_title_tv;
                                TextView textView3 = (TextView) d.a(view, R.id.select_client_title_tv);
                                if (textView3 != null) {
                                    i10 = R.id.skip_select_btn;
                                    Button button2 = (Button) d.a(view, R.id.skip_select_btn);
                                    if (button2 != null) {
                                        return new nn((NestedScrollView) view, button, tPBlankView, materialCardView, recyclerView, textView, textView2, textView3, button2);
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
    public static nn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_white_list_select_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83943a;
    }
}
