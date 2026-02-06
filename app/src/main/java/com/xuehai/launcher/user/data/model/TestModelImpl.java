package com.xuehai.launcher.user.data.model;

import com.xuehai.launcher.common.data.entity.TestUserQR;
import com.xuehai.launcher.common.model.TestModel;
import com.xuehai.launcher.user.data.TestRepository;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016J\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/xuehai/launcher/user/data/model/TestModelImpl;", "Lcom/xuehai/launcher/common/model/TestModel;", "()V", "testRepository", "Lcom/xuehai/launcher/user/data/TestRepository;", "getTestRepository", "()Lcom/xuehai/launcher/user/data/TestRepository;", "testRequest", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/TestUserQR;", "testRequest2", "", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TestModelImpl implements TestModel {
    private final TestRepository testRepository = new TestRepository();

    public final TestRepository getTestRepository() {
        return this.testRepository;
    }

    @Override
    public Flow<TestUserQR> testRequest() {
        return this.testRepository.getTestUserQR();
    }

    @Override
    public Flow<String> testRequest2() {
        return this.testRepository.getTestUserQR2();
    }
}
