package j3;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.model.d;

public final /* synthetic */ class a implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ a f33219a = new a();

    private /* synthetic */ a() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new d((j) componentContainer.get(j.class));
    }
}
