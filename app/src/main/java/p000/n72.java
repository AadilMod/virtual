package p000;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n72 {

    /* JADX INFO: renamed from: b */
    public static final n72 f8266b = new n72();

    /* JADX INFO: renamed from: a */
    public final HashMap f8267a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static l72 m5566a(t30 t30Var, m72 m72Var) {
        l72 l72Var;
        n72 n72Var = f8266b;
        n72Var.getClass();
        synchronized (t30Var) {
            if (!t30Var.f12226j) {
                t30Var.f12226j = true;
                t30Var.m7415c();
            }
        }
        String str = "https://" + m72Var.f7650a + "/" + m72Var.f7652c;
        synchronized (n72Var.f8267a) {
            try {
                if (!n72Var.f8267a.containsKey(t30Var)) {
                    n72Var.f8267a.put(t30Var, new HashMap());
                }
                Map map = (Map) n72Var.f8267a.get(t30Var);
                if (map.containsKey(str)) {
                    throw new IllegalStateException("createLocalRepo() called for existing repo.");
                }
                l72Var = new l72(t30Var, m72Var);
                map.put(str, l72Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return l72Var;
    }
}
