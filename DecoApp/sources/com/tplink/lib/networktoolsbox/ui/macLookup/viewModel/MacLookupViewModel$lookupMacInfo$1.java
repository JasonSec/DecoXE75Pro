package com.tplink.lib.networktoolsbox.ui.macLookup.viewModel;

import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.cloud.bean.tool.result.LookupMacVendorResult;
import ec.a;
import gm.p;
import io.reactivex.z;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.rx2.RxAwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.macLookup.viewModel.MacLookupViewModel$lookupMacInfo$1", f = "MacLookupViewModel.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
final class MacLookupViewModel$lookupMacInfo$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ String $mac;
    int label;
    final /* synthetic */ MacLookupViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupViewModel$lookupMacInfo$1(MacLookupViewModel macLookupViewModel, String str, c<? super MacLookupViewModel$lookupMacInfo$1> cVar) {
        super(2, cVar);
        this.this$0 = macLookupViewModel;
        this.$mac = str;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MacLookupViewModel$lookupMacInfo$1(this.this$0, this.$mac, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((MacLookupViewModel$lookupMacInfo$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        long j10;
        Object h10 = b.h();
        int i10 = this.label;
        boolean z10 = true;
        if (i10 == 0) {
            d0.n(obj);
            this.this$0.loading();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.$mac);
            z<CloudResult<LookupMacVendorResult>> lookupMacVendorCloud = this.this$0.cloudRepo.lookupMacVendorCloud(arrayList);
            this.label = 1;
            obj = RxAwaitKt.awaitSingle(lookupMacVendorCloud, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LookupMacVendorResult lookupMacVendorResult = (LookupMacVendorResult) ((CloudResult) obj).getResult();
        if (lookupMacVendorResult != null) {
            MacLookupViewModel macLookupViewModel = this.this$0;
            MacVendorBean macVendorBean = lookupMacVendorResult.getVendors().get(0);
            String oui = macVendorBean.getOui();
            f0.o(oui, "macVendor.oui");
            String vendor = macVendorBean.getVendor();
            String str = "--";
            String vendor2 = vendor == null || vendor.length() == 0 ? str : macVendorBean.getVendor();
            f0.o(vendor2, "if (macVendor.vendor.isN…ult else macVendor.vendor");
            String vendorAddress = macVendorBean.getVendorAddress();
            if (!(vendorAddress == null || vendorAddress.length() == 0)) {
                str = macVendorBean.getVendorAddress();
            }
            f0.o(str, "if (macVendor.vendorAddr…e macVendor.vendorAddress");
            macLookupViewModel.setLookupResult(oui, vendor2, str);
            f0.o(macVendorBean, "macVendor");
            macLookupViewModel.saveLookupHistory(macVendorBean);
            String vendor3 = macVendorBean.getVendor();
            if (vendor3 == null || vendor3.length() == 0) {
                String vendorAddress2 = macVendorBean.getVendorAddress();
                if (!(vendorAddress2 == null || vendorAddress2.length() == 0)) {
                    z10 = false;
                }
                if (z10) {
                    j10 = 0;
                    sk.c.k().w(a.b.f66005k, "ActionLookup", "lookupResult", kotlin.coroutines.jvm.internal.a.g(j10));
                }
            }
            j10 = 1;
            sk.c.k().w(a.b.f66005k, "ActionLookup", "lookupResult", kotlin.coroutines.jvm.internal.a.g(j10));
        }
        this.this$0.stopLoading();
        return d1.f92397a;
    }
}
