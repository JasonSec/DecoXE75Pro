package androidx.multidex;

import android.app.Application;
import android.content.Context;

public class c extends Application {
    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        b.l(this);
    }
}
