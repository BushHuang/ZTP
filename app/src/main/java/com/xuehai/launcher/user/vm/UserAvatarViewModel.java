package com.xuehai.launcher.user.vm;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.xh.xhcore.common.util.XHFileUtil;
import com.xuehai.launcher.common.base.AbsAndroidViewModel;
import com.xuehai.launcher.common.base.AbsViewModel;
import com.xuehai.launcher.common.base.BaseApplication;
import com.xuehai.launcher.common.constants.FilePath;
import com.xuehai.launcher.common.data.entity.Account;
import com.xuehai.launcher.common.data.entity.AvatarEntity;
import com.xuehai.launcher.common.data.entity.EntryImpl;
import com.xuehai.launcher.common.http.UploadHelper;
import com.xuehai.launcher.component.MyLog;
import com.xuehai.launcher.component.glide.GlideUtils;
import com.xuehai.launcher.data.cache.SessionData;
import com.xuehai.launcher.data.util.BuryUtil;
import com.xuehai.launcher.data.util.ProviderUtil;
import com.xuehai.launcher.data.util.ZOptional;
import com.xuehai.launcher.data.util.ext.LiveDataExtKt;
import com.xuehai.launcher.data.util.plugins.ThreadPlugins;
import com.xuehai.launcher.data.util.plugins.rx.MyObserver;
import com.xuehai.launcher.user.data.AccountRepository;
import com.xuehai.launcher.user.data.UserRepository;
import com.xuehai.provider.core.dto.CPVDUser;
import com.xuehai.provider.utils.CPVDAvatar;
import com.zaze.utils.ZCallback;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0012J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ$\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001cH\u0002J\"\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001cH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/xuehai/launcher/user/vm/UserAvatarViewModel;", "Lcom/xuehai/launcher/common/base/AbsAndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "accountRepository", "Lcom/xuehai/launcher/user/data/AccountRepository;", "showAvatarListData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/xuehai/launcher/common/data/entity/AvatarEntity;", "getShowAvatarListData", "()Landroidx/lifecycle/MutableLiveData;", "userAvatarEntity", "getUserAvatarEntity", "userRepository", "Lcom/xuehai/launcher/user/data/UserRepository;", "changeUserAvatar", "", "chosenAvatar", "compoundStudentAvatar", "Landroid/graphics/Bitmap;", "bgBitmap", "size", "", "getAvatarList", "loadAvatar", "Lcom/bumptech/glide/DrawableRequestBuilder;", "", "reqChangeUserAvatar", "avatarPath", "avatarMd5", "bgUrl", "updateAvatarData", "uploadAvatar", "module-user_studentToBRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class UserAvatarViewModel extends AbsAndroidViewModel {
    private final AccountRepository accountRepository;
    private final MutableLiveData<List<AvatarEntity>> showAvatarListData;
    private final MutableLiveData<AvatarEntity> userAvatarEntity;
    private final UserRepository userRepository;

    public UserAvatarViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.userRepository = new UserRepository();
        this.accountRepository = new AccountRepository();
        this.showAvatarListData = new MutableLiveData<>();
        this.userAvatarEntity = new MutableLiveData<>();
    }

    private final void reqChangeUserAvatar(final String avatarPath, final String avatarMd5, final String bgUrl) {
        showProgress("头像上传中");
        if (!Intrinsics.areEqual(avatarPath, SessionData.INSTANCE.getAvatarPath())) {
            this.userRepository.setUserAvatar(SessionData.getUserId(), avatarPath, avatarMd5, new ZCallback<String>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(int errorCode, String errorMsg) {
                    super.onError(errorCode, errorMsg);
                    LiveDataExtKt.set(UserAvatarViewModel.this.getShowMessage(), "更换头像失败 : " + errorMsg + '(' + errorCode + ')');
                    AbsViewModel.hideProgress$default(UserAvatarViewModel.this, 0L, 1, null);
                }

                @Override
                public void onNext(String result) throws JSONException {
                    MyLog.d("[Lc]::Http", "设置头像成功");
                    LiveDataExtKt.set(UserAvatarViewModel.this.getShowAvatarListData(), null);
                    UserAvatarViewModel.this.updateAvatarData(avatarPath, avatarMd5, bgUrl);
                    AbsViewModel.hideProgress$default(UserAvatarViewModel.this, 0L, 1, null);
                }
            });
        } else {
            LiveDataExtKt.set(this.showAvatarListData, null);
            AbsViewModel.hideProgress$default(this, 0L, 1, null);
        }
    }

    static void reqChangeUserAvatar$default(UserAvatarViewModel userAvatarViewModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        userAvatarViewModel.reqChangeUserAvatar(str, str2, str3);
    }

    public static void updateAvatarData$default(UserAvatarViewModel userAvatarViewModel, String str, String str2, String str3, int i, Object obj) throws JSONException {
        if ((i & 4) != 0) {
            str3 = null;
        }
        userAvatarViewModel.updateAvatarData(str, str2, str3);
    }

    private final void uploadAvatar(final String avatarPath) {
        showProgress("头像上传中");
        final int i = 212;
        Observable.create(new ObservableOnSubscribe() {
            @Override
            public final void subscribe(ObservableEmitter observableEmitter) {
                UserAvatarViewModel.m1466uploadAvatar$lambda1(avatarPath, observableEmitter);
            }
        }).subscribeOn(ThreadPlugins.multiScheduler()).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserAvatarViewModel.m1467uploadAvatar$lambda2(avatarPath, i, (String) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserAvatarViewModel.m1468uploadAvatar$lambda3(this.f$0, i, (Bitmap) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserAvatarViewModel.m1469uploadAvatar$lambda4((Bitmap) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserAvatarViewModel.m1470uploadAvatar$lambda5((String) obj);
            }
        }).map(new Function() {
            @Override
            public final Object apply(Object obj) {
                return UserAvatarViewModel.m1471uploadAvatar$lambda6((EntryImpl) obj);
            }
        }).subscribe(new MyObserver<Map.Entry<? extends String, ? extends String>>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(UserAvatarViewModel.this.getShowMessage(), "头像上传失败");
                AbsViewModel.hideProgress$default(UserAvatarViewModel.this, 0L, 1, null);
            }

            @Override
            public void onNext(Map.Entry<String, String> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass7) result);
                MyLog.d("[Lc]::Debug", "请求更改头像");
                UserAvatarViewModel.this.reqChangeUserAvatar(result.getKey(), result.getValue(), avatarPath);
            }
        });
    }

    private static final void m1466uploadAvatar$lambda1(String str, ObservableEmitter observableEmitter) {
        Intrinsics.checkNotNullParameter(str, "$avatarPath");
        Intrinsics.checkNotNullParameter(observableEmitter, "it");
        observableEmitter.onNext(str);
        observableEmitter.onComplete();
    }

    private static final Bitmap m1467uploadAvatar$lambda2(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "$avatarPath");
        Intrinsics.checkNotNullParameter(str2, "it");
        MyLog.d("[Lc]::Debug", "加载bitmap");
        return Glide.with(BaseApplication.INSTANCE.getInstance()).load(str).asBitmap().into(i, i).get();
    }

    private static final Bitmap m1468uploadAvatar$lambda3(UserAvatarViewModel userAvatarViewModel, int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(userAvatarViewModel, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "it");
        MyLog.d("[Lc]::Debug", "矩阵变换");
        return userAvatarViewModel.compoundStudentAvatar(bitmap, i);
    }

    private static final String m1469uploadAvatar$lambda4(Bitmap bitmap) throws Exception {
        Intrinsics.checkNotNullParameter(bitmap, "it");
        String str = FilePath.DOWNLOAD_CACHE_DIR + "/studentAvatar.png";
        File file = new File(str);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
        fileOutputStream.close();
        if (!zCompress) {
            throw new Exception("保存头像失败");
        }
        MyLog.d("[Lc]::Debug", "保存图片" + str);
        return str;
    }

    private static final EntryImpl m1470uploadAvatar$lambda5(String str) throws Exception {
        Intrinsics.checkNotNullParameter(str, "filePath");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        UploadHelper.uploadFileLogService(str, new ZCallback<String>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(int errorCode, String errorMsg) {
                countDownLatch.countDown();
            }

            @Override
            public void onNext(String result) {
                objectRef.element = result;
                countDownLatch.countDown();
            }
        });
        countDownLatch.await();
        MyLog.d("[Lc]::Debug", "上传成功:" + ((String) objectRef.element));
        String str2 = (String) objectRef.element;
        if (str2 != null) {
            return new EntryImpl(str, str2);
        }
        throw new Exception("上传头像失败");
    }

    private static final EntryImpl m1471uploadAvatar$lambda6(EntryImpl entryImpl) {
        Intrinsics.checkNotNullParameter(entryImpl, "it");
        String fileMD5ToString = XHFileUtil.getFileMD5ToString((String) entryImpl.getKey());
        MyLog.d("[Lc]::Debug", "md5获取成功:" + fileMD5ToString);
        return new EntryImpl(entryImpl.getValue(), fileMD5ToString);
    }

    public final void changeUserAvatar(AvatarEntity chosenAvatar) {
        Intrinsics.checkNotNullParameter(chosenAvatar, "chosenAvatar");
        if (SessionData.isStudent()) {
            String path = chosenAvatar.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "chosenAvatar.path");
            uploadAvatar(path);
        } else {
            String path2 = chosenAvatar.getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "chosenAvatar.path");
            String md5 = chosenAvatar.getMd5();
            Intrinsics.checkNotNullExpressionValue(md5, "chosenAvatar.md5");
            reqChangeUserAvatar$default(this, path2, md5, null, 4, null);
        }
    }

    public final Bitmap compoundStudentAvatar(Bitmap bgBitmap, int size) {
        Intrinsics.checkNotNullParameter(bgBitmap, "bgBitmap");
        String avatarText = CPVDAvatar.getAvatarText(getApplication());
        Matrix matrix = new Matrix();
        float f = size;
        float f2 = 1.0f * f;
        matrix.postScale(f2 / bgBitmap.getWidth(), f2 / bgBitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextSize(f * 0.37f);
        paint.getTextBounds(avatarText, 0, avatarText.length(), new Rect());
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        canvas.drawBitmap(bgBitmap, matrix, paint2);
        canvas.drawText(avatarText, ((size - r2.width()) / 2) - r2.left, ((size - r2.height()) / 2) - r2.top, paint);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "bitmap");
        return bitmapCreateBitmap;
    }

    public final void getAvatarList() {
        this.userRepository.reqAvatarChoiceList().subscribe(new MyObserver<ZOptional<List<? extends AvatarEntity>>>() {
            {
                super(null, 1, null);
            }

            @Override
            public void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                LiveDataExtKt.set(UserAvatarViewModel.this.getShowMessage(), "头像列表获取失败: " + e.getMessage());
            }

            @Override
            public void onNext(ZOptional<List<AvatarEntity>> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onNext((AnonymousClass1) result);
                LiveDataExtKt.set(UserAvatarViewModel.this.getShowAvatarListData(), result.orElse(CollectionsKt.emptyList()));
            }
        });
    }

    public final MutableLiveData<List<AvatarEntity>> getShowAvatarListData() {
        return this.showAvatarListData;
    }

    public final MutableLiveData<AvatarEntity> getUserAvatarEntity() {
        return this.userAvatarEntity;
    }

    public final DrawableRequestBuilder<String> loadAvatar() {
        Application application = getApplication();
        AvatarEntity value = this.userAvatarEntity.getValue();
        if (value == null) {
            value = new AvatarEntity();
            value.setPath(SessionData.INSTANCE.getAvatarPath());
            value.setMd5(SessionData.INSTANCE.getAvatarMd5());
        }
        return GlideUtils.INSTANCE.loadMyAvatar(application, value.getPath(), value.getMd5());
    }

    public final void updateAvatarData(String avatarPath, String avatarMd5, String bgUrl) throws JSONException {
        Intrinsics.checkNotNullParameter(avatarPath, "avatarPath");
        Intrinsics.checkNotNullParameter(avatarMd5, "avatarMd5");
        if (!SessionData.isStudent()) {
            bgUrl = avatarPath;
        }
        BuryUtil.savaAvatarBury(2203, "成功更换头像", bgUrl);
        Account latelyAccount = this.accountRepository.getLatelyAccount();
        if (latelyAccount != null) {
            latelyAccount.setAvatarPath(avatarPath);
            latelyAccount.setAvatarMd5(avatarMd5);
            this.accountRepository.saveLatelyAccount(latelyAccount);
            SessionData.INSTANCE.updateAvatar(avatarPath, avatarMd5);
            CPVDUser cPVDUserLoadUser = ProviderUtil.loadUser(getApplication());
            if (cPVDUserLoadUser != null) {
                cPVDUserLoadUser.setAvatarPath(avatarPath);
                cPVDUserLoadUser.setAvatarMd5(avatarMd5);
                ProviderUtil.saveUser(cPVDUserLoadUser);
            }
            MutableLiveData<AvatarEntity> mutableLiveData = this.userAvatarEntity;
            AvatarEntity avatarEntity = new AvatarEntity();
            avatarEntity.setPath(avatarPath);
            avatarEntity.setMd5(avatarMd5);
            LiveDataExtKt.set(mutableLiveData, avatarEntity);
        }
    }
}
