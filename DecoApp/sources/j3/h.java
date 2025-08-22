package j3;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.internal.model.j;
import com.google.mlkit.common.model.a;
import com.google.mlkit.common.model.e;

public final /* synthetic */ class h implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ h f33226a = new h();

    private /* synthetic */ h() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new e.a(a.class, componentContainer.getProvider(j.class));
    }
}
