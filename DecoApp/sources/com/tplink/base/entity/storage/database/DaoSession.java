package com.tplink.base.entity.storage.database;

import java.util.Map;
import org.greenrobot.greendao.c;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org.greenrobot.greendao.internal.a;

public class DaoSession extends c {
    private final CustomCommandEntityDao customCommandEntityDao;
    private final a customCommandEntityDaoConfig;
    private final DrawEntityDao drawEntityDao;
    private final a drawEntityDaoConfig;
    private final ImageCacheEntityDao imageCacheEntityDao;
    private final a imageCacheEntityDaoConfig;
    private final PointEntityDao pointEntityDao;
    private final a pointEntityDaoConfig;
    private final RecordEntityDao recordEntityDao;
    private final a recordEntityDaoConfig;

    public DaoSession(org.greenrobot.greendao.database.a aVar, IdentityScopeType identityScopeType, Map<Class<? extends org.greenrobot.greendao.a<?, ?>>, a> map) {
        super(aVar);
        a b10 = map.get(CustomCommandEntityDao.class).clone();
        this.customCommandEntityDaoConfig = b10;
        b10.e(identityScopeType);
        a b11 = map.get(DrawEntityDao.class).clone();
        this.drawEntityDaoConfig = b11;
        b11.e(identityScopeType);
        a b12 = map.get(ImageCacheEntityDao.class).clone();
        this.imageCacheEntityDaoConfig = b12;
        b12.e(identityScopeType);
        a b13 = map.get(PointEntityDao.class).clone();
        this.pointEntityDaoConfig = b13;
        b13.e(identityScopeType);
        a b14 = map.get(RecordEntityDao.class).clone();
        this.recordEntityDaoConfig = b14;
        b14.e(identityScopeType);
        CustomCommandEntityDao customCommandEntityDao2 = new CustomCommandEntityDao(b10, this);
        this.customCommandEntityDao = customCommandEntityDao2;
        DrawEntityDao drawEntityDao2 = new DrawEntityDao(b11, this);
        this.drawEntityDao = drawEntityDao2;
        ImageCacheEntityDao imageCacheEntityDao2 = new ImageCacheEntityDao(b12, this);
        this.imageCacheEntityDao = imageCacheEntityDao2;
        PointEntityDao pointEntityDao2 = new PointEntityDao(b13, this);
        this.pointEntityDao = pointEntityDao2;
        RecordEntityDao recordEntityDao2 = new RecordEntityDao(b14, this);
        this.recordEntityDao = recordEntityDao2;
        registerDao(CustomCommandEntity.class, customCommandEntityDao2);
        registerDao(DrawEntity.class, drawEntityDao2);
        registerDao(ImageCacheEntity.class, imageCacheEntityDao2);
        registerDao(PointEntity.class, pointEntityDao2);
        registerDao(RecordEntity.class, recordEntityDao2);
    }

    public void clear() {
        this.customCommandEntityDaoConfig.a();
        this.drawEntityDaoConfig.a();
        this.imageCacheEntityDaoConfig.a();
        this.pointEntityDaoConfig.a();
        this.recordEntityDaoConfig.a();
    }

    public CustomCommandEntityDao getCustomCommandEntityDao() {
        return this.customCommandEntityDao;
    }

    public DrawEntityDao getDrawEntityDao() {
        return this.drawEntityDao;
    }

    public ImageCacheEntityDao getImageCacheEntityDao() {
        return this.imageCacheEntityDao;
    }

    public PointEntityDao getPointEntityDao() {
        return this.pointEntityDao;
    }

    public RecordEntityDao getRecordEntityDao() {
        return this.recordEntityDao;
    }
}
