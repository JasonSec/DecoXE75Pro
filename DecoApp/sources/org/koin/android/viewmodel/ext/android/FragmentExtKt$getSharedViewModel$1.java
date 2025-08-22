package org.koin.android.viewmodel.ext.android;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import gm.a;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Landroidx/lifecycle/a1;", "invoke", "()Landroidx/lifecycle/a1;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
public final class FragmentExtKt$getSharedViewModel$1 extends Lambda implements a<a1> {
    final /* synthetic */ Fragment $this_getSharedViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentExtKt$getSharedViewModel$1(Fragment fragment) {
        super(0);
        this.$this_getSharedViewModel = fragment;
    }

    @NotNull
    public final a1 invoke() {
        FragmentActivity activity = this.$this_getSharedViewModel.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.arch.lifecycle.ViewModelStoreOwner");
    }
}
