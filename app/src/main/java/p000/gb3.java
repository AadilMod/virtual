package p000;

import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class gb3 implements b71 {

    /* JADX INFO: renamed from: a */
    public final hm0 f4424a;

    /* JADX INFO: renamed from: b */
    public final d12 f4425b;

    /* JADX INFO: renamed from: c */
    public final d12 f4426c;

    /* JADX INFO: renamed from: d */
    public final Executor f4427d;

    /* JADX INFO: renamed from: e */
    public final Executor f4428e;

    /* JADX INFO: renamed from: f */
    public final Executor f4429f;

    /* JADX INFO: renamed from: g */
    public final ScheduledExecutorService f4430g;

    /* JADX INFO: renamed from: h */
    public final Executor f4431h;

    /* JADX INFO: renamed from: i */
    public final ConcurrentHashMap f4432i = new ConcurrentHashMap();

    public gb3(hm0 hm0Var, d12 d12Var, d12 d12Var2, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService, Executor executor4) {
        this.f4424a = hm0Var;
        this.f4425b = d12Var;
        this.f4426c = d12Var2;
        this.f4427d = executor;
        this.f4428e = executor2;
        this.f4429f = executor3;
        this.f4430g = scheduledExecutorService;
        this.f4431h = executor4;
    }

    /* JADX INFO: renamed from: f */
    public static gb3 m3328f(hm0 hm0Var) {
        return (gb3) hm0Var.m3764c(gb3.class);
    }

    @Override // p000.b71
    /* JADX INFO: renamed from: a */
    public final String mo979a() {
        return m3329d().mo979a();
    }

    @Override // p000.b71
    /* JADX INFO: renamed from: b */
    public final void mo980b(i31 i31Var) {
        m3329d().mo980b(i31Var);
    }

    @Override // p000.b71
    /* JADX INFO: renamed from: c */
    public final Task mo981c(boolean z) {
        return m3329d().mo981c(z);
    }

    /* JADX INFO: renamed from: d */
    public final FirebaseAuth m3329d() {
        ConcurrentHashMap concurrentHashMap = this.f4432i;
        return concurrentHashMap.isEmpty() ? m3330e() : (FirebaseAuth) concurrentHashMap.values().iterator().next();
    }

    /* JADX INFO: renamed from: e */
    public final synchronized FirebaseAuth m3330e() {
        ConcurrentHashMap concurrentHashMap = this.f4432i;
        if (concurrentHashMap.containsKey("default")) {
            FirebaseAuth firebaseAuth = (FirebaseAuth) concurrentHashMap.get("default");
            if (firebaseAuth != null) {
                return firebaseAuth;
            }
            concurrentHashMap.remove("default");
        }
        if (!concurrentHashMap.isEmpty()) {
            throw new IllegalStateException("FirebaseAuth instance has already been instantiated with different configuration.");
        }
        v93 v93Var = new v93(this.f4424a, this.f4425b, this.f4428e, this.f4429f, this.f4430g, this.f4431h);
        concurrentHashMap.put("default", v93Var);
        return v93Var;
    }
}
