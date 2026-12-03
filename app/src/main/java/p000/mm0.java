package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes.dex */
public final class mm0 extends xk1 {

    /* JADX INFO: renamed from: i */
    public final km0 f7916i = new i31() { // from class: km0
        @Override // p000.i31
        /* JADX INFO: renamed from: a */
        public final void mo1305a(x71 x71Var) {
            this.f6844a.m5384U();
        }
    };

    /* JADX INFO: renamed from: j */
    public b71 f7917j;

    /* JADX INFO: renamed from: k */
    public t00 f7918k;

    /* JADX INFO: renamed from: l */
    public int f7919l;

    /* JADX INFO: renamed from: m */
    public boolean f7920m;

    /* JADX WARN: Type inference failed for: r0v0, types: [km0] */
    public mm0(vu1 vu1Var) {
        vu1Var.m8043a(new C1084z4(this, 12));
    }

    /* JADX INFO: renamed from: S */
    public final synchronized Task m5382S() {
        b71 b71Var = this.f7917j;
        if (b71Var == null) {
            return Tasks.forException(new cm0("auth is not available"));
        }
        Task taskMo981c = b71Var.mo981c(this.f7920m);
        this.f7920m = false;
        return taskMo981c.continueWithTask(rh0.f11518b, new lm0(this, this.f7919l));
    }

    /* JADX INFO: renamed from: T */
    public final synchronized vv2 m5383T() {
        String strMo979a;
        try {
            b71 b71Var = this.f7917j;
            strMo979a = b71Var == null ? null : b71Var.mo979a();
        } catch (Throwable th) {
            throw th;
        }
        return strMo979a != null ? new vv2(strMo979a) : vv2.f13560b;
    }

    /* JADX INFO: renamed from: U */
    public final synchronized void m5384U() {
        this.f7919l++;
        t00 t00Var = this.f7918k;
        if (t00Var != null) {
            t00Var.m7403a(m5383T());
        }
    }
}
