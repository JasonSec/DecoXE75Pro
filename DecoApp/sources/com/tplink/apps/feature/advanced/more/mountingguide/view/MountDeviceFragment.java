package com.tplink.apps.feature.advanced.more.mountingguide.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace;
import com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import k7.i;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\u000e\u001a\u00020\fH\u0016R\u001b\u0010\u0014\u001a\u00020\u000f8VX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/mountingguide/view/MountDeviceFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/i;", "Lcom/tplink/apps/data/advanced/more/mountingguide/model/DeviceMountPlace;", "u1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "t1", "Lkotlin/d1;", "l1", "w1", "Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "o", "Lkotlin/p;", "v1", "()Lcom/tplink/apps/feature/advanced/more/mountingguide/viewModel/MountGuideViewModel;", "viewModel", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
public class MountDeviceFragment extends Hilt_MountDeviceFragment<i> {

    /* renamed from: p  reason: collision with root package name */
    private static c f30118p;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30119o = FragmentViewModelLazyKt.h(this, n0.d(MountGuideViewModel.class), new MountDeviceFragment$special$$inlined$activityViewModels$default$1(this), new MountDeviceFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new MountDeviceFragment$special$$inlined$activityViewModels$default$3(this));

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30120a;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace[] r0 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.OUTDOOR_POLE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.OUTDOOR_WALL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.POE_WALL_JUNCTION_BOX     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.POE_WALL_OR_CEILING     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.BLUETOOTH_POLE     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.BLUETOOTH_WALL     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.BLUETOOTH_WINDOW     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f30120a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.mountingguide.view.MountDeviceFragment.a.<clinit>():void");
        }
    }

    private final DeviceMountPlace u1() {
        String string = requireArguments().getString(MountPlaceStartFragment.f30132w);
        DeviceMountPlace deviceMountPlace = DeviceMountPlace.OUTDOOR_WALL;
        if (f0.g(string, deviceMountPlace.name())) {
            return deviceMountPlace;
        }
        DeviceMountPlace deviceMountPlace2 = DeviceMountPlace.OUTDOOR_POLE;
        if (!f0.g(string, deviceMountPlace2.name())) {
            deviceMountPlace2 = DeviceMountPlace.POE_WALL_JUNCTION_BOX;
            if (!f0.g(string, deviceMountPlace2.name())) {
                deviceMountPlace2 = DeviceMountPlace.POE_WALL_OR_CEILING;
                if (!f0.g(string, deviceMountPlace2.name())) {
                    deviceMountPlace2 = DeviceMountPlace.BLUETOOTH_POLE;
                    if (!f0.g(string, deviceMountPlace2.name())) {
                        deviceMountPlace2 = DeviceMountPlace.BLUETOOTH_WALL;
                        if (!f0.g(string, deviceMountPlace2.name())) {
                            deviceMountPlace2 = DeviceMountPlace.BLUETOOTH_WINDOW;
                            if (!f0.g(string, deviceMountPlace2.name())) {
                                return deviceMountPlace;
                            }
                        }
                    }
                }
            }
        }
        return deviceMountPlace2;
    }

    /* access modifiers changed from: private */
    public static final void x1(MountDeviceFragment mountDeviceFragment, View view) {
        if (f30118p == null) {
            f30118p = new c();
        }
        if (!f30118p.b(d.b("com/tplink/apps/feature/advanced/more/mountingguide/view/MountDeviceFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(mountDeviceFragment, "this$0");
            mountDeviceFragment.requireActivity().finish();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        w1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: t1 */
    public i q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        i c10 = i.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    @NotNull
    public MountGuideViewModel v1() {
        return (MountGuideViewModel) this.f30119o.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0114, code lost:
        r2 = requireContext();
        kotlin.jvm.internal.f0.o(r2, "requireContext()");
        r0.i(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x00aa, code lost:
        r2 = requireContext();
        kotlin.jvm.internal.f0.o(r2, "requireContext()");
        r0.i(r1, r2);
        r0 = ((k7.i) N0()).f33722e;
        kotlin.jvm.internal.f0.o(r0, "viewBinding.nextBtn");
        r0.setVisibility(8);
        setHasOptionsMenu(true);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w1() {
        /*
            r7 = this;
            t1.c r0 = r7.N0()
            k7.i r0 = (k7.i) r0
            a7.g r0 = r0.f33721d
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.f22378b
            java.lang.String r1 = ""
            r0.setTitle(r1)
            t1.c r0 = r7.N0()
            k7.i r0 = (k7.i) r0
            a7.g r0 = r0.f33721d
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.f22378b
            r7.j1(r0)
            t1.c r0 = r7.N0()
            k7.i r0 = (k7.i) r0
            a7.g r0 = r0.f33721d
            com.tplink.design.topbar.TPMaterialToolBar r0 = r0.f22378b
            int r1 = com.tplink.apps.design.c.f.mp_svg_nav_arrow_start
            r0.setNavigationIcon((int) r1)
            t1.c r0 = r7.N0()
            k7.i r0 = (k7.i) r0
            com.tplink.design.text.TPTextView r0 = r0.f33724g
            java.lang.String r1 = "viewBinding.titleTv"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r0.t()
            com.tplink.apps.feature.advanced.more.mountingguide.adapter.d r0 = new com.tplink.apps.feature.advanced.more.mountingguide.adapter.d
            com.tplink.apps.feature.advanced.more.mountingguide.viewModel.MountGuideViewModel r1 = r7.v1()
            r0.<init>(r1)
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.f33720c
            r1.setAdapter(r0)
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            android.widget.TextView r1 = r1.f33723f
            java.lang.String r2 = "viewBinding.noteTv"
            kotlin.jvm.internal.f0.o(r1, r2)
            r3 = 8
            r1.setVisibility(r3)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = r7.u1()
            int[] r4 = com.tplink.apps.feature.advanced.more.mountingguide.view.MountDeviceFragment.a.f30120a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            r4 = 1
            java.lang.String r5 = "viewBinding.nextBtn"
            java.lang.String r6 = "requireContext()"
            switch(r1) {
                case 1: goto L_0x0105;
                case 2: goto L_0x00f5;
                case 3: goto L_0x00d6;
                case 4: goto L_0x00c6;
                case 5: goto L_0x009b;
                case 6: goto L_0x008b;
                case 7: goto L_0x007b;
                default: goto L_0x0079;
            }
        L_0x0079:
            goto L_0x011e
        L_0x007b:
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            com.tplink.design.text.TPTextView r1 = r1.f33724g
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_mount_device_window_title
            r1.setText(r2)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.BLUETOOTH_WINDOW
            goto L_0x00aa
        L_0x008b:
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            com.tplink.design.text.TPTextView r1 = r1.f33724g
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_mount_device_wall_title
            r1.setText(r2)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.BLUETOOTH_WALL
            goto L_0x00aa
        L_0x009b:
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            com.tplink.design.text.TPTextView r1 = r1.f33724g
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_mount_device_pole_title
            r1.setText(r2)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.BLUETOOTH_POLE
        L_0x00aa:
            android.content.Context r2 = r7.requireContext()
            kotlin.jvm.internal.f0.o(r2, r6)
            r0.i(r1, r2)
            t1.c r0 = r7.N0()
            k7.i r0 = (k7.i) r0
            android.widget.Button r0 = r0.f33722e
            kotlin.jvm.internal.f0.o(r0, r5)
            r0.setVisibility(r3)
            r7.setHasOptionsMenu(r4)
            goto L_0x011e
        L_0x00c6:
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            com.tplink.design.text.TPTextView r1 = r1.f33724g
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_poe_mount_device_pole_title
            r1.setText(r2)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.POE_WALL_OR_CEILING
            goto L_0x0114
        L_0x00d6:
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            android.widget.TextView r1 = r1.f33723f
            kotlin.jvm.internal.f0.o(r1, r2)
            r2 = 0
            r1.setVisibility(r2)
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            com.tplink.design.text.TPTextView r1 = r1.f33724g
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_poe_mount_device_wall_title
            r1.setText(r2)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.POE_WALL_JUNCTION_BOX
            goto L_0x0114
        L_0x00f5:
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            com.tplink.design.text.TPTextView r1 = r1.f33724g
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_mount_device_wall_title
            r1.setText(r2)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.OUTDOOR_WALL
            goto L_0x0114
        L_0x0105:
            t1.c r1 = r7.N0()
            k7.i r1 = (k7.i) r1
            com.tplink.design.text.TPTextView r1 = r1.f33724g
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_mount_device_pole_title
            r1.setText(r2)
            com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace r1 = com.tplink.apps.data.advanced.more.mountingguide.model.DeviceMountPlace.OUTDOOR_POLE
        L_0x0114:
            android.content.Context r2 = r7.requireContext()
            kotlin.jvm.internal.f0.o(r2, r6)
            r0.i(r1, r2)
        L_0x011e:
            t1.c r0 = r7.N0()
            k7.i r0 = (k7.i) r0
            android.widget.Button r0 = r0.f33722e
            int r1 = com.tplink.apps.design.c.k.common_done
            r0.setText(r1)
            t1.c r0 = r7.N0()
            k7.i r0 = (k7.i) r0
            android.widget.Button r0 = r0.f33722e
            com.tplink.apps.feature.advanced.more.mountingguide.view.a r1 = new com.tplink.apps.feature.advanced.more.mountingguide.view.a
            r1.<init>(r7)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.mountingguide.view.MountDeviceFragment.w1():void");
    }
}
