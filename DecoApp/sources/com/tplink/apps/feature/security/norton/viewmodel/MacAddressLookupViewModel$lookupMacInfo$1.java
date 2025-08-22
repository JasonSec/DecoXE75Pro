package com.tplink.apps.feature.security.norton.viewmodel;

import com.tplink.apps.data.security.norton.model.c;
import com.tplink.apps.data.security.norton.model.d;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/d;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/data/security/norton/model/d;)V"}, k = 3, mv = {1, 7, 1})
final class MacAddressLookupViewModel$lookupMacInfo$1 extends Lambda implements l<d, d1> {
    final /* synthetic */ MacAddressLookupViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacAddressLookupViewModel$lookupMacInfo$1(MacAddressLookupViewModel macAddressLookupViewModel) {
        super(1);
        this.this$0 = macAddressLookupViewModel;
    }

    public final void a(d dVar) {
        String str;
        MacAddressLookupViewModel macAddressLookupViewModel = this.this$0;
        List<c> d10 = dVar.d();
        boolean z10 = false;
        String str2 = null;
        c cVar = d10 != null ? d10.get(0) : null;
        if (cVar == null || (str = cVar.f()) == null) {
            str = "";
        }
        String g10 = cVar != null ? cVar.g() : null;
        String g11 = g10 == null || g10.length() == 0 ? "--" : cVar != null ? cVar.g() : null;
        String h10 = cVar != null ? cVar.h() : null;
        if (h10 == null || h10.length() == 0) {
            z10 = true;
        }
        if (z10) {
            str2 = "--";
        } else if (cVar != null) {
            str2 = cVar.h();
        }
        c cVar2 = new c(str, g11, str2);
        macAddressLookupViewModel.m(cVar2);
        macAddressLookupViewModel.getMacVendorData().n(cVar2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((d) obj);
        return d1.f92397a;
    }
}
