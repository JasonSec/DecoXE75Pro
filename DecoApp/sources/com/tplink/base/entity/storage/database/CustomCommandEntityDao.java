package com.tplink.base.entity.storage.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.database.c;
import org.greenrobot.greendao.h;

public class CustomCommandEntityDao extends a<CustomCommandEntity, Long> {
    public static final String TABLENAME = "CUSTOM_COMMAND_ENTITY";

    public static class Properties {
        public static final h CmdContent = new h(2, String.class, "cmdContent", false, "CMD_CONTENT");
        public static final h CmdName = new h(1, String.class, "cmdName", false, "CMD_NAME");
        public static final h Id = new h(0, Long.class, "id", true, "_id");
    }

    public CustomCommandEntityDao(org.greenrobot.greendao.internal.a aVar) {
        super(aVar);
    }

    public CustomCommandEntityDao(org.greenrobot.greendao.internal.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        String str = z10 ? "IF NOT EXISTS " : "";
        aVar.execSQL("CREATE TABLE " + str + "\"CUSTOM_COMMAND_ENTITY\" (\"_id\" INTEGER PRIMARY KEY ,\"CMD_NAME\" TEXT,\"CMD_CONTENT\" TEXT);");
    }

    public static void dropTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z10 ? "IF EXISTS " : "");
        sb2.append("\"CUSTOM_COMMAND_ENTITY\"");
        aVar.execSQL(sb2.toString());
    }

    /* access modifiers changed from: protected */
    public final void bindValues(SQLiteStatement sQLiteStatement, CustomCommandEntity customCommandEntity) {
        sQLiteStatement.clearBindings();
        Long id2 = customCommandEntity.getId();
        if (id2 != null) {
            sQLiteStatement.bindLong(1, id2.longValue());
        }
        String cmdName = customCommandEntity.getCmdName();
        if (cmdName != null) {
            sQLiteStatement.bindString(2, cmdName);
        }
        String cmdContent = customCommandEntity.getCmdContent();
        if (cmdContent != null) {
            sQLiteStatement.bindString(3, cmdContent);
        }
    }

    /* access modifiers changed from: protected */
    public final void bindValues(c cVar, CustomCommandEntity customCommandEntity) {
        cVar.clearBindings();
        Long id2 = customCommandEntity.getId();
        if (id2 != null) {
            cVar.bindLong(1, id2.longValue());
        }
        String cmdName = customCommandEntity.getCmdName();
        if (cmdName != null) {
            cVar.bindString(2, cmdName);
        }
        String cmdContent = customCommandEntity.getCmdContent();
        if (cmdContent != null) {
            cVar.bindString(3, cmdContent);
        }
    }

    public Long getKey(CustomCommandEntity customCommandEntity) {
        if (customCommandEntity != null) {
            return customCommandEntity.getId();
        }
        return null;
    }

    public boolean hasKey(CustomCommandEntity customCommandEntity) {
        return customCommandEntity.getId() != null;
    }

    /* access modifiers changed from: protected */
    public final boolean isEntityUpdateable() {
        return true;
    }

    public CustomCommandEntity readEntity(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        String str = null;
        Long valueOf = cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11));
        int i12 = i10 + 1;
        String string = cursor.isNull(i12) ? null : cursor.getString(i12);
        int i13 = i10 + 2;
        if (!cursor.isNull(i13)) {
            str = cursor.getString(i13);
        }
        return new CustomCommandEntity(valueOf, string, str);
    }

    public void readEntity(Cursor cursor, CustomCommandEntity customCommandEntity, int i10) {
        int i11 = i10 + 0;
        String str = null;
        customCommandEntity.setId(cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11)));
        int i12 = i10 + 1;
        customCommandEntity.setCmdName(cursor.isNull(i12) ? null : cursor.getString(i12));
        int i13 = i10 + 2;
        if (!cursor.isNull(i13)) {
            str = cursor.getString(i13);
        }
        customCommandEntity.setCmdContent(str);
    }

    public Long readKey(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        if (cursor.isNull(i11)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i11));
    }

    /* access modifiers changed from: protected */
    public final Long updateKeyAfterInsert(CustomCommandEntity customCommandEntity, long j10) {
        customCommandEntity.setId(Long.valueOf(j10));
        return Long.valueOf(j10);
    }
}
