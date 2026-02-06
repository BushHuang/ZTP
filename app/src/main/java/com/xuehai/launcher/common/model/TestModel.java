package com.xuehai.launcher.common.model;

import com.xuehai.launcher.common.data.entity.TestUserQR;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J\u0010\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/xuehai/launcher/common/model/TestModel;", "", "testRequest", "Lkotlinx/coroutines/flow/Flow;", "Lcom/xuehai/launcher/common/data/entity/TestUserQR;", "testRequest2", "", "module-data_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface TestModel {
    Flow<TestUserQR> testRequest();

    Flow<String> testRequest2();
}
