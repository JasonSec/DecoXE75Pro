package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class eb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81609a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81610b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f81611c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f81612d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final NestedScrollView f81613e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f81614f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPBlankView f81615g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f81616h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f81617i;

    private eb(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull Button button, @NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView, @NonNull TPBlankView tPBlankView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f81609a = constraintLayout;
        this.f81610b = textView;
        this.f81611c = tPUnderlineButton;
        this.f81612d = button;
        this.f81613e = nestedScrollView;
        this.f81614f = recyclerView;
        this.f81615g = tPBlankView;
        this.f81616h = tPTextView;
        this.f81617i = gVar;
    }

    @NonNull
    public static eb a(@NonNull View view) {
        int i10 = R.id.content_tv;
        TextView textView = (TextView) d.a(view, R.id.content_tv);
        if (textView != null) {
            i10 = R.id.keep_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.keep_btn);
            if (tPUnderlineButton != null) {
                i10 = R.id.remove_btn;
                Button button = (Button) d.a(view, R.id.remove_btn);
                if (button != null) {
                    i10 = R.id.remove_device_nv;
                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.remove_device_nv);
                    if (nestedScrollView != null) {
                        i10 = R.id.remove_device_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.remove_device_rv);
                        if (recyclerView != null) {
                            i10 = R.id.rv_loading_bv;
                            TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.rv_loading_bv);
                            if (tPBlankView != null) {
                                i10 = R.id.title_tv;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                                if (tPTextView != null) {
                                    i10 = R.id.toolbar;
                                    View a10 = d.a(view, R.id.toolbar);
                                    if (a10 != null) {
                                        return new eb((ConstraintLayout) view, textView, tPUnderlineButton, button, nestedScrollView, recyclerView, tPBlankView, tPTextView, g.a(a10));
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
    public static eb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static eb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_fast_switch_remove_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81609a;
    }
}
