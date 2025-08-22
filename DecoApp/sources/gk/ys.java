package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ys implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86757a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final NestedScrollView f86758b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f86759c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f86760d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f86761e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f86762f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f86763g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86764h;

    private ys(@NonNull ConstraintLayout constraintLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TextView textView) {
        this.f86757a = constraintLayout;
        this.f86758b = nestedScrollView;
        this.f86759c = tPBlankView;
        this.f86760d = recyclerView;
        this.f86761e = tPUnderlineButton;
        this.f86762f = tPTextViewDrawable;
        this.f86763g = tPTextViewDrawable2;
        this.f86764h = textView;
    }

    @NonNull
    public static ys a(@NonNull View view) {
        int i10 = R.id.failed_group;
        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.failed_group);
        if (nestedScrollView != null) {
            i10 = R.id.loading_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.loading_view);
            if (tPBlankView != null) {
                i10 = R.id.server_config_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.server_config_rv);
                if (recyclerView != null) {
                    i10 = R.id.server_list_refresh_btn;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.server_list_refresh_btn);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.server_not_found_tip1;
                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.server_not_found_tip1);
                        if (tPTextViewDrawable != null) {
                            i10 = R.id.server_not_found_tip2;
                            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.server_not_found_tip2);
                            if (tPTextViewDrawable2 != null) {
                                i10 = R.id.server_not_found_tv;
                                TextView textView = (TextView) d.a(view, R.id.server_not_found_tv);
                                if (textView != null) {
                                    return new ys((ConstraintLayout) view, nestedScrollView, tPBlankView, recyclerView, tPUnderlineButton, tPTextViewDrawable, tPTextViewDrawable2, textView);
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
    public static ys c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ys d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_third_party_vpn, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86757a;
    }
}
