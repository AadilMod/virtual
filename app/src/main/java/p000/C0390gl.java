package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: gl */
/* JADX INFO: loaded from: classes.dex */
public final class C0390gl extends tr0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0889tv f4562a;

    /* JADX INFO: renamed from: c */
    public volatile ak2 f4564c;

    /* JADX INFO: renamed from: d */
    public ak2 f4565d;

    /* JADX INFO: renamed from: e */
    public ak2 f4566e;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f4563b = new AtomicInteger(-2147483647);

    /* JADX INFO: renamed from: f */
    public final C0777qv f4567f = new C0777qv(this, 11);

    public C0390gl(C0427hl c0427hl, InterfaceC0889tv interfaceC0889tv, String str) {
        wx0.m8388l(interfaceC0889tv, "delegate");
        this.f4562a = interfaceC0889tv;
    }

    /* JADX INFO: renamed from: g */
    public static void m3415g(C0390gl c0390gl) {
        synchronized (c0390gl) {
            try {
                if (c0390gl.f4563b.get() != 0) {
                    return;
                }
                ak2 ak2Var = c0390gl.f4565d;
                ak2 ak2Var2 = c0390gl.f4566e;
                c0390gl.f4565d = null;
                c0390gl.f4566e = null;
                if (ak2Var != null) {
                    super.mo1059d(ak2Var);
                }
                if (ak2Var2 != null) {
                    super.mo1057a(ak2Var2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tr0, p000.bi1
    /* JADX INFO: renamed from: a */
    public final void mo1057a(ak2 ak2Var) {
        wx0.m8388l(ak2Var, "status");
        synchronized (this) {
            try {
                if (this.f4563b.get() < 0) {
                    this.f4564c = ak2Var;
                    this.f4563b.addAndGet(Integer.MAX_VALUE);
                } else if (this.f4566e != null) {
                    return;
                }
                if (this.f4563b.get() != 0) {
                    this.f4566e = ak2Var;
                } else {
                    super.mo1057a(ak2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tr0, p000.bi1
    /* JADX INFO: renamed from: d */
    public final void mo1059d(ak2 ak2Var) {
        wx0.m8388l(ak2Var, "status");
        synchronized (this) {
            try {
                if (this.f4563b.get() < 0) {
                    this.f4564c = ak2Var;
                    this.f4563b.addAndGet(Integer.MAX_VALUE);
                    if (this.f4563b.get() != 0) {
                        this.f4565d = ak2Var;
                    } else {
                        super.mo1059d(ak2Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0653nr
    /* JADX INFO: renamed from: e */
    public final InterfaceC0469ir mo3091e(pn1 pn1Var, fn1 fn1Var, C0499jl c0499jl, ay0[] ay0VarArr) {
        InterfaceC0469ir interfaceC0469ir;
        Task taskForException;
        xn0 xn0Var = c0499jl.f6243c;
        if (xn0Var == null) {
            xn0Var = null;
        }
        if (xn0Var == null) {
            return this.f4563b.get() >= 0 ? new ej0(this.f4564c, ay0VarArr) : this.f4562a.mo3091e(pn1Var, fn1Var, c0499jl, ay0VarArr);
        }
        gn1 gn1Var = new gn1(this.f4562a, pn1Var, fn1Var, c0499jl, this.f4567f, ay0VarArr);
        if (this.f4563b.incrementAndGet() > 0) {
            C0390gl c0390gl = (C0390gl) this.f4567f.f11180b;
            if (c0390gl.f4563b.decrementAndGet() == 0) {
                m3415g(c0390gl);
            }
            return new ej0(this.f4564c, ay0VarArr);
        }
        try {
            Task taskM5382S = xn0Var.f14516a.m5382S();
            synchronized (xn0Var.f14517b) {
                taskForException = Tasks.forException(new cm0("AppCheck is not available"));
            }
            Tasks.whenAll((Task<?>[]) new Task[]{taskM5382S, taskForException}).addOnCompleteListener(rh0.f11518b, new v00(taskM5382S, gn1Var, taskForException, 3));
        } catch (Throwable th) {
            gn1Var.m3431a(ak2.f305j.m242h("Credentials should use fail() instead of throwing exceptions").m241g(th));
        }
        synchronized (gn1Var.f4591h) {
            try {
                InterfaceC0469ir interfaceC0469ir2 = gn1Var.f4592i;
                interfaceC0469ir = interfaceC0469ir2;
                if (interfaceC0469ir2 == null) {
                    u60 u60Var = new u60("call_credentials");
                    gn1Var.f4594k = u60Var;
                    gn1Var.f4592i = u60Var;
                    interfaceC0469ir = u60Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC0469ir;
    }

    @Override // p000.tr0
    /* JADX INFO: renamed from: f */
    public final InterfaceC0889tv mo3416f() {
        return this.f4562a;
    }
}
