package com.tplink.apps.feature.internet.wan.view;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.internet.wan.viewmodel.InternetProfileSettingViewModel;
import com.tplink.apps.feature.internet.wan.viewmodel.z;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;", "a", "()Lcom/tplink/apps/feature/internet/wan/viewmodel/InternetProfileSettingViewModel;"}, k = 3, mv = {1, 7, 1})
final class InternetProfileMacClientFragment$mViewModel$2 extends Lambda implements a<InternetProfileSettingViewModel> {
    final /* synthetic */ InternetProfileMacClientFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InternetProfileMacClientFragment$mViewModel$2(InternetProfileMacClientFragment internetProfileMacClientFragment) {
        super(0);
        this.this$0 = internetProfileMacClientFragment;
    }

    @NotNull
    /* renamed from: a */
    public final InternetProfileSettingViewModel invoke() {
        Fragment requireParentFragment = this.this$0.requireParentFragment();
        f0.o(requireParentFragment, "requireParentFragment()");
        z D3 = this.this$0.D3();
        Fragment requireParentFragment2 = this.this$0.requireParentFragment();
        f0.o(requireParentFragment2, "requireParentFragment()");
        return (InternetProfileSettingViewModel) new w0((a1) requireParentFragment, (w0.b) D3.a(requireParentFragment2)).a(InternetProfileSettingViewModel.class);
    }
}
