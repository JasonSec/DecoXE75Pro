package com.tplink.lib.networktoolsbox.common.repository;

import android.content.Context;
import com.google.gson.Gson;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.module.n;
import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.ui.guiding.model.GuideHistory;
import com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u001e\u0010\b\u001a\u00020\u00022\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J\u001e\u0010\t\u001a\u00020\u00022\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u000b\u001a\u00020\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0012\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00060\u00112\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nJ\u001b\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0010R#\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158FX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR'\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR'\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR'\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/Repository;", "Lkotlin/d1;", "clear", "Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/guiding/model/GuideListItem;", "Lkotlin/collections/ArrayList;", "list", "setPlaces", "setConcerns", "Landroid/content/Context;", "context", "getCheckedPlaces", "getCheckedConcerns", "", "saveUserConfig", "(Landroid/content/Context;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/lib/networktoolsbox/common/model/GeneralResponse;", "getGuideHistory", "getGuidingFinish", "setGuidingFinish", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "gson$delegate", "Lkotlin/p;", "getGson", "()Lcom/google/gson/Gson;", "gson", "allHistoryItems", "Ljava/util/ArrayList;", "getAllHistoryItems", "()Ljava/util/ArrayList;", "places", "getPlaces", "concerns", "getConcerns", "<init>", "()V", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuidingRepository implements Repository {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    private static final String ENABLE_LOCATION = "enable_location";
    @NotNull
    private static final String GUIDING_FINISH = "guiding_finish";
    @NotNull
    private final ArrayList<GuideListItem> allHistoryItems = new ArrayList<>();
    @NotNull
    private final ArrayList<GuideListItem> concerns = new ArrayList<>();
    @NotNull
    private final p gson$delegate = r.a(GuidingRepository$gson$2.INSTANCE);
    @NotNull
    private final ArrayList<GuideListItem> places = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository$Companion;", "", "()V", "ENABLE_LOCATION", "", "GUIDING_FINISH", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    public void clear() {
        this.places.clear();
        this.places.clear();
    }

    @NotNull
    public final ArrayList<GuideListItem> getAllHistoryItems() {
        return this.allHistoryItems;
    }

    @NotNull
    public final ArrayList<GuideListItem> getCheckedConcerns(@NotNull Context context) {
        ArrayList result;
        f0.p(context, "context");
        ArrayList<GuideListItem> arrayList = this.places;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList<GuideListItem> arrayList2 = this.allHistoryItems;
            if ((arrayList2 == null || arrayList2.isEmpty()) && (result = getGuideHistory(context).getResult()) != null) {
                this.allHistoryItems.addAll(result);
            }
            ArrayList<GuideListItem> arrayList3 = this.places;
            ArrayList<GuideListItem> arrayList4 = this.allHistoryItems;
            ArrayList arrayList5 = new ArrayList();
            for (T next : arrayList4) {
                if (((GuideListItem) next).getType() == 1) {
                    arrayList5.add(next);
                }
            }
            arrayList3.addAll(arrayList5);
        }
        ArrayList<GuideListItem> arrayList6 = new ArrayList<>();
        Iterator<GuideListItem> it2 = this.concerns.iterator();
        while (it2.hasNext()) {
            GuideListItem next2 = it2.next();
            if (next2.getChecked()) {
                arrayList6.add(next2);
            }
        }
        return arrayList6;
    }

    @NotNull
    public final ArrayList<GuideListItem> getCheckedPlaces(@NotNull Context context) {
        ArrayList result;
        f0.p(context, "context");
        ArrayList<GuideListItem> arrayList = this.places;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList<GuideListItem> arrayList2 = this.allHistoryItems;
            if ((arrayList2 == null || arrayList2.isEmpty()) && (result = getGuideHistory(context).getResult()) != null) {
                this.allHistoryItems.addAll(result);
            }
            ArrayList<GuideListItem> arrayList3 = this.places;
            ArrayList<GuideListItem> arrayList4 = this.allHistoryItems;
            ArrayList arrayList5 = new ArrayList();
            for (T next : arrayList4) {
                if (((GuideListItem) next).getType() == 0) {
                    arrayList5.add(next);
                }
            }
            arrayList3.addAll(arrayList5);
        }
        ArrayList<GuideListItem> arrayList6 = new ArrayList<>();
        Iterator<GuideListItem> it2 = this.places.iterator();
        while (it2.hasNext()) {
            GuideListItem next2 = it2.next();
            if (next2.getChecked()) {
                arrayList6.add(next2);
            }
        }
        return arrayList6;
    }

    @NotNull
    public final ArrayList<GuideListItem> getConcerns() {
        return this.concerns;
    }

    public final Gson getGson() {
        return (Gson) this.gson$delegate.getValue();
    }

    @NotNull
    public final GeneralResponse<ArrayList<GuideListItem>> getGuideHistory(@NotNull Context context) {
        f0.p(context, "context");
        List<StorageRecordMessage> m10 = new n(context).m(new StorageRecordMessage(0L, "Guide", "Guide", "Concerns_places", ""));
        ArrayList arrayList = new ArrayList();
        for (StorageRecordMessage storageRecordMessage : m10) {
            try {
                Iterator<GuideListItem> it2 = ((GuideHistory) getGson().n(storageRecordMessage.record, GuideHistory.class)).getHistory().iterator();
                while (it2.hasNext()) {
                    GuideListItem next = it2.next();
                    if (next != null) {
                        arrayList.add(next);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return new GeneralResponse().getDefaultSuccessResponse(arrayList);
    }

    public final boolean getGuidingFinish(@NotNull Context context) {
        f0.p(context, "context");
        List<StorageRecordMessage> m10 = new n(context).m(new StorageRecordMessage(0L, "Guide", "Guide", GUIDING_FINISH, ""));
        ArrayList arrayList = new ArrayList();
        for (StorageRecordMessage storageRecordMessage : m10) {
            try {
                arrayList.add((Boolean) getGson().n(storageRecordMessage.record, Boolean.TYPE));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        if (arrayList.size() <= 0) {
            return false;
        }
        Object obj = arrayList.get(0);
        f0.o(obj, "{\n            list[0]\n        }");
        return ((Boolean) obj).booleanValue();
    }

    @NotNull
    public final ArrayList<GuideListItem> getPlaces() {
        return this.places;
    }

    @Nullable
    public final Object saveUserConfig(@NotNull Context context, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GuidingRepository$saveUserConfig$2(this, context, (c<? super GuidingRepository$saveUserConfig$2>) null), cVar);
    }

    public final void setConcerns(@NotNull ArrayList<GuideListItem> arrayList) {
        f0.p(arrayList, "list");
        this.concerns.clear();
        this.concerns.addAll(arrayList);
    }

    @Nullable
    public final Object setGuidingFinish(@NotNull Context context, @NotNull c<? super Boolean> cVar) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GuidingRepository$setGuidingFinish$2(context, this, (c<? super GuidingRepository$setGuidingFinish$2>) null), cVar);
    }

    public final void setPlaces(@NotNull ArrayList<GuideListItem> arrayList) {
        f0.p(arrayList, "list");
        this.places.clear();
        this.places.addAll(arrayList);
    }
}
