package com.alibaba.android.arouter.core;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.alibaba.android.arouter.launcher.a;
import com.alibaba.android.arouter.utils.f;
import java.lang.reflect.Field;

@Deprecated
public class c extends Instrumentation {
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        String[] stringArrayExtra;
        Class<?> loadClass = classLoader.loadClass(str);
        Object newInstance = loadClass.newInstance();
        if (a.f() && (stringArrayExtra = intent.getStringArrayExtra(a.f17283b)) != null && stringArrayExtra.length > 0) {
            for (String str2 : stringArrayExtra) {
                Object obj = intent.getExtras().get(f.b(str2));
                if (obj != null) {
                    try {
                        Field declaredField = loadClass.getDeclaredField(f.b(str2));
                        declaredField.setAccessible(true);
                        declaredField.set(newInstance, obj);
                    } catch (Exception e10) {
                        a.f17286e.error("ARouter::", "Inject values for activity error! [" + e10.getMessage() + "]");
                    }
                }
            }
        }
        return (Activity) newInstance;
    }
}
