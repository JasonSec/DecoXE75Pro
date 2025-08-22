package com.tplink.lib.networktoolsbox.ui.speedTest.viewModel;

import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestRecord;
import gm.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import up.a;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u001c\u0010\u0013\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u0011j\b\u0012\u0004\u0012\u00020\u000b`\u00120\u0010R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0011j\b\u0012\u0004\u0012\u00020\u001a`\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001a0\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R2\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u0011j\b\u0012\u0004\u0012\u00020\u000b`\u00120\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010 R$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0011j\b\u0012\u0004\u0012\u00020\u000b`\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR*\u0010#\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\u0011j\b\u0012\u0004\u0012\u00020\u000b`\u00120\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestHistoryViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "handleHistoryList", "", "ssid", "getSSIDRemark", "getKeyBySSID", "", "getSSIDCollectionState", "clearHistory", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestHistoryItem;", "item", "deleteHistoryItem", "getSpeedTestHistory", "clickHistoryItem", "Landroidx/lifecycle/f0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getHistoryItemList", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "storageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "dataBaseRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/DataBaseStorageRepository;", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/model/SpeedTestRecord;", "historyList", "Ljava/util/ArrayList;", "Landroidx/collection/a;", "", "historyMap", "Landroidx/collection/a;", "historyItemListMap", "originalHistoryItemList", "historyItemList", "Landroidx/lifecycle/f0;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestHistoryViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    public static final String SPEED_TEST_HISTORY_TYPE = "speed_test_history";
    @NotNull
    private static final String SSID_COLLECTION_STATE_KEY = "ssid_collection_state_key";
    @NotNull
    private static final String SSID_KEY = "ssid_key";
    /* access modifiers changed from: private */
    @NotNull
    public final DataBaseStorageRepository dataBaseRepo = ((DataBaseStorageRepository) getKoin().y().t(n0.d(DataBaseStorageRepository.class), (a) null, (gm.a<tp.a>) null));
    /* access modifiers changed from: private */
    @NotNull
    public final f0<ArrayList<SpeedTestHistoryItem>> historyItemList = new f0<>();
    @NotNull
    private androidx.collection.a<String, ArrayList<SpeedTestHistoryItem>> historyItemListMap = new androidx.collection.a<>();
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<SpeedTestRecord> historyList = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull
    public androidx.collection.a<Long, SpeedTestRecord> historyMap = new androidx.collection.a<>();
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<SpeedTestHistoryItem> originalHistoryItemList = new ArrayList<>();
    @NotNull
    private final StorageRepository storageRepo = ((StorageRepository) getKoin().y().t(n0.d(StorageRepository.class), (a) null, (gm.a<tp.a>) null));

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestHistoryViewModel$Companion;", "", "()V", "SPEED_TEST_HISTORY_TYPE", "", "SSID_COLLECTION_STATE_KEY", "SSID_KEY", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SpeedTestHistoryViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
    }

    private final String getKeyBySSID(String str) {
        s0 s0Var = s0.f92571a;
        String format = String.format("%s_%s", Arrays.copyOf(new Object[]{SSID_KEY, str}, 2));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return format;
    }

    private final boolean getSSIDCollectionState(String str) {
        s0 s0Var = s0.f92571a;
        String format = String.format("%s_%s", Arrays.copyOf(new Object[]{SSID_COLLECTION_STATE_KEY, str}, 2));
        kotlin.jvm.internal.f0.o(format, "format(format, *args)");
        return this.storageRepo.getSpeedTestSSIDCollectionState(format);
    }

    private final String getSSIDRemark(String str) {
        String speedTestSSIDRemark = this.storageRepo.getSpeedTestSSIDRemark(getKeyBySSID(str));
        return speedTestSSIDRemark == null || speedTestSSIDRemark.length() == 0 ? str : speedTestSSIDRemark;
    }

    /* access modifiers changed from: private */
    public final void handleHistoryList() {
        boolean z10;
        boolean z11;
        androidx.collection.a aVar = new androidx.collection.a();
        for (SpeedTestRecord speedTestRecord : this.historyList) {
            if (aVar.containsKey(speedTestRecord.getSsid())) {
                ArrayList arrayList = (ArrayList) aVar.get(speedTestRecord.getSsid());
                if (arrayList != null) {
                    arrayList.add(speedTestRecord);
                }
            } else {
                aVar.put(speedTestRecord.getSsid(), CollectionsKt__CollectionsKt.s(speedTestRecord));
            }
        }
        ArrayList<ArrayList> arrayList2 = new ArrayList<>();
        Collection<ArrayList> values = aVar.values();
        kotlin.jvm.internal.f0.o(values, "historyItemMap.values");
        for (ArrayList arrayList3 : values) {
            kotlin.jvm.internal.f0.o(arrayList3, "it");
            if (arrayList3.size() > 1) {
                y.n0(arrayList3, new SpeedTestHistoryViewModel$handleHistoryList$lambda$2$$inlined$sortByDescending$1());
            }
            arrayList2.add(arrayList3);
        }
        if (arrayList2.size() > 1) {
            y.n0(arrayList2, new SpeedTestHistoryViewModel$handleHistoryList$$inlined$sortByDescending$1());
        }
        ArrayList<SpeedTestRecord> arrayList4 = new ArrayList<>();
        for (ArrayList addAll : arrayList2) {
            arrayList4.addAll(addAll);
        }
        this.originalHistoryItemList.clear();
        this.historyItemListMap.clear();
        SpeedTestRecord speedTestRecord2 = null;
        for (SpeedTestRecord speedTestRecord3 : arrayList4) {
            if (speedTestRecord2 == null) {
                z10 = false;
                z11 = true;
            } else {
                z11 = !kotlin.jvm.internal.f0.g(speedTestRecord2.getSsid(), speedTestRecord3.getSsid());
                z10 = z11;
            }
            SpeedTestHistoryItem speedTestHistoryItem = new SpeedTestHistoryItem(getDataTimeString(speedTestRecord3.getTimeStamp()), speedTestRecord3.getSsid(), getSSIDRemark(speedTestRecord3.getSsid()), speedTestRecord3.getPing(), speedTestRecord3.getDownload(), speedTestRecord3.getUpload(), z11, z10, getSSIDCollectionState(speedTestRecord3.getSsid()), false, false, false, 3584, (u) null);
            if (this.historyItemListMap.containsKey(speedTestHistoryItem.getSsid())) {
                ArrayList arrayList5 = this.historyItemListMap.get(speedTestHistoryItem.getSsid());
                if (arrayList5 != null) {
                    arrayList5.add(speedTestHistoryItem);
                }
            } else {
                this.historyItemListMap.put(speedTestHistoryItem.getSsid(), CollectionsKt__CollectionsKt.s(speedTestHistoryItem));
            }
            if (!kotlin.jvm.internal.f0.g(speedTestHistoryItem.getSsid(), speedTestRecord2 != null ? speedTestRecord2.getSsid() : null)) {
                this.originalHistoryItemList.add(speedTestHistoryItem);
            }
            speedTestRecord2 = speedTestRecord3;
        }
        this.historyItemList.n(this.originalHistoryItemList);
        Collection<ArrayList<SpeedTestHistoryItem>> values2 = this.historyItemListMap.values();
        kotlin.jvm.internal.f0.o(values2, "historyItemListMap.values");
        for (ArrayList arrayList6 : values2) {
            ((SpeedTestHistoryItem) arrayList6.get(0)).setShowTriangle(arrayList6.size() > 1);
            ((SpeedTestHistoryItem) arrayList6.get(0)).setSingle(arrayList6.size() == 1);
        }
    }

    public final void clearHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new SpeedTestHistoryViewModel$clearHistory$1(this, (c<? super SpeedTestHistoryViewModel$clearHistory$1>) null), (l) null, 2, (Object) null);
    }

    public final void clickHistoryItem(@NotNull SpeedTestHistoryItem speedTestHistoryItem) {
        kotlin.jvm.internal.f0.p(speedTestHistoryItem, "item");
        int indexOf = this.originalHistoryItemList.indexOf(speedTestHistoryItem);
        ArrayList arrayList = this.historyItemListMap.get(speedTestHistoryItem.getSsid());
        if (speedTestHistoryItem.isExpand()) {
            while (indexOf >= 0 && kotlin.jvm.internal.f0.g(this.originalHistoryItemList.get(indexOf).getSsid(), speedTestHistoryItem.getSsid())) {
                this.originalHistoryItemList.remove(indexOf);
                indexOf--;
            }
            kotlin.jvm.internal.f0.m(arrayList);
            Object obj = arrayList.get(0);
            kotlin.jvm.internal.f0.o(obj, "itemList!![0]");
            SpeedTestHistoryItem speedTestHistoryItem2 = (SpeedTestHistoryItem) obj;
            speedTestHistoryItem2.setShowTriangle(true);
            speedTestHistoryItem2.setExpand(false);
            this.originalHistoryItemList.add(indexOf + 1, speedTestHistoryItem2);
        } else {
            this.originalHistoryItemList.remove(speedTestHistoryItem);
            speedTestHistoryItem.setShowTriangle(false);
            if (arrayList != null) {
                Object obj2 = arrayList.get(arrayList.size() - 1);
                kotlin.jvm.internal.f0.o(obj2, "it[it.size - 1]");
                SpeedTestHistoryItem speedTestHistoryItem3 = (SpeedTestHistoryItem) obj2;
                speedTestHistoryItem3.setShowTriangle(true);
                speedTestHistoryItem3.setExpand(true);
                this.originalHistoryItemList.addAll(indexOf, arrayList);
            } else {
                return;
            }
        }
        this.historyItemList.n(this.originalHistoryItemList);
    }

    public final void deleteHistoryItem(@NotNull SpeedTestHistoryItem speedTestHistoryItem) {
        kotlin.jvm.internal.f0.p(speedTestHistoryItem, "item");
        CoroutineLaunchExtensionKt.m(v0.a(this), new SpeedTestHistoryViewModel$deleteHistoryItem$1(this, speedTestHistoryItem, (c<? super SpeedTestHistoryViewModel$deleteHistoryItem$1>) null), (l) null, 2, (Object) null);
    }

    @NotNull
    public final f0<ArrayList<SpeedTestHistoryItem>> getHistoryItemList() {
        return this.historyItemList;
    }

    public final void getSpeedTestHistory() {
        CoroutineLaunchExtensionKt.m(v0.a(this), new SpeedTestHistoryViewModel$getSpeedTestHistory$1(this, (c<? super SpeedTestHistoryViewModel$getSpeedTestHistory$1>) null), (l) null, 2, (Object) null);
    }
}
