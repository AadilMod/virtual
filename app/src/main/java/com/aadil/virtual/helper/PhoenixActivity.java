package com.aadil.virtual.helper;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import java.util.List;
import p000.il2;

/* JADX INFO: loaded from: classes.dex */
public final class PhoenixActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Object systemService = getSystemService("activity");
            systemService.getClass();
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid != iMyPid) {
                        String str = runningAppProcessInfo.processName;
                        str.getClass();
                        String packageName = getPackageName();
                        packageName.getClass();
                        if (il2.m4153G(str, packageName, false)) {
                            Process.killProcess(runningAppProcessInfo.pid);
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        Intent intent = (Intent) getIntent().getParcelableExtra("target");
        if (intent != null) {
            intent.addFlags(268468224);
            startActivity(intent);
        }
        finish();
        Runtime.getRuntime().exit(0);
    }
}
