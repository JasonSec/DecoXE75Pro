package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83622a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83623b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83624c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f83625d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83626e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f83627f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f83628g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83629h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f83630i;

    private m1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull Group group, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull RecyclerView recyclerView2) {
        this.f83622a = constraintLayout;
        this.f83623b = textView;
        this.f83624c = recyclerView;
        this.f83625d = group;
        this.f83626e = textView2;
        this.f83627f = tPSingleLineItemView;
        this.f83628g = tPConstraintCardView;
        this.f83629h = textView3;
        this.f83630i = recyclerView2;
    }

    @NonNull
    public static m1 a(@NonNull View view) {
        int i10 = R.id.speed_limit_download;
        TextView textView = (TextView) d.a(view, R.id.speed_limit_download);
        if (textView != null) {
            i10 = R.id.speed_limit_download_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.speed_limit_download_rv);
            if (recyclerView != null) {
                i10 = R.id.speed_limit_group;
                Group group = (Group) d.a(view, R.id.speed_limit_group);
                if (group != null) {
                    i10 = R.id.speed_limit_note;
                    TextView textView2 = (TextView) d.a(view, R.id.speed_limit_note);
                    if (textView2 != null) {
                        i10 = R.id.speed_limit_status;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.speed_limit_status);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.speed_limit_status_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.speed_limit_status_card);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.speed_limit_upload;
                                TextView textView3 = (TextView) d.a(view, R.id.speed_limit_upload);
                                if (textView3 != null) {
                                    i10 = R.id.speed_limit_upload_rv;
                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.speed_limit_upload_rv);
                                    if (recyclerView2 != null) {
                                        return new m1((ConstraintLayout) view, textView, recyclerView, group, textView2, tPSingleLineItemView, tPConstraintCardView, textView3, recyclerView2);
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
    public static m1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_speed_limit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83622a;
    }
}
