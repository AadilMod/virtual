package p000;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class wr2 {

    /* JADX INFO: renamed from: c */
    public static WeakReference f14029c;

    /* JADX INFO: renamed from: a */
    public ry0 f14030a;

    /* JADX INFO: renamed from: b */
    public final ScheduledThreadPoolExecutor f14031b;

    public wr2(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f14031b = scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized vr2 m8316a() {
        String str;
        vr2 vr2Var;
        ry0 ry0Var = this.f14030a;
        synchronized (((ArrayDeque) ry0Var.f11745e)) {
            str = (String) ((ArrayDeque) ry0Var.f11745e).peek();
        }
        Pattern pattern = vr2.f13531d;
        vr2Var = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                vr2Var = new vr2(strArrSplit[0], strArrSplit[1]);
            }
        }
        return vr2Var;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8317b(vr2 vr2Var) {
        ry0 ry0Var = this.f14030a;
        String str = vr2Var.f13534c;
        synchronized (((ArrayDeque) ry0Var.f11745e)) {
            if (((ArrayDeque) ry0Var.f11745e).remove(str)) {
                ((ScheduledThreadPoolExecutor) ry0Var.f11746f).execute(new kg2(ry0Var, 0));
            }
        }
    }
}
