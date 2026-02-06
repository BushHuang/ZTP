package com.xuehai.launcher.user.data;

import com.xuehai.greendao.ClassEntityDao;
import com.xuehai.greendao.MemberEntityDao;
import com.xuehai.launcher.common.data.entity.ClassEntity;
import com.xuehai.launcher.common.data.entity.MemberEntity;
import com.xuehai.launcher.data.db.BaseLocalDataSource;
import com.xuehai.launcher.user.data.ClassDataSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.greenrobot.greendao.query.WhereCondition;

public class ClassLocalDataSource extends BaseLocalDataSource implements ClassDataSource.Local {
    private ClassEntityDao classEntityDao() {
        return getDaoSession().getClassEntityDao();
    }

    private MemberEntityDao memberEntityDao() {
        return getDaoSession().getMemberEntityDao();
    }

    @Override
    public HashMap<Integer, ClassEntity> getAdminClassGrades() {
        HashMap<Integer, ClassEntity> map = new HashMap<>();
        List<ClassEntity> adminClasses = getAdminClasses();
        if (!adminClasses.isEmpty()) {
            for (ClassEntity classEntity : adminClasses) {
                if (!map.containsKey(Integer.valueOf(classEntity.getGradeId()))) {
                    map.put(Integer.valueOf(classEntity.getGradeId()), classEntity);
                }
            }
        }
        return map;
    }

    @Override
    public List<ClassEntity> getAdminClasses() {
        return classEntityDao().queryBuilder().where(ClassEntityDao.Properties.ClassType.eq(0), new WhereCondition[0]).list();
    }

    @Override
    public ClassEntity getClassEntity(long j) {
        List<ClassEntity> list = classEntityDao().queryBuilder().where(ClassEntityDao.Properties.ClassId.eq(Long.valueOf(j)), new WhereCondition[0]).limit(1).list();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public List<ClassEntity> getClassList() {
        return classEntityDao().loadAll();
    }

    @Override
    public List<MemberEntity> getClassMemberList(long j) {
        return memberEntityDao().queryBuilder().where(MemberEntityDao.Properties.ClassId.eq(Long.valueOf(j)), new WhereCondition[0]).list();
    }

    @Override
    public void saveClassList(ArrayList<ClassEntity> arrayList) {
        classEntityDao().deleteAll();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        classEntityDao().insertOrReplaceInTx(arrayList);
    }

    @Override
    public void saveClassMemberList(ArrayList<MemberEntity> arrayList) {
        memberEntityDao().deleteAll();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        memberEntityDao().insertOrReplaceInTx(arrayList);
    }
}
