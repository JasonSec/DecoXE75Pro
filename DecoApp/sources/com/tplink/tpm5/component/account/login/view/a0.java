package com.tplink.tpm5.component.account.login.view;

import com.tplink.tpm5.component.account.login.bean.RegionCode;
import java.text.Collator;
import java.util.Comparator;

public final /* synthetic */ class a0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AccountRegionChooseFragment f58589a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Collator f58590b;

    public /* synthetic */ a0(AccountRegionChooseFragment accountRegionChooseFragment, Collator collator) {
        this.f58589a = accountRegionChooseFragment;
        this.f58590b = collator;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f58589a.D3(this.f58590b, (RegionCode) obj, (RegionCode) obj2);
    }
}
