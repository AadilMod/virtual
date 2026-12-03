package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class fr0 implements ie0 {

    /* JADX INFO: renamed from: a */
    public final Context f4174a;

    /* JADX INFO: renamed from: b */
    public final er0 f4175b;

    /* JADX INFO: renamed from: c */
    public final ae0 f4176c;

    /* JADX INFO: renamed from: d */
    public final Object f4177d = new Object();

    /* JADX INFO: renamed from: e */
    public Handler f4178e;

    /* JADX INFO: renamed from: f */
    public ThreadPoolExecutor f4179f;

    /* JADX INFO: renamed from: m */
    public ThreadPoolExecutor f4180m;

    /* JADX INFO: renamed from: n */
    public dy0 f4181n;

    public fr0(Context context, er0 er0Var) {
        by0.m1241f(context, "Context cannot be null");
        this.f4174a = context.getApplicationContext();
        this.f4175b = er0Var;
        this.f4176c = gr0.f4664d;
    }

    /* JADX INFO: renamed from: a */
    public final void m3134a() {
        synchronized (this.f4177d) {
            try {
                this.f4181n = null;
                Handler handler = this.f4178e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f4178e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f4180m;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f4179f = null;
                this.f4180m = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final pr0 m3135b() {
        try {
            ae0 ae0Var = this.f4176c;
            Context context = this.f4174a;
            er0 er0Var = this.f4175b;
            ae0Var.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{er0Var}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            ug1 ug1VarM2355a = dr0.m2355a(context, Collections.unmodifiableList(arrayList));
            int i = ug1VarM2355a.f12785b;
            if (i != 0) {
                pt1.m6575i(li2.m5066g("fetchFonts failed (", i, ")"));
                return null;
            }
            pr0[] pr0VarArr = (pr0[]) ((List) ug1VarM2355a.f12786c).get(0);
            if (pr0VarArr != null && pr0VarArr.length != 0) {
                return pr0VarArr[0];
            }
            pt1.m6575i("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            C0933v1.m7863j("provider not found", e);
            return null;
        }
    }

    @Override // p000.ie0
    /* JADX INFO: renamed from: d */
    public final void mo3136d(dy0 dy0Var) {
        synchronized (this.f4177d) {
            this.f4181n = dy0Var;
        }
        synchronized (this.f4177d) {
            try {
                if (this.f4181n == null) {
                    return;
                }
                if (this.f4179f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0583lv("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f4180m = threadPoolExecutor;
                    this.f4179f = threadPoolExecutor;
                }
                this.f4179f.execute(new RunnableC0590m1(this, 17));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
