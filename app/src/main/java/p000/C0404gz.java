package p000;

import android.os.Process;
import android.util.Log;
import java.io.File;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: gz */
/* JADX INFO: loaded from: classes.dex */
public final class C0404gz implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final File f4745a;

    /* JADX INFO: renamed from: b */
    public final Thread.UncaughtExceptionHandler f4746b;

    public C0404gz(File file, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        file.getClass();
        this.f4745a = file;
        this.f4746b = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        thread.getClass();
        th.getClass();
        try {
            int iMyPid = Process.myPid();
            JSONObject jSONObject = C0661nz.f8743b;
            StringBuilder sb = new StringBuilder();
            File file = C0661nz.f8742a;
            sb.append(C0661nz.m5733j(thread, th, jSONObject));
            sb.append("---- stack trace ----\n");
            sb.append(Log.getStackTraceString(th));
            sb.append("\n---- logcat (last lines of this process) ----\n");
            sb.append(C0661nz.m5748y());
            if (C0661nz.m5730g(this.f4745a)) {
                C0661nz.m5722T(this.f4745a, jSONObject, "java", sb.toString(), System.currentTimeMillis(), iMyPid);
            }
            C0661nz.m5725b(this.f4745a, "=== CRASH (java, game " + jSONObject.optString("packageName") + ") " + new Date() + " ===\n" + Log.getStackTraceString(th) + "\n");
            File fileM5734k = C0661nz.m5734k(this.f4745a, "active");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iMyPid);
            sb2.append(".json");
            new File(fileM5734k, sb2.toString()).delete();
        } catch (Throwable unused) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f4746b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
