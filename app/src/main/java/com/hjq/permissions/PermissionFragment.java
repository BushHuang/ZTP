package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.hjq.permissions.OnPermissionInterceptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public final class PermissionFragment extends Fragment implements Runnable {
    private static final String REQUEST_CODE = "request_code";
    private static final List<Integer> REQUEST_CODE_ARRAY = new ArrayList();
    private static final String REQUEST_PERMISSIONS = "request_permissions";
    private OnPermissionCallback mCallBack;
    private boolean mDangerousRequest;
    private OnPermissionInterceptor mInterceptor;
    private boolean mRequestFlag;
    private int mScreenOrientation;
    private boolean mSpecialRequest;

    class AnonymousClass2 implements OnPermissionCallback {
        final Activity val$activity;
        final List val$allPermissions;
        final int val$requestCode;
        final ArrayList val$secondPermissions;

        AnonymousClass2(Activity activity, ArrayList arrayList, List list, int i) {
            this.val$activity = activity;
            this.val$secondPermissions = arrayList;
            this.val$allPermissions = list;
            this.val$requestCode = i;
        }

        public void lambda$onGranted$0$PermissionFragment$2(Activity activity, final ArrayList arrayList, final List list, final int i) {
            PermissionFragment.launch(activity, arrayList, new OnPermissionInterceptor() {
                @Override
                public void deniedPermissionRequest(Activity activity2, List<String> list2, List<String> list3, boolean z, OnPermissionCallback onPermissionCallback) {
                    OnPermissionInterceptor.CC.$default$deniedPermissionRequest(this, activity2, list2, list3, z, onPermissionCallback);
                }

                @Override
                public void finishPermissionRequest(Activity activity2, List<String> list2, boolean z, OnPermissionCallback onPermissionCallback) {
                    OnPermissionInterceptor.CC.$default$finishPermissionRequest(this, activity2, list2, z, onPermissionCallback);
                }

                @Override
                public void grantedPermissionRequest(Activity activity2, List<String> list2, List<String> list3, boolean z, OnPermissionCallback onPermissionCallback) {
                    OnPermissionInterceptor.CC.$default$grantedPermissionRequest(this, activity2, list2, list3, z, onPermissionCallback);
                }

                @Override
                public void launchPermissionRequest(Activity activity2, List<String> list2, OnPermissionCallback onPermissionCallback) {
                    PermissionFragment.launch(activity2, list2, this, onPermissionCallback);
                }
            }, new OnPermissionCallback() {
                @Override
                public void onDenied(List<String> list2, boolean z) {
                    if (PermissionFragment.this.isAdded()) {
                        int[] iArr = new int[list.size()];
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            iArr[i2] = PermissionUtils.containsPermission(arrayList, (String) list.get(i2)) ? -1 : 0;
                        }
                        PermissionFragment.this.onRequestPermissionsResult(i, (String[]) list.toArray(new String[0]), iArr);
                    }
                }

                @Override
                public void onGranted(List<String> list2, boolean z) {
                    if (z && PermissionFragment.this.isAdded()) {
                        int[] iArr = new int[list.size()];
                        Arrays.fill(iArr, 0);
                        PermissionFragment.this.onRequestPermissionsResult(i, (String[]) list.toArray(new String[0]), iArr);
                    }
                }
            });
        }

        @Override
        public void onDenied(List<String> list, boolean z) {
            if (PermissionFragment.this.isAdded()) {
                int[] iArr = new int[this.val$allPermissions.size()];
                Arrays.fill(iArr, -1);
                PermissionFragment.this.onRequestPermissionsResult(this.val$requestCode, (String[]) this.val$allPermissions.toArray(new String[0]), iArr);
            }
        }

        @Override
        public void onGranted(List<String> list, boolean z) {
            if (z && PermissionFragment.this.isAdded()) {
                long j = AndroidVersion.isAndroid13() ? 150L : 0L;
                final Activity activity = this.val$activity;
                final ArrayList arrayList = this.val$secondPermissions;
                final List list2 = this.val$allPermissions;
                final int i = this.val$requestCode;
                PermissionUtils.postDelayed(new Runnable() {
                    @Override
                    public final void run() {
                        this.f$0.lambda$onGranted$0$PermissionFragment$2(activity, arrayList, list2, i);
                    }
                }, j);
            }
        }
    }

    public static void launch(Activity activity, List<String> list, OnPermissionInterceptor onPermissionInterceptor, OnPermissionCallback onPermissionCallback) {
        int iNextInt;
        PermissionFragment permissionFragment = new PermissionFragment();
        Random random = new Random();
        do {
            iNextInt = random.nextInt((int) Math.pow(2.0d, 8.0d));
        } while (REQUEST_CODE_ARRAY.contains(Integer.valueOf(iNextInt)));
        REQUEST_CODE_ARRAY.add(Integer.valueOf(iNextInt));
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", iNextInt);
        if (list instanceof ArrayList) {
            bundle.putStringArrayList("request_permissions", (ArrayList) list);
        } else {
            bundle.putStringArrayList("request_permissions", new ArrayList<>(list));
        }
        permissionFragment.setArguments(bundle);
        permissionFragment.setRetainInstance(true);
        permissionFragment.setRequestFlag(true);
        permissionFragment.setOnPermissionCallback(onPermissionCallback);
        permissionFragment.setOnPermissionInterceptor(onPermissionInterceptor);
        permissionFragment.attachByActivity(activity);
    }

    public void attachByActivity(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().add(this, toString()).commitAllowingStateLoss();
    }

    public void detachByActivity(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().remove(this).commitAllowingStateLoss();
    }

    @Override
    public void onActivityResult(int i, int i2, Intent intent) {
        ArrayList<String> stringArrayList;
        Activity activity = getActivity();
        Bundle arguments = getArguments();
        if (activity == null || arguments == null || this.mDangerousRequest || i != arguments.getInt("request_code") || (stringArrayList = arguments.getStringArrayList("request_permissions")) == null || stringArrayList.isEmpty()) {
            return;
        }
        this.mDangerousRequest = true;
        PermissionUtils.postActivityResult(stringArrayList, this);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        int requestedOrientation = activity.getRequestedOrientation();
        this.mScreenOrientation = requestedOrientation;
        if (requestedOrientation != -1) {
            return;
        }
        PermissionUtils.lockActivityOrientation(activity);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        this.mCallBack = null;
    }

    @Override
    public void onDetach() {
        super.onDetach();
        Activity activity = getActivity();
        if (activity == null || this.mScreenOrientation != -1 || activity.getRequestedOrientation() == -1) {
            return;
        }
        activity.setRequestedOrientation(-1);
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Bundle arguments = getArguments();
        Activity activity = getActivity();
        if (activity == null || arguments == null || this.mInterceptor == null || i != arguments.getInt("request_code")) {
            return;
        }
        OnPermissionCallback onPermissionCallback = this.mCallBack;
        this.mCallBack = null;
        OnPermissionInterceptor onPermissionInterceptor = this.mInterceptor;
        this.mInterceptor = null;
        REQUEST_CODE_ARRAY.remove(Integer.valueOf(i));
        if (strArr == null || strArr.length == 0 || iArr == null || iArr.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            iArr[i2] = PermissionApi.recheckPermissionResult(activity, strArr[i2], iArr[i2] == 0) ? 0 : -1;
        }
        ArrayList arrayListAsArrayList = PermissionUtils.asArrayList(strArr);
        detachByActivity(activity);
        List<String> grantedPermissions = PermissionApi.getGrantedPermissions(arrayListAsArrayList, iArr);
        if (grantedPermissions.size() == arrayListAsArrayList.size()) {
            onPermissionInterceptor.grantedPermissionRequest(activity, arrayListAsArrayList, grantedPermissions, true, onPermissionCallback);
            onPermissionInterceptor.finishPermissionRequest(activity, arrayListAsArrayList, false, onPermissionCallback);
            return;
        }
        List<String> deniedPermissions = PermissionApi.getDeniedPermissions(arrayListAsArrayList, iArr);
        onPermissionInterceptor.deniedPermissionRequest(activity, arrayListAsArrayList, deniedPermissions, PermissionApi.isDoNotAskAgainPermissions(activity, deniedPermissions), onPermissionCallback);
        if (!grantedPermissions.isEmpty()) {
            onPermissionInterceptor.grantedPermissionRequest(activity, arrayListAsArrayList, grantedPermissions, false, onPermissionCallback);
        }
        onPermissionInterceptor.finishPermissionRequest(activity, arrayListAsArrayList, false, onPermissionCallback);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (!this.mRequestFlag) {
            detachByActivity(getActivity());
        } else {
            if (this.mSpecialRequest) {
                return;
            }
            this.mSpecialRequest = true;
            requestSpecialPermission();
        }
    }

    public void requestDangerousPermission() {
        Activity activity = getActivity();
        Bundle arguments = getArguments();
        if (activity == null || arguments == null) {
            return;
        }
        int i = arguments.getInt("request_code");
        ArrayList<String> stringArrayList = arguments.getStringArrayList("request_permissions");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            return;
        }
        if (!AndroidVersion.isAndroid6()) {
            int size = stringArrayList.size();
            int[] iArr = new int[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = PermissionApi.isGrantedPermission(activity, stringArrayList.get(i2)) ? 0 : -1;
            }
            onRequestPermissionsResult(i, (String[]) stringArrayList.toArray(new String[0]), iArr);
            return;
        }
        if (AndroidVersion.isAndroid13() && stringArrayList.size() >= 2 && PermissionUtils.containsPermission(stringArrayList, "android.permission.BODY_SENSORS_BACKGROUND")) {
            ArrayList arrayList = new ArrayList(stringArrayList);
            arrayList.remove("android.permission.BODY_SENSORS_BACKGROUND");
            splitTwiceRequestPermission(activity, stringArrayList, arrayList, i);
            return;
        }
        if (AndroidVersion.isAndroid10() && stringArrayList.size() >= 2 && PermissionUtils.containsPermission(stringArrayList, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            ArrayList arrayList2 = new ArrayList(stringArrayList);
            arrayList2.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            splitTwiceRequestPermission(activity, stringArrayList, arrayList2, i);
        } else {
            if (!AndroidVersion.isAndroid10() || !PermissionUtils.containsPermission(stringArrayList, "android.permission.ACCESS_MEDIA_LOCATION") || !PermissionUtils.containsPermission(stringArrayList, "android.permission.READ_EXTERNAL_STORAGE")) {
                requestPermissions((String[]) stringArrayList.toArray(new String[stringArrayList.size() - 1]), i);
                return;
            }
            ArrayList arrayList3 = new ArrayList(stringArrayList);
            arrayList3.remove("android.permission.ACCESS_MEDIA_LOCATION");
            splitTwiceRequestPermission(activity, stringArrayList, arrayList3, i);
        }
    }

    public void requestSpecialPermission() {
        ArrayList<String> stringArrayList;
        Bundle arguments = getArguments();
        Activity activity = getActivity();
        if (arguments == null || activity == null || (stringArrayList = arguments.getStringArrayList("request_permissions")) == null || stringArrayList.isEmpty()) {
            return;
        }
        boolean z = false;
        for (int size = stringArrayList.size() - 1; size >= 0; size--) {
            String str = stringArrayList.get(size);
            if (PermissionApi.isSpecialPermission(str) && !PermissionApi.isGrantedPermission(activity, str) && (AndroidVersion.isAndroid11() || !PermissionUtils.equalsPermission(str, "android.permission.MANAGE_EXTERNAL_STORAGE"))) {
                StartActivityManager.startActivityForResult(this, PermissionApi.getSmartPermissionIntent(activity, PermissionUtils.asArrayList(str)), getArguments().getInt("request_code"));
                z = true;
            }
        }
        if (z) {
            return;
        }
        requestDangerousPermission();
    }

    @Override
    public void run() {
        if (isAdded()) {
            requestDangerousPermission();
        }
    }

    public void setOnPermissionCallback(OnPermissionCallback onPermissionCallback) {
        this.mCallBack = onPermissionCallback;
    }

    public void setOnPermissionInterceptor(OnPermissionInterceptor onPermissionInterceptor) {
        this.mInterceptor = onPermissionInterceptor;
    }

    public void setRequestFlag(boolean z) {
        this.mRequestFlag = z;
    }

    public void splitTwiceRequestPermission(Activity activity, List<String> list, List<String> list2, int i) {
        ArrayList arrayList = new ArrayList(list);
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        launch(activity, list2, new OnPermissionInterceptor() {
            @Override
            public void deniedPermissionRequest(Activity activity2, List<String> list3, List<String> list4, boolean z, OnPermissionCallback onPermissionCallback) {
                OnPermissionInterceptor.CC.$default$deniedPermissionRequest(this, activity2, list3, list4, z, onPermissionCallback);
            }

            @Override
            public void finishPermissionRequest(Activity activity2, List<String> list3, boolean z, OnPermissionCallback onPermissionCallback) {
                OnPermissionInterceptor.CC.$default$finishPermissionRequest(this, activity2, list3, z, onPermissionCallback);
            }

            @Override
            public void grantedPermissionRequest(Activity activity2, List<String> list3, List<String> list4, boolean z, OnPermissionCallback onPermissionCallback) {
                OnPermissionInterceptor.CC.$default$grantedPermissionRequest(this, activity2, list3, list4, z, onPermissionCallback);
            }

            @Override
            public void launchPermissionRequest(Activity activity2, List<String> list3, OnPermissionCallback onPermissionCallback) {
                PermissionFragment.launch(activity2, list3, this, onPermissionCallback);
            }
        }, new AnonymousClass2(activity, arrayList, list, i));
    }
}
