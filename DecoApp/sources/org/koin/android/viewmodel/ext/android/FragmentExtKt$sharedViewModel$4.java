package org.koin.android.viewmodel.ext.android;

import androidx.fragment.app.Fragment;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/u0;", "T", "invoke", "()Landroid/arch/lifecycle/ViewModel;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class FragmentExtKt$sharedViewModel$4 extends Lambda implements a<T> {
    final /* synthetic */ d $clazz;
    final /* synthetic */ a $from;
    final /* synthetic */ a $parameters;
    final /* synthetic */ up.a $qualifier;
    final /* synthetic */ Fragment $this_sharedViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FragmentExtKt$sharedViewModel$4(Fragment fragment, d dVar, up.a aVar, a aVar2, a aVar3) {
        super(0);
        this.$this_sharedViewModel = fragment;
        this.$clazz = dVar;
        this.$qualifier = aVar;
        this.$from = aVar2;
        this.$parameters = aVar3;
    }

    @NotNull
    public final T invoke() {
        return FragmentExtKt.a(this.$this_sharedViewModel, this.$clazz, this.$qualifier, this.$from, this.$parameters);
    }
}
