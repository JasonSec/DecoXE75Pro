package com.tplink.tpm5.component.more.wan.di.factory;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.m0;
import androidx.lifecycle.u0;
import androidx.savedstate.e;
import com.tplink.apps.feature.internet.multiwan.view.InternetMultiWanProfileActivity;
import com.tplink.apps.feature.iptv.multiwan.view.IPTVMultiWanProfileActivity;
import com.tplink.apps.feature.iptv.wan.view.IPTVWanActivity;
import com.tplink.apps.feature.voip.view.VoIPMultiWanProfileActivity;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wan.repository.TopoIPTVMultiWanRepository;
import com.tplink.tpm5.component.more.wan.repository.TopoInternetMultiWanRepository;
import com.tplink.tpm5.component.more.wan.repository.TopoVoIPMultiWanRepository;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Named;
import u4.a;

public class d extends i {

    /* renamed from: n  reason: collision with root package name */
    private static final Map<String, Class<?>> f70386n;

    /* renamed from: l  reason: collision with root package name */
    private final c f70387l;

    /* renamed from: m  reason: collision with root package name */
    private final String f70388m;

    static {
        HashMap hashMap = new HashMap();
        f70386n = hashMap;
        hashMap.put(InternetMultiWanProfileActivity.class.getName(), TopoInternetMultiWanRepository.class);
        Class<TopoIPTVMultiWanRepository> cls = TopoIPTVMultiWanRepository.class;
        hashMap.put(IPTVMultiWanProfileActivity.class.getName(), cls);
        hashMap.put(IPTVWanActivity.class.getName(), cls);
        hashMap.put(VoIPMultiWanProfileActivity.class.getName(), TopoVoIPMultiWanRepository.class);
    }

    public d(Application application, c cVar, String str, @NonNull e eVar, @Nullable Bundle bundle) {
        super(application, cVar, eVar, bundle);
        this.f70387l = cVar;
        this.f70388m = str;
    }

    @AssistedInject
    public d(@Assisted Fragment fragment, @Named("internetViewModelFactory") c cVar) {
        this(h(g(fragment)), cVar, l(g(fragment)), fragment, fragment.getArguments());
    }

    private static Activity g(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Can't create ViewModelProvider for detached fragment");
    }

    private static Application h(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    private static String l(Activity activity) {
        String name = activity.getClass().getName();
        if (f70386n.containsKey(name)) {
            return name;
        }
        throw new IllegalStateException("Please add your Activity-Repo Pair to Repo Map before you use it.");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ a m(Constructor constructor) {
        try {
            return (a) constructor.newInstance(new Object[]{this.f70387l});
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public <T extends u0> T f(@NonNull String str, @NonNull Class<T> cls, @NonNull m0 m0Var) {
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[]{m0.class, a.class});
            Class cls2 = f70386n.get(this.f70388m);
            return (u0) declaredConstructor.newInstance(new Object[]{m0Var, ja.a.f48363b.a(this.f70387l).h(cls2, new c(this, cls2.getDeclaredConstructor(new Class[]{c.class})))});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            e10.printStackTrace();
            return super.f(str, cls, m0Var);
        }
    }
}
