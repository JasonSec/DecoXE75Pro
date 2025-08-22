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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83195a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83196b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f83197c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f83198d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83199e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f83200f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83201g;

    private kc(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView, @NonNull TextView textView) {
        this.f83195a = constraintLayout;
        this.f83196b = button;
        this.f83197c = tPUnderlineButton;
        this.f83198d = gVar;
        this.f83199e = recyclerView;
        this.f83200f = tPTextView;
        this.f83201g = textView;
    }

    @NonNull
    public static kc a(@NonNull View view) {
        int i10 = R.id.btn_next;
        Button button = (Button) d.a(view, R.id.btn_next);
        if (button != null) {
            i10 = R.id.btn_skip;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.btn_skip);
            if (tPUnderlineButton != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    g a11 = g.a(a10);
                    i10 = R.id.voip_number_list;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.voip_number_list);
                    if (recyclerView != null) {
                        i10 = R.id.voip_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.voip_title);
                        if (tPTextView != null) {
                            i10 = R.id.voip_top_tip;
                            TextView textView = (TextView) d.a(view, R.id.voip_top_tip);
                            if (textView != null) {
                                return new kc((ConstraintLayout) view, button, tPUnderlineButton, a11, recyclerView, tPTextView, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_telephony_setup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83195a;
    }
}
