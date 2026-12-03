package p000;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class gh0 {

    /* JADX INFO: renamed from: b */
    public n43 f4514b;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f4513a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public boolean f4515c = false;

    /* JADX INFO: renamed from: a */
    public abstract gh0 mo1121a(t22 t22Var);

    /* JADX INFO: renamed from: b */
    public abstract f20 mo1122b(C0112cn c0112cn, t22 t22Var);

    /* JADX INFO: renamed from: c */
    public abstract void mo1123c(u30 u30Var);

    /* JADX INFO: renamed from: d */
    public abstract t22 mo1124d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo1125e(gh0 gh0Var);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo1126f(int i);

    /* JADX INFO: renamed from: g */
    public final void m3386g() {
        n43 n43Var;
        boolean z = true;
        if (!this.f4513a.compareAndSet(false, true) || (n43Var = this.f4514b) == null) {
            return;
        }
        synchronized (n43Var.f8210a) {
            try {
                List list = (List) n43Var.f8210a.get(this);
                int i = 0;
                if (list != null) {
                    while (true) {
                        if (i >= list.size()) {
                            i = 0;
                            break;
                        } else {
                            if (list.get(i) == this) {
                                list.remove(i);
                                i = 1;
                                break;
                            }
                            i++;
                        }
                    }
                    if (list.isEmpty()) {
                        n43Var.f8210a.remove(this);
                    }
                }
                if (i == 0 && this.f4515c) {
                    z = false;
                }
                mb1.m5311s(z);
                if (!mo1124d().m7412b()) {
                    gh0 gh0VarMo1121a = mo1121a(t22.m7411a(mo1124d().f12212a));
                    List list2 = (List) n43Var.f8210a.get(gh0VarMo1121a);
                    if (list2 != null) {
                        for (int i2 = 0; i2 < list2.size(); i2++) {
                            if (list2.get(i2) == this) {
                                list2.remove(i2);
                                break;
                            }
                        }
                        if (list2.isEmpty()) {
                            n43Var.f8210a.remove(gh0VarMo1121a);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f4514b = null;
    }
}
