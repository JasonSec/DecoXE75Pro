package com.tplink.apps.feature.security.norton.view;

import androidx.lifecycle.w0;
import com.tplink.apps.feature.security.norton.viewmodel.MacAddressLookupViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/MacAddressLookupViewModel;", "a", "()Lcom/tplink/apps/feature/security/norton/viewmodel/MacAddressLookupViewModel;"}, k = 3, mv = {1, 7, 1})
final class MacAddressLookupActivity$viewModel$2 extends Lambda implements a<MacAddressLookupViewModel> {
    final /* synthetic */ MacAddressLookupActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacAddressLookupActivity$viewModel$2(MacAddressLookupActivity macAddressLookupActivity) {
        super(0);
        this.this$0 = macAddressLookupActivity;
    }

    @NotNull
    /* renamed from: a */
    public final MacAddressLookupViewModel invoke() {
        return (MacAddressLookupViewModel) new w0(this.this$0).a(MacAddressLookupViewModel.class);
    }
}
