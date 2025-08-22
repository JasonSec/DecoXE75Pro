package com.tplink.tpm5.component.account.notify.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.notify.bean.DeviceSelectBean;
import gk.en;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pf.b;

public class NotificationSelectDeviceFragment extends TPModalBottomSheet {

    /* renamed from: i1  reason: collision with root package name */
    private static final String f58739i1 = "device_list";
    private en X;
    private b Y;
    private List<DeviceSelectBean> Z;

    /* renamed from: b1  reason: collision with root package name */
    private a f58740b1;

    public interface a {
        void a(List<DeviceSelectBean> list);
    }

    private void I2() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.Z = (List) arguments.getSerializable(f58739i1);
        }
        if (this.Z == null) {
            this.Z = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (DeviceSelectBean next : this.Z) {
            arrayList.add(new DeviceSelectBean(next.getMeshDevice(), next.isSelected(), next.getNetworkName()));
        }
        b bVar = new b(arrayList);
        this.Y = bVar;
        this.X.f81688d.setAdapter(bVar);
        this.Y.k(new b(this));
    }

    private boolean J2(List<DeviceSelectBean> list, List<DeviceSelectBean> list2) {
        int size = list.size();
        if (list2 == null || size != list2.size()) {
            return true;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10).isSelected() != list2.get(i10).isSelected()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2() {
        h2(Boolean.valueOf(J2(this.Z, this.Y.f())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(TPModalBottomSheet tPModalBottomSheet) {
        a aVar = this.f58740b1;
        if (aVar != null) {
            aVar.a(this.Y.f());
        }
        dismiss();
    }

    public static NotificationSelectDeviceFragment M2(List<DeviceSelectBean> list) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f58739i1, (Serializable) list);
        NotificationSelectDeviceFragment notificationSelectDeviceFragment = new NotificationSelectDeviceFragment();
        notificationSelectDeviceFragment.setArguments(bundle);
        return notificationSelectDeviceFragment;
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.X = en.a(view);
        I2();
    }

    public void N2(a aVar) {
        this.f58740b1 = aVar;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_done));
        h2(bool);
        V1(new a(this));
        S1(Integer.valueOf(R.layout.sheet_client_block_list_select));
        return super.onCreateDialog(bundle);
    }
}
