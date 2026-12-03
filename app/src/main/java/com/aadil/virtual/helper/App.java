package com.aadil.virtual.helper;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.WeakHashMap;
import p000.AbstractC0910uf;
import p000.C0368g;
import p000.C0476iz;
import p000.C0661nz;
import p000.C0873tf;
import p000.C0987wi;
import p000.RunnableC0590m1;
import p000.b62;
import p000.i21;
import p000.il2;
import p000.k21;
import p000.ro0;
import p000.yl0;
import p000.zx0;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class App extends Application {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(App app) {
        app.getClass();
        int iIntValue = 0;
        try {
            Integer num = (Integer) zx0.m9299p(app, new C0987wi(app, 1));
            if (num != null) {
                iIntValue = num.intValue();
            }
        } catch (Throwable unused) {
        }
        if (iIntValue > 0) {
            File file = C0661nz.f8742a;
            String str = "Seccomp: " + iIntValue + " leftover full-mode entr" + (iIntValue == 1 ? "y" : "ies") + " set to linker-only";
            File file2 = C0661nz.f8742a;
            if (file2 == null) {
                return;
            }
            C0661nz.m5721S(file2, "ENGINE", str, null);
        }
    }

    private final String processName() {
        String string;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                string = Application.getProcessName();
            } else {
                String strM8885Z = yl0.m8885Z(new File("/proc/self/cmdline"));
                int length = strM8885Z.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = strM8885Z.charAt(!z ? i : length) == 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                string = strM8885Z.subSequence(i, length + 1).toString();
            }
            string.getClass();
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(context);
        if (Build.VERSION.SDK_INT >= 28) {
            Unsafe unsafe = k21.f6486a;
            HashSet hashSet = i21.f5336a;
            hashSet.addAll(Arrays.asList("L"));
            String[] strArr = new String[hashSet.size()];
            hashSet.toArray(strArr);
            k21.m4628f(strArr);
        }
        File file = C0661nz.f8742a;
        if (C0661nz.m5738o(context)) {
            File filesDir = context.getFilesDir();
            filesDir.getClass();
            String packageName = context.getPackageName();
            packageName.getClass();
            try {
                C0661nz.m5707E(filesDir);
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (!(defaultUncaughtExceptionHandler instanceof C0476iz)) {
                    Thread.setDefaultUncaughtExceptionHandler(new C0476iz(filesDir, packageName, defaultUncaughtExceptionHandler));
                }
            } catch (Throwable unused) {
            }
        }
        boolean zIsDirectory = false;
        if (il2.m4148B(processName(), ":phoenix", false)) {
            return;
        }
        try {
            String str = context.getApplicationInfo().dataDir;
            if (str != null) {
                zIsDirectory = new File(str, "helper").isDirectory();
            }
        } catch (Throwable unused2) {
        }
        if (!zIsDirectory && RemoteLib.INSTANCE.install(context)) {
            EngineBoot.INSTANCE.attach(this, context);
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        if (RemoteLib.INSTANCE.getLoadedAtStart() && !il2.m4148B(processName(), ":phoenix", false)) {
            EngineBoot.INSTANCE.create();
        }
        try {
            File file = C0661nz.f8742a;
            if (C0661nz.m5738o(this)) {
                WeakHashMap weakHashMap = ro0.f11617a;
                registerActivityLifecycleCallbacks(new C0368g(getFilesDir(), 2));
            }
        } catch (Throwable unused) {
        }
        try {
            File file2 = C0661nz.f8742a;
            if (C0661nz.m5738o(this)) {
                b62 b62Var = AbstractC0910uf.f12763a;
                registerActivityLifecycleCallbacks(new C0873tf());
            }
        } catch (Throwable unused2) {
        }
        File file3 = C0661nz.f8742a;
        if (C0661nz.m5738o(this)) {
            new Thread(new RunnableC0590m1(this, 3)).start();
        }
    }
}
