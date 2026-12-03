package com.aadil.virtual.helper;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.util.Log;
import com.aadil.gamespace.app.BActivityThread;
import com.aadil.gamespace.fake.frameworks.BActivityManager;
import com.aadil.virtual.helper.VaCaller;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Objects;
import p000.AbstractC0380gb;
import p000.C0294e;
import p000.eb1;
import p000.io2;
import p000.mb1;

/* JADX INFO: loaded from: classes.dex */
public final class VaCaller {
    private static final String HOST = "com.aadil.virtual";
    private static volatile Object installedProxy;
    public static final VaCaller INSTANCE = new VaCaller();
    private static final eb1 currentPkg$delegate = new io2(new C0294e(17));
    private static final eb1 launcherPkg$delegate = new io2(new C0294e(18));

    private VaCaller() {
    }

    private final ComponentName callerActivity(Object obj) {
        try {
            ComponentName callingActivity = BActivityManager.get().getCallingActivity(obj instanceof IBinder ? (IBinder) obj : null, userId());
            if (callingActivity != null && !mb1.m5298b(callingActivity.getPackageName(), HOST)) {
                return callingActivity;
            }
            String strCallerPackage = callerPackage(obj);
            if (strCallerPackage != null) {
                if (strCallerPackage.equals(HOST)) {
                    strCallerPackage = null;
                }
                if (strCallerPackage != null) {
                    return new ComponentName(strCallerPackage, strCallerPackage.concat(".MainActivity"));
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private final String callerPackage(Object obj) {
        try {
            return BActivityManager.get().getCallingPackage(obj instanceof IBinder ? (IBinder) obj : null, userId());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String currentPkg_delegate$lambda$0() {
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentPackageName", null).invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private final String getCurrentPkg() {
        return (String) ((io2) currentPkg$delegate).m4182a();
    }

    private final String getLauncherPkg() {
        return (String) ((io2) launcherPkg$delegate).m4182a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object install$lambda$2(Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1666360360) {
                if (iHashCode != 899221268) {
                    if (iHashCode == 1770569149 && name.equals("getCallingActivity")) {
                        VaCaller vaCaller = INSTANCE;
                        ComponentName componentNameCallerActivity = vaCaller.callerActivity(AbstractC0380gb.m3316Z(objArr));
                        vaCaller.getCurrentPkg();
                        Objects.toString(componentNameCallerActivity);
                        if (componentNameCallerActivity == null || mb1.m5298b(componentNameCallerActivity.getPackageName(), HOST)) {
                            return null;
                        }
                        return componentNameCallerActivity;
                    }
                } else if (name.equals("getLaunchedFromPackage")) {
                    VaCaller vaCaller2 = INSTANCE;
                    String strCallerPackage = vaCaller2.callerPackage(AbstractC0380gb.m3316Z(objArr));
                    if (mb1.m5298b(strCallerPackage, "android")) {
                        strCallerPackage = vaCaller2.packageForToken(AbstractC0380gb.m3316Z(objArr));
                    }
                    if (strCallerPackage == null || strCallerPackage.equals(HOST) || strCallerPackage.equals("android") || strCallerPackage.equals(vaCaller2.getCurrentPkg())) {
                        strCallerPackage = vaCaller2.getLauncherPkg();
                    }
                    if (strCallerPackage != null) {
                        return strCallerPackage;
                    }
                }
            } else if (name.equals("getCallingPackage")) {
                VaCaller vaCaller3 = INSTANCE;
                String strCallerPackage2 = vaCaller3.callerPackage(AbstractC0380gb.m3316Z(objArr));
                vaCaller3.getCurrentPkg();
                if (strCallerPackage2 == null || strCallerPackage2.equals(HOST) || strCallerPackage2.equals("android") || strCallerPackage2.equals(vaCaller3.getCurrentPkg())) {
                    return null;
                }
                return strCallerPackage2;
            }
        }
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            targetException.getClass();
            throw targetException;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String launcherPkg_delegate$lambda$0() {
        ActivityInfo activityInfo;
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            objInvoke.getClass();
            Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
            intentAddCategory.getClass();
            ResolveInfo resolveInfoResolveActivity = ((Application) objInvoke).getPackageManager().resolveActivity(intentAddCategory, 65536);
            if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
                return null;
            }
            return activityInfo.packageName;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final String packageForToken(Object obj) {
        return callerPackage(obj);
    }

    private final int userId() {
        try {
            return BActivityThread.getUserId();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final void install() {
        Process.myPid();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            Field declaredField = Class.forName("android.app.ActivityClient").getDeclaredField("INTERFACE_SINGLETON");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Class<?> cls = Class.forName("android.util.Singleton");
            Field declaredField2 = cls.getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            final Object objInvoke = cls.getMethod("get", null).invoke(obj, null);
            if (objInvoke == null || objInvoke != installedProxy) {
                Class<?> cls2 = Class.forName("android.app.IActivityClientController");
                Object objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: ax2
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj2, Method method, Object[] objArr) {
                        return VaCaller.install$lambda$2(objInvoke, obj2, method, objArr);
                    }
                });
                declaredField2.set(obj, objNewProxyInstance);
                installedProxy = objNewProxyInstance;
            }
        } catch (Throwable th) {
            Log.e("VaCaller", "install FAILED", th);
        }
    }
}
