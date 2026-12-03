package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.aadil.virtual.ui.fragments.mods.AppData;

/* JADX INFO: loaded from: classes.dex */
public abstract class zv0 {

    /* JADX INFO: renamed from: a */
    public static final Handler f15748a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m9275a(Context context, AppData appData, vt0 vt0Var, ju0 ju0Var) {
        Context applicationContext = context.getApplicationContext();
        String packageName = appData.getPackageName();
        h61.INSTANCE.getClass();
        h61.m3638l(packageName, true);
        by0.m1226A("game-install", new C0966vy((mu0) ju0Var, applicationContext, packageName, vt0Var, 3), 23);
    }
}
