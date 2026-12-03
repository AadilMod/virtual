package p000;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: su */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0850su implements d12 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12111a;

    public /* synthetic */ C0850su(int i) {
        this.f12111a = i;
    }

    @Override // p000.d12
    public final Object get() {
        switch (this.f12111a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                fb1 fb1Var = ExecutorsRegistrar.f2418a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                if (Build.VERSION.SDK_INT >= 26) {
                    builderDetectNetwork.detectUnbufferedIo();
                }
                return new a70(Executors.newFixedThreadPool(4, new n10("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f2421d.get());
            case 2:
                fb1 fb1Var2 = ExecutorsRegistrar.f2418a;
                return new a70(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new n10("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f2421d.get());
            case 3:
                fb1 fb1Var3 = ExecutorsRegistrar.f2418a;
                return new a70(Executors.newCachedThreadPool(new n10("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f2421d.get());
            case 4:
                fb1 fb1Var4 = ExecutorsRegistrar.f2418a;
                return Executors.newSingleThreadScheduledExecutor(new n10("Firebase Scheduler", 0, null));
            default:
                return null;
        }
    }
}
