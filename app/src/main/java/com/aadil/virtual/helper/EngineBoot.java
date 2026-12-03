package com.aadil.virtual.helper;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.aadil.gamespace.GameSpaceCore;
import com.aadil.gamespace.app.configuration.ClientConfiguration;
import java.io.File;
import p000.C0294e;
import p000.C0488ja;
import p000.C0661nz;
import p000.FileObserverC0587lz;
import p000.RunnableC0624mz;
import p000.al2;
import p000.by0;
import p000.hl0;
import p000.il2;
import p000.li2;
import p000.se2;
import p000.yl0;

/* JADX INFO: loaded from: classes.dex */
public final class EngineBoot {
    public static final EngineBoot INSTANCE = new EngineBoot();
    private static volatile String error = "";

    private EngineBoot() {
    }

    private final String describe(Throwable th) {
        Throwable thRoot = root(th);
        String simpleName = thRoot.getClass().getSimpleName();
        String message = thRoot.getMessage();
        if (message == null) {
            message = "";
        }
        return li2.m5068i(simpleName, ": ", message);
    }

    private final Throwable root(Throwable th) {
        return (Throwable) se2.m7265X(se2.m7264W(new C0488ja(18), th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable root$lambda$0(Throwable th) {
        th.getClass();
        return th.getCause();
    }

    public final void attach(Application application, final Context context) {
        File filesDir;
        String string;
        application.getClass();
        context.getClass();
        File file = C0661nz.f8742a;
        C0661nz.m5728e(context);
        try {
            GameSpaceCore gameSpaceCore = GameSpaceCore.get();
            gameSpaceCore.onBeforeMainApplicationAttach(application, context);
            gameSpaceCore.doAttachBaseContext(context, new ClientConfiguration() { // from class: com.aadil.virtual.helper.EngineBoot.attach.1
                public String getHostPackageName() {
                    String packageName = context.getPackageName();
                    packageName.getClass();
                    return packageName;
                }

                public boolean isEnableDaemonService() {
                    return true;
                }

                public boolean isHideRoot() {
                    return false;
                }
            });
            gameSpaceCore.onAfterMainApplicationAttach(application, context);
        } catch (Throwable th) {
            error = describe(th);
            File file2 = C0661nz.f8742a;
            File filesDir2 = context.getFilesDir();
            filesDir2.getClass();
            String packageName = context.getPackageName();
            packageName.getClass();
            C0661nz.m5708F(filesDir2, packageName, "engine-start", th);
        }
        try {
            VaCaller.INSTANCE.install();
        } catch (Throwable th2) {
            if (al2.m260O(error)) {
                error = describe(th2);
            }
            File file3 = C0661nz.f8742a;
            C0661nz.m5742s(context, "ENGINE", "Caller fix could not be installed (some games may not see their launcher)", th2);
        }
        int i = 0;
        int i2 = 1;
        if (AadilGuest.f1806b.compareAndSet(false, true)) {
            try {
                filesDir = context.getFilesDir();
            } catch (Throwable unused) {
                filesDir = null;
            }
            AadilGuest.f1808d = filesDir;
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    string = Application.getProcessName();
                } else {
                    String strM8885Z = yl0.m8885Z(new File("/proc/self/cmdline"));
                    int length = strM8885Z.length() - 1;
                    int i3 = 0;
                    boolean z = false;
                    while (i3 <= length) {
                        boolean z2 = strM8885Z.charAt(!z ? i3 : length) == 0;
                        if (z) {
                            if (!z2) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z2) {
                            i3++;
                        } else {
                            z = true;
                        }
                    }
                    string = strM8885Z.subSequence(i3, length + 1).toString();
                }
                string.getClass();
            } catch (Throwable unused2) {
                string = "";
            }
            if (il2.m4153G(string, "com.aadil.virtual:p", false)) {
                File file4 = C0661nz.f8742a;
                File file5 = AadilGuest.f1808d;
                if (file5 != null) {
                    C0661nz.m5737n(file5, null);
                    by0.m1226A("pool-1-thread-1", new C0294e(i2), 21);
                }
            }
        }
        File file6 = C0661nz.f8742a;
        if (C0661nz.m5738o(context)) {
            try {
                if (C0661nz.f8745d != null) {
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                File filesDir3 = context.getFilesDir();
                filesDir3.getClass();
                C0661nz.m5707E(filesDir3);
                C0661nz.m5717O(context);
                File filesDir4 = context.getFilesDir();
                filesDir4.getClass();
                File fileM5734k = C0661nz.m5734k(filesDir4, "pending");
                FileObserverC0587lz fileObserverC0587lz = new FileObserverC0587lz(context, fileM5734k.getAbsolutePath());
                fileObserverC0587lz.startWatching();
                C0661nz.f8745d = fileObserverC0587lz;
                HandlerThread handlerThread = new HandlerThread("crash-poll");
                handlerThread.start();
                Handler handler = new Handler(handlerThread.getLooper());
                handler.post(new RunnableC0624mz(context, fileM5734k, handler, i));
            } catch (Throwable unused3) {
            }
        }
    }

    public final void create() {
        if (al2.m260O(error)) {
            try {
                GameSpaceCore.get().doCreate();
            } catch (Throwable th) {
                error = describe(th);
            }
        }
    }

    public final String explain(Throwable th) {
        th.getClass();
        String message = th.getMessage();
        if (message == null) {
            message = th.getClass().getSimpleName();
        }
        if (!al2.m260O(error) || al2.m253H(message, "initialize", true) || al2.m253H(message, "not running", true)) {
            return hl0.m3742g("The app engine did not start", !al2.m260O(error) ? hl0.m3742g(" (", error, ")") : "", ". Close the app completely and open it again.");
        }
        return message;
    }

    public final String getError() {
        return error;
    }
}
