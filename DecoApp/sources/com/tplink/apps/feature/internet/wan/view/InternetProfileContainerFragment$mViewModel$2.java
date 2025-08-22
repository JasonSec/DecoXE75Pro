package com.tplink.apps.feature.internet.wan.view;

import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "a", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;"}, k = 3, mv = {1, 7, 1})
final class InternetProfileContainerFragment$mViewModel$2 extends Lambda implements a<InternetProfileSettingViewModel> {
    final /* synthetic */ InternetProfileContainerFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InternetProfileContainerFragment$mViewModel$2(InternetProfileContainerFragment internetProfileContainerFragment) {
        super(0);
        this.this$0 = internetProfileContainerFragment;
    }

    @NotNull
    /* renamed from: a */
    public final InternetProfileSettingViewModel invoke() {
        InternetProfileContainerFragment internetProfileContainerFragment = this.this$0;
        return (InternetProfileSettingViewModel) new w0((a1) internetProfileContainerFragment, (w0.b) internetProfileContainerFragment.J3().a(this.this$0)).a(InternetProfileSettingViewModel.class);
    }
}
