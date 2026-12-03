package p000;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: jl */
/* JADX INFO: loaded from: classes.dex */
public final class C0499jl {

    /* JADX INFO: renamed from: i */
    public static final C0499jl f6240i;

    /* JADX INFO: renamed from: a */
    public final d40 f6241a;

    /* JADX INFO: renamed from: b */
    public final Executor f6242b;

    /* JADX INFO: renamed from: c */
    public final xn0 f6243c;

    /* JADX INFO: renamed from: d */
    public final Object[][] f6244d;

    /* JADX INFO: renamed from: e */
    public final List f6245e;

    /* JADX INFO: renamed from: f */
    public final Boolean f6246f;

    /* JADX INFO: renamed from: g */
    public final Integer f6247g;

    /* JADX INFO: renamed from: h */
    public final Integer f6248h;

    static {
        C0463il c0463il = new C0463il();
        c0463il.f5646d = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        c0463il.f5647e = Collections.EMPTY_LIST;
        f6240i = new C0499jl(c0463il);
    }

    public C0499jl(C0463il c0463il) {
        this.f6241a = (d40) c0463il.f5643a;
        this.f6242b = (Executor) c0463il.f5644b;
        this.f6243c = (xn0) c0463il.f5645c;
        this.f6244d = (Object[][]) c0463il.f5646d;
        this.f6245e = (List) c0463il.f5647e;
        this.f6246f = (Boolean) c0463il.f5648f;
        this.f6247g = (Integer) c0463il.f5649g;
        this.f6248h = (Integer) c0463il.f5650h;
    }

    /* JADX INFO: renamed from: c */
    public static C0463il m4493c(C0499jl c0499jl) {
        C0463il c0463il = new C0463il();
        c0463il.f5643a = c0499jl.f6241a;
        c0463il.f5644b = c0499jl.f6242b;
        c0463il.f5645c = c0499jl.f6243c;
        c0463il.f5646d = c0499jl.f6244d;
        c0463il.f5647e = c0499jl.f6245e;
        c0463il.f5648f = c0499jl.f6246f;
        c0463il.f5649g = c0499jl.f6247g;
        c0463il.f5650h = c0499jl.f6248h;
        return c0463il;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4494a(mg3 mg3Var) {
        wx0.m8388l(mg3Var, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.f6244d;
            if (i >= objArr.length) {
                return null;
            }
            Object[] objArr2 = objArr[i];
            if (mg3Var == objArr2[0]) {
                return objArr2[1];
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4495b() {
        return Boolean.TRUE.equals(this.f6246f);
    }

    /* JADX INFO: renamed from: d */
    public final C0499jl m4496d(mg3 mg3Var, Object obj) {
        Object[][] objArr;
        wx0.m8388l(mg3Var, "key");
        C0463il c0463ilM4493c = m4493c(this);
        int i = 0;
        while (true) {
            objArr = this.f6244d;
            if (i >= objArr.length) {
                i = -1;
                break;
            }
            if (mg3Var == objArr[i][0]) {
                break;
            }
            i++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length + (i == -1 ? 1 : 0), 2);
        c0463ilM4493c.f5646d = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        Object[][] objArr3 = (Object[][]) c0463ilM4493c.f5646d;
        if (i == -1) {
            objArr3[objArr.length] = new Object[]{mg3Var, obj};
        } else {
            objArr3[i] = new Object[]{mg3Var, obj};
        }
        return new C0499jl(c0463ilM4493c);
    }

    public final String toString() {
        y90 y90VarM8980u = yx0.m8980u(this);
        y90VarM8980u.m8760d(this.f6241a, "deadline");
        y90VarM8980u.m8760d(null, "authority");
        y90VarM8980u.m8760d(this.f6243c, "callCredentials");
        Executor executor = this.f6242b;
        y90VarM8980u.m8760d(executor != null ? executor.getClass() : null, "executor");
        y90VarM8980u.m8760d(null, "compressorName");
        y90VarM8980u.m8760d(Arrays.deepToString(this.f6244d), "customOptions");
        y90VarM8980u.m8762g("waitForReady", m4495b());
        y90VarM8980u.m8760d(this.f6247g, "maxInboundMessageSize");
        y90VarM8980u.m8760d(this.f6248h, "maxOutboundMessageSize");
        y90VarM8980u.m8760d(null, "onReadyThreshold");
        y90VarM8980u.m8760d(this.f6245e, "streamTracerFactories");
        return y90VarM8980u.toString();
    }
}
