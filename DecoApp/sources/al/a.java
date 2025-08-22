package al;

import android.app.Activity;
import dagger.BindsInstance;
import dagger.hilt.DefineComponent;

@DefineComponent.Builder
public interface a {
    yk.a c();

    a d(@BindsInstance Activity activity);
}
