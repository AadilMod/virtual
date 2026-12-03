package p000;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.Process;
import com.aadil.virtual.ui.activities.loginactivity.LoginActivity;
import com.aadil.virtual.ui.activities.mainactivity.MainActivity;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nb1 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8351a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LoginActivity f8352b;

    public /* synthetic */ nb1(LoginActivity loginActivity, int i) {
        this.f8351a = i;
        this.f8352b = loginActivity;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:16:0x003c, B:18:0x0044, B:19:0x004e), top: B:24:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:24:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000.tt0
    public final Object invoke() {
        String str;
        int i = this.f8351a;
        fu2 fu2Var = fu2.f4218a;
        LoginActivity loginActivity = this.f8352b;
        switch (i) {
            case 0:
                ActivityManager activityManager = (ActivityManager) loginActivity.getSystemService(ActivityManager.class);
                if (activityManager == null) {
                    str = loginActivity.getApplicationInfo().dataDir;
                    if (str != null) {
                        yl0.m8883X(new File(str, "helper"));
                    }
                    yl0.m8883X(new File(loginActivity.getFilesDir(), "engine"));
                    loginActivity.finishAndRemoveTask();
                    Process.killProcess(Process.myPid());
                    break;
                } else {
                    try {
                        if (!activityManager.clearApplicationUserData()) {
                            try {
                                str = loginActivity.getApplicationInfo().dataDir;
                                if (str != null) {
                                    yl0.m8883X(new File(str, "helper"));
                                }
                                yl0.m8883X(new File(loginActivity.getFilesDir(), "engine"));
                                break;
                            } catch (Throwable unused) {
                            }
                            loginActivity.finishAndRemoveTask();
                            Process.killProcess(Process.myPid());
                        }
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                break;
            case 1:
                loginActivity.finishAndRemoveTask();
                Process.killProcess(Process.myPid());
                break;
            case 2:
                int i2 = LoginActivity.f1818K;
                loginActivity.startActivity(new Intent(loginActivity, (Class<?>) MainActivity.class));
                loginActivity.finish();
                break;
            default:
                int i3 = LoginActivity.f1818K;
                loginActivity.finishAffinity();
                break;
        }
        return fu2Var;
    }
}
