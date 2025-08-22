package j3;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.e;
import com.google.mlkit.common.sdkinternal.k;

public final /* synthetic */ class d implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ d f33222a = new d();

    private /* synthetic */ d() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new e(componentContainer.getProvider(k.class));
    }
}
