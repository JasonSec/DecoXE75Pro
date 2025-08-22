package com.tplink.base.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.tplink.base.entity.storage.StorageCommandMessage;
import com.tplink.base.entity.storage.StorageImageMessage;
import com.tplink.base.entity.storage.StorageRecordMessage;
import com.tplink.base.entity.storage.database.CustomCommandEntity;
import com.tplink.base.entity.storage.database.CustomCommandEntityDao;
import com.tplink.base.entity.storage.database.DaoMaster;
import com.tplink.base.entity.storage.database.DrawEntity;
import com.tplink.base.entity.storage.database.DrawEntityDao;
import com.tplink.base.entity.storage.database.ImageCacheEntity;
import com.tplink.base.entity.storage.database.ImageCacheEntityDao;
import com.tplink.base.entity.storage.database.PointEntity;
import com.tplink.base.entity.storage.database.PointEntityDao;
import com.tplink.base.entity.storage.database.RecordEntity;
import com.tplink.base.entity.storage.database.RecordEntityDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import org.greenrobot.greendao.query.k;
import org.greenrobot.greendao.query.m;

public class f {

    /* renamed from: a  reason: collision with root package name */
    private static DaoMaster.DevOpenHelper f45343a;

    private static ImageCacheEntityDao A(Context context) {
        return new DaoMaster(M(context)).newSession().getImageCacheEntityDao();
    }

    private static PointEntityDao B(Context context) {
        return new DaoMaster(M(context)).newSession().getPointEntityDao();
    }

    static List<PointEntity> C(Context context, Long l10) {
        List<PointEntity> n10 = B(context).queryBuilder().M(PointEntityDao.Properties.DrawId.b(l10), new m[0]).e().n();
        Collections.sort(n10, new e());
        return n10;
    }

    private static SQLiteDatabase D(Context context) {
        return x(context).getReadableDatabase();
    }

    private static long E() {
        return new Date().getTime();
    }

    private static RecordEntity F(Context context, Long l10) {
        return (RecordEntity) H(context).queryBuilder().M(RecordEntityDao.Properties.Id.b(l10), new m[0]).e().u();
    }

    static List<StorageRecordMessage> G(Context context, String str, String str2, String str3) {
        k queryBuilder = H(context).queryBuilder();
        List<RecordEntity> n10 = queryBuilder.M(queryBuilder.b(RecordEntityDao.Properties.ModuleName.b(str), RecordEntityDao.Properties.ToolName.b(str2), RecordEntityDao.Properties.RecordType.b(str3)), new m[0]).e().n();
        Collections.sort(n10, new d());
        ArrayList arrayList = new ArrayList();
        for (RecordEntity recordEntity : n10) {
            arrayList.add(new StorageRecordMessage(recordEntity.getId(), recordEntity.getModuleName(), recordEntity.getToolName(), recordEntity.getRecordType(), recordEntity.getRecord()));
        }
        return arrayList;
    }

    private static RecordEntityDao H(Context context) {
        return new DaoMaster(M(context)).newSession().getRecordEntityDao();
    }

    static DrawEntity I(Context context, Long l10) {
        return (DrawEntity) y(context).queryBuilder().M(DrawEntityDao.Properties.Id.b(l10), new m[0]).e().u();
    }

    private static List<DrawEntity> J(Context context, List<DrawEntity> list) {
        if (list != null && !list.isEmpty()) {
            for (DrawEntity next : list) {
                List<PointEntity> C = C(context, next.getId());
                if (!C.isEmpty()) {
                    next.setLastTestTime(C.get(0).getId());
                }
            }
            Collections.sort(list, new c());
        }
        return list;
    }

    static String K(Context context, String str) {
        ImageCacheEntity imageCacheEntity = (ImageCacheEntity) A(context).queryBuilder().M(ImageCacheEntityDao.Properties.Url.b(str), new m[0]).e().u();
        if (imageCacheEntity == null) {
            return null;
        }
        Log.e("Path", imageCacheEntity.getPath());
        return imageCacheEntity.getPath();
    }

    static String L(Context context, Long l10) {
        return F(context, l10).getRecord();
    }

    private static SQLiteDatabase M(Context context) {
        return x(context).getWritableDatabase();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int N(PointEntity pointEntity, PointEntity pointEntity2) {
        if (pointEntity.getId().longValue() > pointEntity2.getId().longValue()) {
            return -1;
        }
        return pointEntity.getId().longValue() < pointEntity2.getId().longValue() ? 1 : 0;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int O(RecordEntity recordEntity, RecordEntity recordEntity2) {
        if (recordEntity.getId().longValue() > recordEntity2.getId().longValue()) {
            return -1;
        }
        return recordEntity.getId().longValue() < recordEntity2.getId().longValue() ? 1 : 0;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int P(DrawEntity drawEntity, DrawEntity drawEntity2) {
        if (drawEntity.getLastTestTime().longValue() > drawEntity2.getLastTestTime().longValue()) {
            return -1;
        }
        return drawEntity.getLastTestTime().longValue() < drawEntity2.getLastTestTime().longValue() ? 1 : 0;
    }

    static void Q(Context context, String str, String str2) {
        Long valueOf = Long.valueOf(E());
        ImageCacheEntityDao A = A(context);
        List<ImageCacheEntity> n10 = A.queryBuilder().M(ImageCacheEntityDao.Properties.Url.b(str), new m[0]).e().n();
        if (!n10.isEmpty()) {
            for (ImageCacheEntity delete : n10) {
                A.delete(delete);
            }
        }
        A.insertOrReplace(new ImageCacheEntity(valueOf, str, str2));
    }

    static void R(Context context, String str, String str2, String str3, String str4) {
        Long valueOf = Long.valueOf(E());
        RecordEntityDao H = H(context);
        if (Objects.equals(str3, cb.f.f35657l)) {
            H.queryBuilder().M(RecordEntityDao.Properties.Record.b(str4), new m[0]).h().g();
            List<StorageRecordMessage> G = G(context, str, str2, cb.f.f35657l);
            if (G.size() >= 10) {
                m(context, G.get(G.size() - 1).f45012id);
            }
        }
        H.insertOrReplace(new RecordEntity(valueOf, str, str2, str3, str4));
    }

    static void S(Context context, Long l10, String str) {
        DrawEntityDao y10 = y(context);
        DrawEntity drawEntity = (DrawEntity) y10.queryBuilder().M(DrawEntityDao.Properties.Id.b(l10), new m[0]).e().u();
        drawEntity.setDescription(str);
        y10.update(drawEntity);
    }

    static void T(Context context, Long l10, String str) {
        DrawEntityDao y10 = y(context);
        DrawEntity I = I(context, l10);
        I.setDrawName(str);
        y10.update(I);
    }

    static void U(Context context, Long l10, String str) {
        DrawEntityDao y10 = y(context);
        DrawEntity I = I(context, l10);
        I.setShotView(str);
        y10.update(I);
    }

    static void V(Context context, Long l10, String str) {
        PointEntityDao B = B(context);
        PointEntity pointEntity = (PointEntity) B.queryBuilder().M(PointEntityDao.Properties.Id.b(l10), new m[0]).e().u();
        pointEntity.setName(str);
        B.update(pointEntity);
    }

    static void W(Context context, Long l10, Float f10, Float f11) {
        PointEntityDao B = B(context);
        PointEntity pointEntity = (PointEntity) B.queryBuilder().M(PointEntityDao.Properties.Id.b(l10), new m[0]).e().u();
        pointEntity.setPosX(f10);
        pointEntity.setPosY(f11);
        B.update(pointEntity);
    }

    static void X(Context context, Long l10, String str) {
        PointEntityDao B = B(context);
        PointEntity pointEntity = (PointEntity) B.queryBuilder().M(PointEntityDao.Properties.Id.b(l10), new m[0]).e().u();
        pointEntity.setTestRecord(str);
        B.update(pointEntity);
    }

    static void Y(Context context, Long l10, String str) {
        RecordEntityDao H = H(context);
        RecordEntity F = F(context, l10);
        F.setRecord(str);
        H.update(F);
    }

    static boolean d(Context context, String str, String str2) {
        Long valueOf = Long.valueOf(E());
        CustomCommandEntityDao w10 = w(context);
        CustomCommandEntity customCommandEntity = new CustomCommandEntity(valueOf, str, str2);
        if (((CustomCommandEntity) w10.queryBuilder().M(CustomCommandEntityDao.Properties.CmdName.b(str), new m[0]).e().u()) != null) {
            return false;
        }
        w10.insertOrReplace(customCommandEntity);
        return true;
    }

    static void e(Context context, String str, String str2, String str3, Long l10) {
        y(context).insertOrReplace(new DrawEntity(Long.valueOf(E()), str, str2, (String) null, str3, 0L, l10));
    }

    static Long f(Context context, Long l10, Integer num, String str, String str2, Float f10, Float f11) {
        Long valueOf = Long.valueOf(E());
        B(context).insertOrReplaceInTx((T[]) new PointEntity[]{new PointEntity(valueOf, l10, num, f10, f11, str2, str, (String) null)});
        return valueOf;
    }

    static void g(Context context) {
        y(context).deleteAll();
    }

    static void h(Context context) {
        B(context).deleteAll();
    }

    static void i(Context context, Long l10) {
        w(context).queryBuilder().M(CustomCommandEntityDao.Properties.Id.b(l10), new m[0]).h().g();
    }

    static void j(Context context, Long l10) {
        y(context).queryBuilder().M(DrawEntityDao.Properties.GroupId.b(l10), new m[0]).h().g();
    }

    static void k(Context context, Long[] lArr) {
        if (lArr != null && lArr.length > 0) {
            for (Long q10 : lArr) {
                q(context, q10);
            }
        }
    }

    static void l(Context context, Long l10) {
        B(context).queryBuilder().M(PointEntityDao.Properties.DrawId.b(l10), new m[0]).h().g();
    }

    static void m(Context context, Long l10) {
        H(context).queryBuilder().M(RecordEntityDao.Properties.Id.b(l10), new m[0]).h().g();
    }

    static void n(Context context, String str, String str2, String str3) {
        k queryBuilder = H(context).queryBuilder();
        queryBuilder.M(queryBuilder.b(RecordEntityDao.Properties.ModuleName.b(str), RecordEntityDao.Properties.ToolName.b(str2), RecordEntityDao.Properties.RecordType.b(str3)), new m[0]).h().g();
    }

    static void o(Context context, Long l10) {
        y(context).queryBuilder().M(DrawEntityDao.Properties.Id.b(l10), new m[0]).h().g();
    }

    static void p(Context context, Long l10) {
        B(context).queryBuilder().M(PointEntityDao.Properties.Id.b(l10), new m[0]).h().g();
    }

    static void q(Context context, Long l10) {
        A(context).queryBuilder().M(ImageCacheEntityDao.Properties.Id.b(l10), new m[0]).h().g();
    }

    static boolean r(Context context, Long l10, String str, String str2) {
        CustomCommandEntityDao w10 = w(context);
        CustomCommandEntity customCommandEntity = new CustomCommandEntity(l10, str, str2);
        CustomCommandEntity customCommandEntity2 = (CustomCommandEntity) w10.queryBuilder().M(CustomCommandEntityDao.Properties.CmdName.b(str), new m[0]).e().u();
        if (customCommandEntity2 != null && !customCommandEntity2.getId().equals(l10)) {
            return false;
        }
        w10.update(customCommandEntity);
        return true;
    }

    static List<StorageCommandMessage> s(Context context) {
        List<CustomCommandEntity> loadAll = w(context).loadAll();
        ArrayList arrayList = new ArrayList();
        for (CustomCommandEntity customCommandEntity : loadAll) {
            arrayList.add(new StorageCommandMessage(customCommandEntity.getId(), customCommandEntity.getCmdName(), customCommandEntity.getCmdContent()));
        }
        return arrayList;
    }

    static List<DrawEntity> t(Context context) {
        return y(context).loadAll();
    }

    static List<StorageImageMessage> u(Context context) {
        List<ImageCacheEntity> loadAll = A(context).loadAll();
        ArrayList arrayList = new ArrayList();
        if (!loadAll.isEmpty()) {
            for (ImageCacheEntity imageCacheEntity : loadAll) {
                arrayList.add(new StorageImageMessage(imageCacheEntity.getId(), (Long[]) null, imageCacheEntity.getUrl(), imageCacheEntity.getPath()));
            }
        }
        return arrayList;
    }

    static List<PointEntity> v(Context context) {
        return B(context).loadAll();
    }

    private static CustomCommandEntityDao w(Context context) {
        return new DaoMaster(M(context)).newSession().getCustomCommandEntityDao();
    }

    private static DaoMaster.DevOpenHelper x(Context context) {
        if (f45343a == null) {
            synchronized (f.class) {
                if (f45343a == null) {
                    DaoMaster.DevOpenHelper devOpenHelper = new DaoMaster.DevOpenHelper(context, "toolApp.db");
                    return devOpenHelper;
                }
            }
        }
        return f45343a;
    }

    private static DrawEntityDao y(Context context) {
        return new DaoMaster(M(context)).newSession().getDrawEntityDao();
    }

    static List<DrawEntity> z(Context context, Long l10) {
        return J(context, y(context).queryBuilder().M(DrawEntityDao.Properties.GroupId.b(l10), new m[0]).e().n());
    }
}
