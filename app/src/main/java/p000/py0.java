package p000;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class py0 extends AbstractC0679og implements InterfaceC0558l6 {

    /* JADX INFO: renamed from: y */
    public final Set f10588y;

    /* JADX WARN: Illegal instructions before constructor call */
    public py0(Context context, Looper looper, int i, C0359fr c0359fr, yy0 yy0Var, zy0 zy0Var, int i2) {
        synchronized (jn3.f6282g) {
            try {
                if (jn3.f6283h == null) {
                    jn3.f6283h = new jn3(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        jn3 jn3Var = jn3.f6283h;
        Object obj = wy0.f14148d;
        do0.m2306i(yy0Var);
        do0.m2306i(zy0Var);
        super(context, looper, jn3Var, i, new s82(yy0Var), new z42(zy0Var), c0359fr.f4171d);
        Set set = c0359fr.f4169b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                C0933v1.m7860g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.f10588y = set;
    }
}
