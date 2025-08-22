package com.tplink.base.entity.storage.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.database.c;
import org.greenrobot.greendao.h;

public class PointEntityDao extends a<PointEntity, Long> {
    public static final String TABLENAME = "POINT_ENTITY";

    public static class Properties {
        public static final h DrawId = new h(1, Long.class, "drawId", false, "DRAW_ID");
        public static final h Id = new h(0, Long.class, "id", true, "_id");
        public static final h Index = new h(2, Integer.class, "index", false, "INDEX");
        public static final h Name = new h(6, String.class, "name", false, "NAME");
        public static final h PosX = new h(3, Float.class, "posX", false, "POS_X");
        public static final h PosY = new h(4, Float.class, "posY", false, "POS_Y");
        public static final h TestRecord = new h(7, String.class, "testRecord", false, "TEST_RECORD");
        public static final h Type = new h(5, String.class, "type", false, "TYPE");
    }

    public PointEntityDao(org.greenrobot.greendao.internal.a aVar) {
        super(aVar);
    }

    public PointEntityDao(org.greenrobot.greendao.internal.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        String str = z10 ? "IF NOT EXISTS " : "";
        aVar.execSQL("CREATE TABLE " + str + "\"POINT_ENTITY\" (\"_id\" INTEGER PRIMARY KEY ,\"DRAW_ID\" INTEGER,\"INDEX\" INTEGER,\"POS_X\" REAL,\"POS_Y\" REAL,\"TYPE\" TEXT,\"NAME\" TEXT,\"TEST_RECORD\" TEXT);");
    }

    public static void dropTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z10 ? "IF EXISTS " : "");
        sb2.append("\"POINT_ENTITY\"");
        aVar.execSQL(sb2.toString());
    }

    /* access modifiers changed from: protected */
    public final void bindValues(SQLiteStatement sQLiteStatement, PointEntity pointEntity) {
        sQLiteStatement.clearBindings();
        Long id2 = pointEntity.getId();
        if (id2 != null) {
            sQLiteStatement.bindLong(1, id2.longValue());
        }
        Long drawId = pointEntity.getDrawId();
        if (drawId != null) {
            sQLiteStatement.bindLong(2, drawId.longValue());
        }
        Integer index = pointEntity.getIndex();
        if (index != null) {
            sQLiteStatement.bindLong(3, (long) index.intValue());
        }
        Float posX = pointEntity.getPosX();
        if (posX != null) {
            sQLiteStatement.bindDouble(4, (double) posX.floatValue());
        }
        Float posY = pointEntity.getPosY();
        if (posY != null) {
            sQLiteStatement.bindDouble(5, (double) posY.floatValue());
        }
        String type = pointEntity.getType();
        if (type != null) {
            sQLiteStatement.bindString(6, type);
        }
        String name = pointEntity.getName();
        if (name != null) {
            sQLiteStatement.bindString(7, name);
        }
        String testRecord = pointEntity.getTestRecord();
        if (testRecord != null) {
            sQLiteStatement.bindString(8, testRecord);
        }
    }

    /* access modifiers changed from: protected */
    public final void bindValues(c cVar, PointEntity pointEntity) {
        cVar.clearBindings();
        Long id2 = pointEntity.getId();
        if (id2 != null) {
            cVar.bindLong(1, id2.longValue());
        }
        Long drawId = pointEntity.getDrawId();
        if (drawId != null) {
            cVar.bindLong(2, drawId.longValue());
        }
        Integer index = pointEntity.getIndex();
        if (index != null) {
            cVar.bindLong(3, (long) index.intValue());
        }
        Float posX = pointEntity.getPosX();
        if (posX != null) {
            cVar.bindDouble(4, (double) posX.floatValue());
        }
        Float posY = pointEntity.getPosY();
        if (posY != null) {
            cVar.bindDouble(5, (double) posY.floatValue());
        }
        String type = pointEntity.getType();
        if (type != null) {
            cVar.bindString(6, type);
        }
        String name = pointEntity.getName();
        if (name != null) {
            cVar.bindString(7, name);
        }
        String testRecord = pointEntity.getTestRecord();
        if (testRecord != null) {
            cVar.bindString(8, testRecord);
        }
    }

    public Long getKey(PointEntity pointEntity) {
        if (pointEntity != null) {
            return pointEntity.getId();
        }
        return null;
    }

    public boolean hasKey(PointEntity pointEntity) {
        return pointEntity.getId() != null;
    }

    /* access modifiers changed from: protected */
    public final boolean isEntityUpdateable() {
        return true;
    }

    public PointEntity readEntity(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        Long valueOf = cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11));
        int i12 = i10 + 1;
        Long valueOf2 = cursor.isNull(i12) ? null : Long.valueOf(cursor.getLong(i12));
        int i13 = i10 + 2;
        Integer valueOf3 = cursor.isNull(i13) ? null : Integer.valueOf(cursor.getInt(i13));
        int i14 = i10 + 3;
        Float valueOf4 = cursor.isNull(i14) ? null : Float.valueOf(cursor.getFloat(i14));
        int i15 = i10 + 4;
        Float valueOf5 = cursor.isNull(i15) ? null : Float.valueOf(cursor.getFloat(i15));
        int i16 = i10 + 5;
        String string = cursor.isNull(i16) ? null : cursor.getString(i16);
        int i17 = i10 + 6;
        int i18 = i10 + 7;
        return new PointEntity(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, string, cursor.isNull(i17) ? null : cursor.getString(i17), cursor.isNull(i18) ? null : cursor.getString(i18));
    }

    public void readEntity(Cursor cursor, PointEntity pointEntity, int i10) {
        int i11 = i10 + 0;
        String str = null;
        pointEntity.setId(cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11)));
        int i12 = i10 + 1;
        pointEntity.setDrawId(cursor.isNull(i12) ? null : Long.valueOf(cursor.getLong(i12)));
        int i13 = i10 + 2;
        pointEntity.setIndex(cursor.isNull(i13) ? null : Integer.valueOf(cursor.getInt(i13)));
        int i14 = i10 + 3;
        pointEntity.setPosX(cursor.isNull(i14) ? null : Float.valueOf(cursor.getFloat(i14)));
        int i15 = i10 + 4;
        pointEntity.setPosY(cursor.isNull(i15) ? null : Float.valueOf(cursor.getFloat(i15)));
        int i16 = i10 + 5;
        pointEntity.setType(cursor.isNull(i16) ? null : cursor.getString(i16));
        int i17 = i10 + 6;
        pointEntity.setName(cursor.isNull(i17) ? null : cursor.getString(i17));
        int i18 = i10 + 7;
        if (!cursor.isNull(i18)) {
            str = cursor.getString(i18);
        }
        pointEntity.setTestRecord(str);
    }

    public Long readKey(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        if (cursor.isNull(i11)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i11));
    }

    /* access modifiers changed from: protected */
    public final Long updateKeyAfterInsert(PointEntity pointEntity, long j10) {
        pointEntity.setId(Long.valueOf(j10));
        return Long.valueOf(j10);
    }
}
