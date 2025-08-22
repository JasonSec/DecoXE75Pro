package com.tplink.tpm5.component.more.scaffold.viewmodel;

import android.app.Application;
import androidx.appsearch.app.g;
import androidx.appsearch.app.q;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.google.android.gms.actions.SearchIntents;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent;
import com.tplink.tpm5.component.more.scaffold.bean.a;
import com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager;
import com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\b\u00106\u001a\u0004\u0018\u000105\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b7\u00108J\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0014J\u0010\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0014\u001a\u00020\u0004R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R&\u00100\u001a\u0012\u0012\u0004\u0012\u00020\f0,j\b\u0012\u0004\u0012\u00020\f`-8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00069"}, d2 = {"Lcom/tplink/tpm5/component/more/scaffold/viewmodel/SearchModuleViewModel;", "Lcom/tplink/tpm5/component/core/h;", "", "query", "Lkotlin/d1;", "o", "q", "", "Landroidx/appsearch/app/q;", "latestSearchResults", "", "Lcom/tplink/tpm5/component/more/scaffold/bean/MoreFunctionComponent;", "Lcom/tplink/tpm5/component/more/scaffold/repository/bo/SearchModule;", "l", "searchResults", "s", "onCleared", "module", "r", "k", "n", "Lkotlinx/coroutines/CoroutineDispatcher;", "e", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Landroidx/lifecycle/f0;", "Lcom/tplink/tpm5/component/more/scaffold/bean/a;", "f", "Landroidx/lifecycle/f0;", "_searchLiveData", "Landroidx/lifecycle/LiveData;", "g", "Landroidx/lifecycle/LiveData;", "m", "()Landroidx/lifecycle/LiveData;", "searchData", "Lcom/tplink/tpm5/component/more/scaffold/repository/AppSearchManager;", "h", "Lcom/tplink/tpm5/component/more/scaffold/repository/AppSearchManager;", "appSearchManager", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "i", "Lcom/tplink/libtpnetwork/persistence/datastore/AppDataStoreDAO;", "mAppDataStoreDAO", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "moduleList", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "Lcom/tplink/libtpnetwork/mesh/context/c;", "meshNetworkContext", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;Lcom/tplink/libtpnetwork/mesh/context/c;Lkotlinx/coroutines/CoroutineDispatcher;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class SearchModuleViewModel extends h {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final CoroutineDispatcher f64815e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<a> f64816f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LiveData<a> f64817g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final AppSearchManager f64818h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private AppDataStoreDAO f64819i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public ArrayList<SearchModule> f64820j;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchModuleViewModel(@NotNull Application application, @NotNull m0 m0Var, @Nullable c cVar) {
        this(application, m0Var, cVar, (CoroutineDispatcher) null, 8, (u) null);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchModuleViewModel(@NotNull Application application, @NotNull m0 m0Var, @Nullable c cVar, @NotNull CoroutineDispatcher coroutineDispatcher) {
        super(application, m0Var, cVar);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        kotlin.jvm.internal.f0.p(coroutineDispatcher, "dispatcher");
        this.f64815e = coroutineDispatcher;
        f0<a> f0Var = new f0<>();
        this.f64816f = f0Var;
        this.f64817g = f0Var;
        Application application2 = getApplication();
        kotlin.jvm.internal.f0.o(application2, "getApplication()");
        this.f64818h = new AppSearchManager(application2, v0.a(this));
        n();
        q();
        AppDataStoreDAO A = AppDataStoreDAO.A();
        kotlin.jvm.internal.f0.o(A, "getInstance()");
        this.f64819i = A;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SearchModuleViewModel(Application application, m0 m0Var, c cVar, CoroutineDispatcher coroutineDispatcher, int i10, u uVar) {
        this(application, m0Var, cVar, (i10 & 8) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* access modifiers changed from: private */
    public final Map<MoreFunctionComponent, SearchModule> l(List<q> list) {
        Class cls;
        List<q> arrayList = new ArrayList<>();
        MoreFunctionComponent[] values = MoreFunctionComponent.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(values.length), 16));
        for (MoreFunctionComponent moreFunctionComponent : values) {
            linkedHashMap.put(moreFunctionComponent.getId(), moreFunctionComponent);
        }
        Iterator it2 = list.iterator();
        while (true) {
            cls = SearchModule.class;
            if (!it2.hasNext()) {
                break;
            }
            q qVar = (q) it2.next();
            try {
                g d10 = qVar.d();
                kotlin.jvm.internal.f0.o(d10, "it.genericDocument");
                Object D = d10.D(cls);
                kotlin.jvm.internal.f0.o(D, "module.toDocumentClass(SearchModule::class.java)");
                SearchModule searchModule = (SearchModule) D;
                MoreFunctionComponent moreFunctionComponent2 = (MoreFunctionComponent) linkedHashMap.get(searchModule.getModule());
                if (searchModule.isClick() && moreFunctionComponent2 != null && moreFunctionComponent2.isSearchSupport(this.f60585c)) {
                    arrayList.add(qVar);
                }
            } catch (AppSearchException e10) {
                td.a.f(e10.toString());
            }
        }
        if (arrayList.size() > 3) {
            arrayList = arrayList.subList(0, 3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (q d11 : arrayList) {
            try {
                g d12 = d11.d();
                kotlin.jvm.internal.f0.o(d12, "it.genericDocument");
                Object D2 = d12.D(cls);
                kotlin.jvm.internal.f0.o(D2, "module.toDocumentClass(SearchModule::class.java)");
                SearchModule searchModule2 = (SearchModule) D2;
                MoreFunctionComponent moreFunctionComponent3 = (MoreFunctionComponent) linkedHashMap.get(searchModule2.getModule());
                if (moreFunctionComponent3 != null) {
                    linkedHashMap2.put(moreFunctionComponent3, searchModule2);
                }
            } catch (AppSearchException e11) {
                td.a.f(e11.toString());
            }
        }
        return linkedHashMap2;
    }

    private final void o(String str) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(v0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchModuleViewModel$queryItems$1(this, str, (kotlin.coroutines.c<? super SearchModuleViewModel$queryItems$1>) null), 3, (Object) null);
    }

    static /* synthetic */ void p(SearchModuleViewModel searchModuleViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        searchModuleViewModel.o(str);
    }

    private final void q() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(v0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchModuleViewModel$queryItemsLatestUsed$1(this, (kotlin.coroutines.c<? super SearchModuleViewModel$queryItemsLatestUsed$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final Map<MoreFunctionComponent, SearchModule> s(List<q> list) {
        HashMap hashMap = new HashMap();
        MoreFunctionComponent[] values = MoreFunctionComponent.values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(values.length), 16));
        for (MoreFunctionComponent moreFunctionComponent : values) {
            linkedHashMap.put(moreFunctionComponent.getId(), moreFunctionComponent);
        }
        HashMap hashMap2 = new HashMap();
        for (q d10 : list) {
            try {
                g d11 = d10.d();
                kotlin.jvm.internal.f0.o(d11, "it.genericDocument");
                Object D = d11.D(SearchModule.class);
                kotlin.jvm.internal.f0.o(D, "module.toDocumentClass(SearchModule::class.java)");
                SearchModule searchModule = (SearchModule) D;
                MoreFunctionComponent moreFunctionComponent2 = (MoreFunctionComponent) linkedHashMap.get(searchModule.getModule());
                if (moreFunctionComponent2 != null) {
                    hashMap2.put(moreFunctionComponent2, searchModule);
                }
                while (moreFunctionComponent2 != null) {
                    hashMap.put(moreFunctionComponent2, searchModule);
                    moreFunctionComponent2 = moreFunctionComponent2.getParentComponent();
                    if (moreFunctionComponent2 != null) {
                        String namespace = searchModule.getNamespace();
                        MoreFunctionComponent parentComponent = moreFunctionComponent2.getParentComponent();
                        String id2 = parentComponent != null ? parentComponent.getId() : null;
                        String id3 = moreFunctionComponent2.getId();
                        kotlin.jvm.internal.f0.o(id3, "component.id");
                        int ordinal = moreFunctionComponent2.ordinal();
                        String string = getApplication().getString(moreFunctionComponent2.getDescriptionResource());
                        kotlin.jvm.internal.f0.o(string, "getApplication<Applicati…nent.descriptionResource)");
                        searchModule = new SearchModule(namespace, id2, id3, ordinal, string, searchModule.isClick());
                    }
                }
            } catch (AppSearchException e10) {
                td.a.f(e10.toString());
            }
        }
        HashSet hashSet = new HashSet();
        Set<MoreFunctionComponent> keySet = hashMap.keySet();
        kotlin.jvm.internal.f0.o(keySet, "searchModelMap.keys");
        for (MoreFunctionComponent moreFunctionComponent3 : keySet) {
            if (moreFunctionComponent3.getParentComponent() != null && hashMap.keySet().contains(moreFunctionComponent3.getParentComponent().getParentComponent()) && !hashMap2.keySet().contains(moreFunctionComponent3.getParentComponent())) {
                hashSet.add(moreFunctionComponent3.getParentComponent());
            }
        }
        HashSet hashSet2 = new HashSet();
        Iterator it2 = hashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (!((MoreFunctionComponent) entry.getKey()).isSearchSupport(this.f60585c)) {
                if (!hashMap2.keySet().contains(((MoreFunctionComponent) entry.getKey()).getParentComponent())) {
                    hashSet2.add(((MoreFunctionComponent) entry.getKey()).getParentComponent());
                }
                it2.remove();
            }
        }
        Set<MoreFunctionComponent> keySet2 = hashMap.keySet();
        kotlin.jvm.internal.f0.o(keySet2, "searchModelMap.keys");
        for (MoreFunctionComponent moreFunctionComponent4 : keySet2) {
            if (moreFunctionComponent4.getParentComponent() != null && hashSet2.contains(moreFunctionComponent4.getParentComponent())) {
                hashSet2.remove(moreFunctionComponent4.getParentComponent());
            }
        }
        HashSet hashSet3 = new HashSet();
        Iterator it3 = hashMap.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            if (hashSet2.contains(entry2.getKey())) {
                if (!hashMap2.keySet().contains(((MoreFunctionComponent) entry2.getKey()).getParentComponent())) {
                    hashSet3.add(((MoreFunctionComponent) entry2.getKey()).getParentComponent());
                }
                it3.remove();
            }
        }
        Set<MoreFunctionComponent> keySet3 = hashMap.keySet();
        kotlin.jvm.internal.f0.o(keySet3, "searchModelMap.keys");
        for (MoreFunctionComponent moreFunctionComponent5 : keySet3) {
            if (moreFunctionComponent5.getParentComponent() != null && hashSet3.contains(moreFunctionComponent5.getParentComponent())) {
                hashSet3.remove(moreFunctionComponent5.getParentComponent());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry3 : hashMap.entrySet()) {
            if (!hashSet.contains(entry3.getKey()) && !hashSet3.contains(entry3.getKey())) {
                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
            }
        }
        return t0.q(linkedHashMap2);
    }

    public final void k(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, SearchIntents.EXTRA_QUERY);
        boolean z10 = true;
        int length = str.length() - 1;
        int i10 = 0;
        boolean z11 = false;
        while (i10 <= length) {
            boolean z12 = kotlin.jvm.internal.f0.t(str.charAt(!z11 ? i10 : length), 32) <= 0;
            if (!z11) {
                if (!z12) {
                    z11 = true;
                } else {
                    i10++;
                }
            } else if (!z12) {
                break;
            } else {
                length--;
            }
        }
        if (str.subSequence(i10, length + 1).toString().length() != 0) {
            z10 = false;
        }
        if (z10) {
            q();
        } else {
            o(str);
        }
    }

    @NotNull
    public final LiveData<a> m() {
        return this.f64817g;
    }

    public final void n() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(v0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchModuleViewModel$loadSearchModules$1(this, (kotlin.coroutines.c<? super SearchModuleViewModel$loadSearchModules$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        Job unused = BuildersKt__Builders_commonKt.launch$default(v0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchModuleViewModel$onCleared$1(this, (kotlin.coroutines.c<? super SearchModuleViewModel$onCleared$1>) null), 3, (Object) null);
    }

    public final void r(@Nullable SearchModule searchModule) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(v0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SearchModuleViewModel$reportUsage$1(this, searchModule, (kotlin.coroutines.c<? super SearchModuleViewModel$reportUsage$1>) null), 3, (Object) null);
    }
}
