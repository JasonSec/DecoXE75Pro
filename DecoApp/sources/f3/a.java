package f3;

import android.content.Context;
import com.google.android.datatransport.runtime.w;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

public final /* synthetic */ class a implements ComponentFactory {
    public final Object create(ComponentContainer componentContainer) {
        return w.f((Context) componentContainer.get(Context.class));
    }
}
