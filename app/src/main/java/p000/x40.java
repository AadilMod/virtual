package p000;

import android.content.Context;
import android.os.UserManager;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class x40 implements x11, y11 {

    /* JADX INFO: renamed from: a */
    public final fb1 f14229a;

    /* JADX INFO: renamed from: b */
    public final Context f14230b;

    /* JADX INFO: renamed from: c */
    public final d12 f14231c;

    /* JADX INFO: renamed from: d */
    public final Set f14232d;

    /* JADX INFO: renamed from: e */
    public final Executor f14233e;

    public x40(Context context, String str, Set set, d12 d12Var, Executor executor) {
        this.f14229a = new fb1(new C0888tu(1, context, str));
        this.f14232d = set;
        this.f14233e = executor;
        this.f14231c = d12Var;
        this.f14230b = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m8472a() {
        boolean zM47e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        a21 a21Var = (a21) this.f14229a.get();
        synchronized (a21Var) {
            zM47e = a21Var.m47e(a21.f23b, jCurrentTimeMillis);
        }
        if (!zM47e) {
            return 1;
        }
        synchronized (a21Var) {
            a21Var.f26a.m8757a(new C0782r(a21Var, a21.m43b(System.currentTimeMillis())));
        }
        return 3;
    }

    /* JADX INFO: renamed from: b */
    public final void m8473b() {
        if (this.f14232d.size() <= 0) {
            Tasks.forResult(null);
        } else if (!((UserManager) this.f14230b.getSystemService(UserManager.class)).isUserUnlocked()) {
            Tasks.forResult(null);
        } else {
            Tasks.call(this.f14233e, new w40(this, 1));
        }
    }
}
