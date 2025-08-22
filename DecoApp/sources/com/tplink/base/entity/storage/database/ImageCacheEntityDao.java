package com.tplink.base.entity.storage.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.database.c;
import org.greenrobot.greendao.h;

public class ImageCacheEntityDao extends a<ImageCacheEntity, Long> {
    public static final String TABLENAME = "IMAGE_CACHE_ENTITY";

    public static class Properties {
        public static final h Id = new h(0, Long.class, "id", true, "_id");
        public static final h Path = new h(2, String.class, "path", false, "PATH");
        public static final h Url = new h(1, String.class, "url", false, "URL");
    }

    public ImageCacheEntityDao(org.greenrobot.greendao.internal.a aVar) {
        super(aVar);
    }

    public ImageCacheEntityDao(org.greenrobot.greendao.internal.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    public static void createTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        String str = z10 ? "IF NOT EXISTS " : "";
        aVar.execSQL("CREATE TABLE " + str + "\"IMAGE_CACHE_ENTITY\" (\"_id\" INTEGER PRIMARY KEY ,\"URL\" TEXT,\"PATH\" TEXT);");
    }

    public static void dropTable(org.greenrobot.greendao.database.a aVar, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DROP TABLE ");
        sb2.append(z10 ? "IF EXISTS " : "");
        sb2.append("\"IMAGE_CACHE_ENTITY\"");
        aVar.execSQL(sb2.toString());
    }

    /* access modifiers changed from: protected */
    public final void bindValues(SQLiteStatement sQLiteStatement, ImageCacheEntity imageCacheEntity) {
        sQLiteStatement.clearBindings();
        Long id2 = imageCacheEntity.getId();
        if (id2 != null) {
            sQLiteStatement.bindLong(1, id2.longValue());
        }
        String url = imageCacheEntity.getUrl();
        if (url != null) {
            sQLiteStatement.bindString(2, url);
        }
        String path = imageCacheEntity.getPath();
        if (path != null) {
            sQLiteStatement.bindString(3, path);
        }
    }

    /* access modifiers changed from: protected */
    public final void bindValues(c cVar, ImageCacheEntity imageCacheEntity) {
        cVar.clearBindings();
        Long id2 = imageCacheEntity.getId();
        if (id2 != null) {
            cVar.bindLong(1, id2.longValue());
        }
        String url = imageCacheEntity.getUrl();
        if (url != null) {
            cVar.bindString(2, url);
        }
        String path = imageCacheEntity.getPath();
        if (path != null) {
            cVar.bindString(3, path);
        }
    }

    public Long getKey(ImageCacheEntity imageCacheEntity) {
        if (imageCacheEntity != null) {
            return imageCacheEntity.getId();
        }
        return null;
    }

    public boolean hasKey(ImageCacheEntity imageCacheEntity) {
        return imageCacheEntity.getId() != null;
    }

    /* access modifiers changed from: protected */
    public final boolean isEntityUpdateable() {
        return true;
    }

    public ImageCacheEntity readEntity(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        String str = null;
        Long valueOf = cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11));
        int i12 = i10 + 1;
        String string = cursor.isNull(i12) ? null : cursor.getString(i12);
        int i13 = i10 + 2;
        if (!cursor.isNull(i13)) {
            str = cursor.getString(i13);
        }
        return new ImageCacheEntity(valueOf, string, str);
    }

    public void readEntity(Cursor cursor, ImageCacheEntity imageCacheEntity, int i10) {
        int i11 = i10 + 0;
        String str = null;
        imageCacheEntity.setId(cursor.isNull(i11) ? null : Long.valueOf(cursor.getLong(i11)));
        int i12 = i10 + 1;
        imageCacheEntity.setUrl(cursor.isNull(i12) ? null : cursor.getString(i12));
        int i13 = i10 + 2;
        if (!cursor.isNull(i13)) {
            str = cursor.getString(i13);
        }
        imageCacheEntity.setPath(str);
    }

    public Long readKey(Cursor cursor, int i10) {
        int i11 = i10 + 0;
        if (cursor.isNull(i11)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i11));
    }

    /* access modifiers changed from: protected */
    public final Long updateKeyAfterInsert(ImageCacheEntity imageCacheEntity, long j10) {
        imageCacheEntity.setId(Long.valueOf(j10));
        return Long.valueOf(j10);
    }
}
