package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85000a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f85001b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f85002c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f85003d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f85004e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f85005f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f85006g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85007h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f85008i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f85009j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f85010k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85011l;

    private rc(@NonNull NestedScrollView nestedScrollView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView, @NonNull Group group, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull RecyclerView recyclerView2, @NonNull TPTextView tPTextView2, @NonNull TextView textView2) {
        this.f85000a = nestedScrollView;
        this.f85001b = tPTextViewDrawable;
        this.f85002c = recyclerView;
        this.f85003d = tPTextView;
        this.f85004e = group;
        this.f85005f = tPTextViewDrawable2;
        this.f85006g = tPTextViewDrawable3;
        this.f85007h = textView;
        this.f85008i = tPTextViewDrawable4;
        this.f85009j = recyclerView2;
        this.f85010k = tPTextView2;
        this.f85011l = textView2;
    }

    @NonNull
    public static rc a(@NonNull View view) {
        int i10 = R.id.ap_note_tv;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.ap_note_tv);
        if (tPTextViewDrawable != null) {
            i10 = R.id.ap_priority_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.ap_priority_rv);
            if (recyclerView != null) {
                i10 = R.id.ap_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.ap_title_tv);
                if (tPTextView != null) {
                    i10 = R.id.content_group;
                    Group group = (Group) d.a(view, R.id.content_group);
                    if (group != null) {
                        i10 = R.id.model_power_tv;
                        TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.model_power_tv);
                        if (tPTextViewDrawable2 != null) {
                            i10 = R.id.no_recommend_tv;
                            TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.no_recommend_tv);
                            if (tPTextViewDrawable3 != null) {
                                i10 = R.id.note_tv;
                                TextView textView = (TextView) d.a(view, R.id.note_tv);
                                if (textView != null) {
                                    i10 = R.id.re_note_tv;
                                    TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, R.id.re_note_tv);
                                    if (tPTextViewDrawable4 != null) {
                                        i10 = R.id.re_priority_rv;
                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.re_priority_rv);
                                        if (recyclerView2 != null) {
                                            i10 = R.id.re_title_tv;
                                            TPTextView tPTextView2 = (TPTextView) d.a(view, R.id.re_title_tv);
                                            if (tPTextView2 != null) {
                                                i10 = R.id.topology_limit_tip_tv;
                                                TextView textView2 = (TextView) d.a(view, R.id.topology_limit_tip_tv);
                                                if (textView2 != null) {
                                                    return new rc((NestedScrollView) view, tPTextViewDrawable, recyclerView, tPTextView, group, tPTextViewDrawable2, tPTextViewDrawable3, textView, tPTextViewDrawable4, recyclerView2, tPTextView2, textView2);
                                                }
                                            }
                                        }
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
    public static rc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_more_deco, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85000a;
    }
}
