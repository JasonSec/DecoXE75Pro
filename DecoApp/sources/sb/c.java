package sb;

import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import com.tplink.design.debounce.AnnotationMethodProxy;
import com.tplink.design.debounce.ClickDeBounce;
import com.tplink.design.debounce.InterfaceMethodProxy;

public class c {

    /* renamed from: b  reason: collision with root package name */
    private static final long f51914b = 250;

    /* renamed from: a  reason: collision with root package name */
    private final a f51915a = new a();

    @AnnotationMethodProxy(type = ClickDeBounce.class)
    public boolean a(d dVar) {
        boolean b10 = this.f51915a.b(dVar.f51916a, dVar.f51917b, (View) dVar.f51918c[0], 250);
        Log.d("ClickMethodProxy", "onClickDeBounceAnnotationProxy=>[isBounce:" + b10 + ",checkTime:" + 250 + "]");
        return b10;
    }

    @InterfaceMethodProxy(methodName = "onClick", ownerType = View.OnClickListener.class, parameterTypes = {View.class}, returnType = void.class)
    public boolean b(d dVar) {
        Object obj = dVar.f51918c[0];
        if (obj instanceof CheckBox) {
            return false;
        }
        boolean b10 = this.f51915a.b(dVar.f51916a, dVar.f51917b, (View) obj, 250);
        Log.d("ClickMethodProxy", "onClickProxy=>[isBounce:" + b10 + ",checkTime:" + 250 + "]");
        return b10;
    }
}
