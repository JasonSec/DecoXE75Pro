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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class db implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81277a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81278b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f81279c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81280d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f81281e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f81282f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f81283g;

    private db(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull g gVar) {
        this.f81277a = constraintLayout;
        this.f81278b = button;
        this.f81279c = tPUnderlineButton;
        this.f81280d = textView;
        this.f81281e = recyclerView;
        this.f81282f = tPTextViewDrawable;
        this.f81283g = gVar;
    }

    @NonNull
    public static db a(@NonNull View view) {
        int i10 = R.id.retry_btn;
        Button button = (Button) d.a(view, R.id.retry_btn);
        if (button != null) {
            i10 = R.id.skip_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.skip_btn);
            if (tPUnderlineButton != null) {
                i10 = R.id.status_comment;
                TextView textView = (TextView) d.a(view, R.id.status_comment);
                if (textView != null) {
                    i10 = R.id.status_message_list;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.status_message_list);
                    if (recyclerView != null) {
                        i10 = R.id.status_title;
                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.status_title);
                        if (tPTextViewDrawable != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new db((ConstraintLayout) view, button, tPUnderlineButton, textView, recyclerView, tPTextViewDrawable, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static db c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static db d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_fast_switch_internet_error, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81277a;
    }
}
