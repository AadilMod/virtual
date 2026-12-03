package p000;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class wg0 implements km2, s12 {

    /* JADX INFO: renamed from: a */
    public final HashMap f13871a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f13872b;

    /* JADX INFO: renamed from: c */
    public final wt2 f13873c;

    public wg0() {
        wt2 wt2Var = wt2.f14088a;
        this.f13871a = new HashMap();
        this.f13872b = new ArrayDeque();
        this.f13873c = wt2Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m8261a(C0933v1 c0933v1) {
        wt2 wt2Var = this.f13873c;
        synchronized (this) {
            try {
                wt2Var.getClass();
                if (!this.f13871a.containsKey(e20.class)) {
                    this.f13871a.put(e20.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f13871a.get(e20.class)).put(c0933v1, wt2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
