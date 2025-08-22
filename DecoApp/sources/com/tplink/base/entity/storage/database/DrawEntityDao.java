package com.tplink.base.entity.storage.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.database.c;
import org.greenrobot.greendao.h;

public class DrawEntityDao extends a<DrawEntity, Long> {
    public static final String TABLENAME = "DRAW_ENTITY";

    public static class Properties {
        public static final h Description = new h(4, String.class, "description", false, "DESCRIPTION");
        public static final h DrawName = new h(1, String.class, "drawName", false, "DRAW_NAME");
        public static final h GroupId = new h(6, Long.class, "groupId", false, "GROUP_ID");
        public static final h Id = new h(0, Long.class, "id", true, "_id");
        public static final h ImgSrc = new h(2, String.class, "imgSrc", false, "IMG_SRC");
        public static final h LastTestTime = new h(5, Long.class, "lastTestTime", false, "LAST_TEST_TIME");
        public static final h ShotView = new h(3, String.class, "shotView", false, "SHOT_VIEW");
    }

    public DrawEntityDao(org.greenrobot.greendao.internal.a aVar) {
        super(aVar);
    }

    public DrawEntityDao(org.greenrobot.greendao.internal.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        String str = z10 ? "IF NOT EXISTS " : "";
        aVar.execSQL("CREATE TABLE " + str + "\"DRAW_ENTITY\" (\"_id\" INTEGER PRIMARY KEY ,\"DRAW_NAME\" TEXT,\"IMG_SRC\" TEXT,\"SHOT_VIEW\" TEXT,\"DESCRIPTION\" TEXT,\"LAST_TEST_TIME\" INTEGER,\"GROUP_ID\" INTEGER);");
    }

    public static void dropTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z10 ? "IF EXISTS " : "");
        sb2.append("\"DRAW_ENTITY\"");
        aVar.execSQL(sb2.toString());
    }

    /* access modifiers changed from: protected */
    public final void bindValues(SQLiteStatement sQLiteStatement, DrawEntity drawEntity) {
        sQLiteStatement.clearBindings();
        Long id2 = drawEntity.getId();
        if (id2 != null) {
            sQLiteStatement.bindLong(1, id2.longValue());
        }
        String drawName = drawEntity.getDrawName();
        if (drawName != null) {
            sQLiteStatement.bindString(2, drawName);
        }
        String imgSrc = drawEntity.getImgSrc();
        if (imgSrc != null) {
            sQLiteStatement.bindString(3, imgSrc);
        }
        String shotView = drawEntity.getShotView();
        if (shotView != null) {
            sQLiteStatement.bindString(4, shotView);
        }
        String description = drawEntity.getDescription();
        if (description != null) {
            sQLiteStatement.bindString(5, description);
        }
        Long lastTestTime = drawEntity.getLastTestTime();
        if (lastTestTime != null) {
            sQLiteStatement.bindLong(6, lastTestTime.longValue());
        }
        Long groupId = drawEntity.getGroupId();
        if (groupId != null) {
            sQLiteStatement.bindLong(7, groupId.longValue());
        }
    }

    /* access modifiers changed from: protected */
    public final void bindValues(c cVar, DrawEntity drawEntity) {
        cVar.clearBindings();
        Long id2 = drawEntity.getId();
        if (id2 != null) {
            cVar.bindLong(1, id2.longValue());
        }
        String drawName = drawEntity.getDrawName();
        if (drawName != null) {
            cVar.bindString(2, drawName);
        }
        String imgSrc = drawEntity.getImgSrc();
        if (imgSrc != null) {
            cVar.bindString(3, imgSrc);
        }
        String shotView = drawEntity.getShotView();
        if (shotView != null) {
            cVar.bindString(4, shotView);
        }
        String description = drawEntity.getDescription();
        if (description != null) {
            cVar.bindString(5, description);
        }
        Long lastTestTime = drawEntity.getLastTestTime();
        if (lastTestTime != null) {
            cVar.bindLong(6, lastTestTime.longValue());
        }
        Long groupId = drawEntity.getGroupId();
        if (groupId != null) {
            cVar.bindLong(7, groupId.longValue());
        }
    }

    public Long getKey(DrawEntity drawEntity) {
        if (drawEntity != null) {
            return drawEntity.getId();
        }
        return null;
    }

    public boolean hasKey(DrawEntity drawEntity) {
        return drawEntity.getId() != null;
    }

    /* access modifiers changed from: protected */
    public final boolean isEntityUpdateable() {
        return true;
    }

    public DrawEntity readEntity(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        Long valueOf = cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11));
        int i12 = i10 + 1;
        String string = cursor.isNull(i12) ? null : cursor.getString(i12);
        int i13 = i10 + 2;
        String string2 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i10 + 3;
        String string3 = cursor.isNull(i14) ? null : cursor.getString(i14);
        int i15 = i10 + 4;
        String string4 = cursor.isNull(i15) ? null : cursor.getString(i15);
        int i16 = i10 + 5;
        int i17 = i10 + 6;
        return new DrawEntity(valueOf, string, string2, string3, string4, cursor.isNull(i16) ? null : Long.valueOf(cursor.getLong(i16)), cursor.isNull(i17) ? null : Long.valueOf(cursor.getLong(i17)));
    }

    public void readEntity(Cursor cursor, DrawEntity drawEntity, int i10) {
        int i11 = i10 + 0;
        Long l10 = null;
        drawEntity.setId(cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11)));
        int i12 = i10 + 1;
        drawEntity.setDrawName(cursor.isNull(i12) ? null : cursor.getString(i12));
        int i13 = i10 + 2;
        drawEntity.setImgSrc(cursor.isNull(i13) ? null : cursor.getString(i13));
        int i14 = i10 + 3;
        drawEntity.setShotView(cursor.isNull(i14) ? null : cursor.getString(i14));
        int i15 = i10 + 4;
        drawEntity.setDescription(cursor.isNull(i15) ? null : cursor.getString(i15));
        int i16 = i10 + 5;
        drawEntity.setLastTestTime(cursor.isNull(i16) ? null : Long.valueOf(cursor.getLong(i16)));
        int i17 = i10 + 6;
        if (!cursor.isNull(i17)) {
            l10 = Long.valueOf(cursor.getLong(i17));
        }
        drawEntity.setGroupId(l10);
    }

    public Long readKey(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        if (cursor.isNull(i11)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i11));
    }

    /* access modifiers changed from: protected */
    public final Long updateKeyAfterInsert(DrawEntity drawEntity, long j10) {
        drawEntity.setId(Long.valueOf(j10));
        return Long.valueOf(j10);
    }
}
