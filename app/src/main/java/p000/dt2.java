package p000;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class dt2 {

    /* JADX INFO: renamed from: e */
    public static volatile x10 f3176e;

    /* JADX INFO: renamed from: a */
    public final vh1 f3177a;

    /* JADX INFO: renamed from: b */
    public final vh1 f3178b;

    /* JADX INFO: renamed from: c */
    public final r50 f3179c;

    /* JADX INFO: renamed from: d */
    public final C0640ne f3180d;

    public dt2(vh1 vh1Var, vh1 vh1Var2, r50 r50Var, C0640ne c0640ne, if2 if2Var) {
        this.f3177a = vh1Var;
        this.f3178b = vh1Var2;
        this.f3179c = r50Var;
        this.f3180d = c0640ne;
        ((Executor) if2Var.f5506b).execute(new kg2(if2Var, 6));
    }

    /* JADX INFO: renamed from: a */
    public static dt2 m2392a() {
        x10 x10Var = f3176e;
        if (x10Var != null) {
            return (dt2) x10Var.f14197f.get();
        }
        C0933v1.m7860g("Not initialized!");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m2393b(Context context) {
        if (f3176e == null) {
            synchronized (dt2.class) {
                try {
                    if (f3176e == null) {
                        w10 w10Var = new w10();
                        context.getClass();
                        w10Var.f13677b = context;
                        f3176e = w10Var.m8118e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final bt2 m2394c(C0280dl c0280dl) {
        Set setUnmodifiableSet = c0280dl instanceof C0280dl ? Collections.unmodifiableSet(C0280dl.f3030d) : Collections.singleton(new uf0("proto"));
        o51 o51VarM1383a = C0104cf.m1383a();
        c0280dl.getClass();
        o51VarM1383a.f8859b = "cct";
        String str = c0280dl.f3033a;
        String str2 = c0280dl.f3034b;
        if (str2 == null) {
            str2 = "";
        }
        o51VarM1383a.f8860c = hl0.m3743h("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        return new bt2(setUnmodifiableSet, o51VarM1383a.m5793o(), this);
    }
}
