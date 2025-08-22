package org.koin.android.viewmodel.ext.android;

import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u0;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/u0;", "T", "invoke", "()Landroid/arch/lifecycle/ViewModel;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
public final class FragmentExtKt$sharedViewModel$2 extends Lambda implements a<T> {
    final /* synthetic */ a $from;
    final /* synthetic */ a $parameters;
    final /* synthetic */ up.a $qualifier;
    final /* synthetic */ Fragment $this_sharedViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentExtKt$sharedViewModel$2(Fragment fragment, up.a aVar, a aVar2, a aVar3) {
        super(0);
        this.$this_sharedViewModel = fragment;
        this.$qualifier = aVar;
        this.$from = aVar2;
        this.$parameters = aVar3;
    }

    @NotNull
    public final T invoke() {
        Fragment fragment = this.$this_sharedViewModel;
        up.a aVar = this.$qualifier;
        a aVar2 = this.$from;
        a aVar3 = this.$parameters;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return FragmentExtKt.a(fragment, n0.d(u0.class), aVar, aVar2, aVar3);
    }
}
