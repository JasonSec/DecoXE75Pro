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
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class gp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82209a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f82210b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPListSectionView f82211c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f82212d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82213e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82214f;

    private gp(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f82209a = constraintLayout;
        this.f82210b = recyclerView;
        this.f82211c = tPListSectionView;
        this.f82212d = button;
        this.f82213e = textView;
        this.f82214f = textView2;
    }

    @NonNull
    public static gp a(@NonNull View view) {
        int i10 = R.id.hotpot_list_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.hotpot_list_rv);
        if (recyclerView != null) {
            i10 = R.id.hotpot_list_title;
            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.hotpot_list_title);
            if (tPListSectionView != null) {
                i10 = R.id.next_btn;
                Button button = (Button) d.a(view, R.id.next_btn);
                if (button != null) {
                    i10 = R.id.switch_hotspot_tip;
                    TextView textView = (TextView) d.a(view, R.id.switch_hotspot_tip);
                    if (textView != null) {
                        i10 = R.id.switch_hotspot_title;
                        TextView textView2 = (TextView) d.a(view, R.id.switch_hotspot_title);
                        if (textView2 != null) {
                            return new gp((ConstraintLayout) view, recyclerView, tPListSectionView, button, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static gp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static gp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_hotspot_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82209a;
    }
}
