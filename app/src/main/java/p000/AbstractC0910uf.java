package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.aadil.gamespace.core.system.DaemonService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: uf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0910uf {

    /* JADX INFO: renamed from: a */
    public static final b62 f12763a = new b62(":p\\d+$");

    /* JADX INFO: renamed from: b */
    public static final AtomicInteger f12764b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public static final AtomicInteger f12765c = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public static List m7686a(Context context) {
        hf0 hf0Var = hf0.f4949a;
        try {
            Object systemService = context.getSystemService("activity");
            systemService.getClass();
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                runningAppProcesses = hf0Var;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : runningAppProcesses) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                if (runningAppProcessInfo.pid != iMyPid) {
                    String str = runningAppProcessInfo.processName;
                    str.getClass();
                    if (il2.m4153G(str, context.getPackageName() + ":", false)) {
                        String str2 = runningAppProcessInfo.processName;
                        str2.getClass();
                        if (il2.m4148B(str2, ":phoenix", false)) {
                            continue;
                        } else {
                            arrayList.add(obj);
                        }
                    } else {
                        continue;
                    }
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return hf0Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7687b(int i, boolean z) {
        if (f12765c.get() == i) {
            return z && f12764b.get() > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static void m7688c(Context context, int i, boolean z) {
        context.getClass();
        if (m7687b(i, z)) {
            return;
        }
        List listM7686a = m7686a(context);
        if (!listM7686a.isEmpty()) {
            Iterator it = listM7686a.iterator();
            while (it.hasNext()) {
                String str = ((ActivityManager.RunningAppProcessInfo) it.next()).processName;
                str.getClass();
                if (f12763a.m975a(str)) {
                    return;
                }
            }
        }
        try {
            context.stopService(new Intent(context, (Class<?>) DaemonService.class));
        } catch (Throwable unused) {
        }
        try {
            Thread.sleep(600L);
        } catch (InterruptedException unused2) {
        }
        if (m7687b(i, z)) {
            return;
        }
        Iterator it2 = m7686a(context).iterator();
        while (it2.hasNext()) {
            try {
                Process.killProcess(((ActivityManager.RunningAppProcessInfo) it2.next()).pid);
            } catch (Throwable unused3) {
            }
        }
        if (m7687b(i, z)) {
            return;
        }
        Process.killProcess(Process.myPid());
    }
}
