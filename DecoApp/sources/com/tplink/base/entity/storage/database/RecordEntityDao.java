package com.tplink.base.entity.storage.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.database.c;
import org.greenrobot.greendao.h;

public class RecordEntityDao extends a<RecordEntity, Long> {
    public static final String TABLENAME = "RECORD_ENTITY";

    public static class Properties {
        public static final h Id = new h(0, Long.class, "id", true, "_id");
        public static final h ModuleName = new h(1, String.class, "moduleName", false, "MODULE_NAME");
        public static final h Record = new h(4, String.class, "record", false, "RECORD");
        public static final h RecordType = new h(3, String.class, "recordType", false, "RECORD_TYPE");
        public static final h ToolName = new h(2, String.class, "toolName", false, "TOOL_NAME");
    }

    public RecordEntityDao(org.greenrobot.greendao.internal.a aVar) {
        super(aVar);
    }

    public RecordEntityDao(org.greenrobot.greendao.internal.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        String str = z10 ? "IF NOT EXISTS " : "";
        aVar.execSQL("CREATE TABLE " + str + "\"RECORD_ENTITY\" (\"_id\" INTEGER PRIMARY KEY ,\"MODULE_NAME\" TEXT,\"TOOL_NAME\" TEXT,\"RECORD_TYPE\" TEXT,\"RECORD\" TEXT);");
    }

    public static void dropTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z10 ? "IF EXISTS " : "");
        sb2.append("\"RECORD_ENTITY\"");
        aVar.execSQL(sb2.toString());
    }

    /* access modifiers changed from: protected */
    public final void bindValues(SQLiteStatement sQLiteStatement, RecordEntity recordEntity) {
        sQLiteStatement.clearBindings();
        Long id2 = recordEntity.getId();
        if (id2 != null) {
            sQLiteStatement.bindLong(1, id2.longValue());
        }
        String moduleName = recordEntity.getModuleName();
        if (moduleName != null) {
            sQLiteStatement.bindString(2, moduleName);
        }
        String toolName = recordEntity.getToolName();
        if (toolName != null) {
            sQLiteStatement.bindString(3, toolName);
        }
        String recordType = recordEntity.getRecordType();
        if (recordType != null) {
            sQLiteStatement.bindString(4, recordType);
        }
        String record = recordEntity.getRecord();
        if (record != null) {
            sQLiteStatement.bindString(5, record);
        }
    }

    /* access modifiers changed from: protected */
    public final void bindValues(c cVar, RecordEntity recordEntity) {
        cVar.clearBindings();
        Long id2 = recordEntity.getId();
        if (id2 != null) {
            cVar.bindLong(1, id2.longValue());
        }
        String moduleName = recordEntity.getModuleName();
        if (moduleName != null) {
            cVar.bindString(2, moduleName);
        }
        String toolName = recordEntity.getToolName();
        if (toolName != null) {
            cVar.bindString(3, toolName);
        }
        String recordType = recordEntity.getRecordType();
        if (recordType != null) {
            cVar.bindString(4, recordType);
        }
        String record = recordEntity.getRecord();
        if (record != null) {
            cVar.bindString(5, record);
        }
    }

    public Long getKey(RecordEntity recordEntity) {
        if (recordEntity != null) {
            return recordEntity.getId();
        }
        return null;
    }

    public boolean hasKey(RecordEntity recordEntity) {
        return recordEntity.getId() != null;
    }

    /* access modifiers changed from: protected */
    public final boolean isEntityUpdateable() {
        return true;
    }

    public RecordEntity readEntity(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        Long valueOf = cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11));
        int i12 = i10 + 1;
        String string = cursor.isNull(i12) ? null : cursor.getString(i12);
        int i13 = i10 + 2;
        String string2 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i10 + 3;
        int i15 = i10 + 4;
        return new RecordEntity(valueOf, string, string2, cursor.isNull(i14) ? null : cursor.getString(i14), cursor.isNull(i15) ? null : cursor.getString(i15));
    }

    public void readEntity(Cursor cursor, RecordEntity recordEntity, int i10) {
        int i11 = i10 + 0;
        String str = null;
        recordEntity.setId(cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11)));
        int i12 = i10 + 1;
        recordEntity.setModuleName(cursor.isNull(i12) ? null : cursor.getString(i12));
        int i13 = i10 + 2;
        recordEntity.setToolName(cursor.isNull(i13) ? null : cursor.getString(i13));
        int i14 = i10 + 3;
        recordEntity.setRecordType(cursor.isNull(i14) ? null : cursor.getString(i14));
        int i15 = i10 + 4;
        if (!cursor.isNull(i15)) {
            str = cursor.getString(i15);
        }
        recordEntity.setRecord(str);
    }

    public Long readKey(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        if (cursor.isNull(i11)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i11));
    }

    /* access modifiers changed from: protected */
    public final Long updateKeyAfterInsert(RecordEntity recordEntity, long j10) {
        recordEntity.setId(Long.valueOf(j10));
        return Long.valueOf(j10);
    }
}
