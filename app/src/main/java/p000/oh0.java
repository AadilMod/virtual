package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class oh0 implements yi0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9038a;

    public /* synthetic */ oh0(int i) {
        this.f9038a = i;
    }

    @Override // p000.e12
    public final Object get() {
        switch (this.f9038a) {
            case 0:
                return new ExecutorC0674ob(Executors.newSingleThreadExecutor(), 4);
            default:
                vh1 vh1Var = new vh1(16);
                HashMap map = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    C0933v1.m7865l("Null flags");
                    return null;
                }
                map.put(nz1.f8776a, new C1094ze(30000L, 86400000L, set));
                if (set == null) {
                    C0933v1.m7865l("Null flags");
                    return null;
                }
                map.put(nz1.f8778c, new C1094ze(1000L, 86400000L, set));
                if (set == null) {
                    C0933v1.m7865l("Null flags");
                    return null;
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(dd2.f2949b)));
                if (setUnmodifiableSet == null) {
                    C0933v1.m7865l("Null flags");
                    return null;
                }
                map.put(nz1.f8777b, new C1094ze(86400000L, 86400000L, setUnmodifiableSet));
                if (map.keySet().size() >= nz1.values().length) {
                    new HashMap();
                    return new C1057ye(vh1Var, map);
                }
                C0933v1.m7860g("Not all priorities have been configured");
                return null;
        }
    }
}
