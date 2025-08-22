package com.lzf.easyfloat.permission;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.lzf.easyfloat.interfaces.h;
import com.lzf.easyfloat.utils.e;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u0010"}, d2 = {"Lcom/lzf/easyfloat/permission/a;", "Landroid/app/Fragment;", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/d1;", "onActivityCreated", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "<init>", "()V", "c", "a", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class a extends Fragment {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static h f27670b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0281a f27671c = new C0281a((u) null);

    /* renamed from: a  reason: collision with root package name */
    private HashMap f27672a;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/lzf/easyfloat/permission/a$a;", "", "Landroid/app/Activity;", "activity", "Lcom/lzf/easyfloat/interfaces/h;", "onPermissionResult", "Lkotlin/d1;", "a", "Lcom/lzf/easyfloat/interfaces/h;", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.lzf.easyfloat.permission.a$a  reason: collision with other inner class name */
    public static final class C0281a {
        private C0281a() {
        }

        public /* synthetic */ C0281a(u uVar) {
            this();
        }

        public final void a(@NotNull Activity activity, @NotNull h hVar) {
            f0.q(activity, "activity");
            f0.q(hVar, "onPermissionResult");
            a.f27670b = hVar;
            activity.getFragmentManager().beginTransaction().add(new a(), activity.getLocalClassName()).commitAllowingStateLoss();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f27673a;

        b(a aVar) {
            this.f27673a = aVar;
        }

        public final void run() {
            Activity activity = this.f27673a.getActivity();
            if (activity != null) {
                boolean a10 = b.a(activity);
                e eVar = e.f27686c;
                eVar.e("PermissionFragment onActivityResult: " + a10);
                h c10 = a.f27670b;
                if (c10 != null) {
                    c10.a(a10);
                }
                this.f27673a.getFragmentManager().beginTransaction().remove(this.f27673a).commitAllowingStateLoss();
            }
        }
    }

    public void a() {
        HashMap hashMap = this.f27672a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View b(int i10) {
        if (this.f27672a == null) {
            this.f27672a = new HashMap();
        }
        View view = (View) this.f27672a.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i10);
        this.f27672a.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        b.f27676c.k(this);
        e.f27686c.e("PermissionFragment：requestPermission");
    }

    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        if (i10 == 199) {
            new Handler(Looper.getMainLooper()).postDelayed(new b(this), 500);
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }
}
