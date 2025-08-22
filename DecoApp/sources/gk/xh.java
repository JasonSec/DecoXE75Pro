package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f86437a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86438b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f86439c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86440d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f86441e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86442f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialDivider f86443g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ProgressBar f86444h;

    private xh(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull ProgressBar progressBar) {
        this.f86437a = tPConstraintCardView;
        this.f86438b = tPTwoLineItemView;
        this.f86439c = group;
        this.f86440d = tPTwoLineItemView2;
        this.f86441e = tPTwoLineItemView3;
        this.f86442f = textView;
        this.f86443g = materialDivider;
        this.f86444h = progressBar;
    }

    @NonNull
    public static xh a(@NonNull View view) {
        int i10 = R.id.time_machine_disk_tv;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.time_machine_disk_tv);
        if (tPTwoLineItemView != null) {
            i10 = R.id.time_machine_set_group;
            Group group = (Group) d.a(view, R.id.time_machine_set_group);
            if (group != null) {
                i10 = R.id.time_machine_storage_limit;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.time_machine_storage_limit);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.usb_device_found;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.usb_device_found);
                    if (tPTwoLineItemView3 != null) {
                        i10 = R.id.usb_device_space_tv;
                        TextView textView = (TextView) d.a(view, R.id.usb_device_space_tv);
                        if (textView != null) {
                            i10 = R.id.usb_divider;
                            MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.usb_divider);
                            if (materialDivider != null) {
                                i10 = R.id.usb_storage_progress;
                                ProgressBar progressBar = (ProgressBar) d.a(view, R.id.usb_storage_progress);
                                if (progressBar != null) {
                                    return new xh((TPConstraintCardView) view, tPTwoLineItemView, group, tPTwoLineItemView2, tPTwoLineItemView3, textView, materialDivider, progressBar);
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
    public static xh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_time_machine_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f86437a;
    }
}
