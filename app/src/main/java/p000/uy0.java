package p000;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class uy0 {

    /* JADX INFO: renamed from: a */
    public final Context f13044a;

    /* JADX INFO: renamed from: b */
    public final String f13045b;

    /* JADX INFO: renamed from: c */
    public final ja2 f13046c;

    /* JADX INFO: renamed from: d */
    public final C0097c8 f13047d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0521k6 f13048e;

    /* JADX INFO: renamed from: f */
    public final C0864t6 f13049f;

    /* JADX INFO: renamed from: g */
    public final Looper f13050g;

    /* JADX INFO: renamed from: h */
    public final int f13051h;

    /* JADX INFO: renamed from: i */
    public final x53 f13052i;

    /* JADX INFO: renamed from: j */
    public final ae0 f13053j;

    /* JADX INFO: renamed from: k */
    public final az0 f13054k;

    public uy0(Context context, C0097c8 c0097c8, InterfaceC0521k6 interfaceC0521k6, ty0 ty0Var) {
        do0.m2307j(context, "Null context is not permitted.");
        do0.m2307j(c0097c8, "Api must not be null.");
        do0.m2307j(ty0Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        do0.m2307j(applicationContext, "The provided context did not have an application context.");
        this.f13044a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String strM2882b = (i < 30 || i < 30) ? null : AbstractC0334f2.m2882b(context);
        this.f13045b = strM2882b;
        this.f13046c = i >= 31 ? new ja2(context.getAttributionSource(), 9) : null;
        this.f13047d = c0097c8;
        this.f13048e = interfaceC0521k6;
        this.f13050g = ty0Var.f12571b;
        this.f13049f = new C0864t6(c0097c8, interfaceC0521k6, strM2882b);
        this.f13052i = new x53(this);
        az0 az0VarM795d = az0.m795d(applicationContext);
        this.f13054k = az0VarM795d;
        this.f13051h = az0VarM795d.f1058h.getAndIncrement();
        this.f13053j = ty0Var.f12570a;
        a73 a73Var = az0VarM795d.f1063m;
        a73Var.sendMessage(a73Var.obtainMessage(7, this));
    }

    /* JADX INFO: renamed from: a */
    public final o51 m7850a() {
        o51 o51Var = new o51(13);
        Set set = Collections.EMPTY_SET;
        if (((C1016xa) o51Var.f8859b) == null) {
            o51Var.f8859b = new C1016xa(0);
        }
        ((C1016xa) o51Var.f8859b).addAll(set);
        Context context = this.f13044a;
        o51Var.f8861d = context.getClass().getName();
        o51Var.f8860c = context.getPackageName();
        return o51Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX INFO: renamed from: b */
    public final Task m7851b(int i, f63 f63Var) {
        y53 y53Var;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ae0 ae0Var = this.f13053j;
        az0 az0Var = this.f13054k;
        az0Var.getClass();
        int i2 = f63Var.f9907c;
        if (i2 != 0) {
            C0864t6 c0864t6 = this.f13049f;
            if (az0Var.m797e()) {
                ka2 ka2Var = (ka2) ja2.m4419w().f6097b;
                boolean z = true;
                if (ka2Var != null) {
                    if (ka2Var.f6703b) {
                        boolean z2 = ka2Var.f6704c;
                        v53 v53Var = (v53) az0Var.f1060j.get(c0864t6);
                        if (v53Var != null) {
                            Object obj = v53Var.f13169b;
                            if (obj instanceof AbstractC0679og) {
                                AbstractC0679og abstractC0679og = (AbstractC0679og) obj;
                                if (abstractC0679og.f9013v == null || abstractC0679og.m5871n()) {
                                    z = z2;
                                } else {
                                    C1037xv c1037xvM8740a = y53.m8740a(v53Var, abstractC0679og, i2);
                                    if (c1037xvM8740a != null) {
                                        v53Var.f13179l++;
                                        z = c1037xvM8740a.f14593c;
                                    }
                                }
                            }
                        } else {
                            z = z2;
                        }
                    }
                    y53Var = null;
                }
                y53Var = new y53(az0Var, i2, c0864t6, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                y53Var = null;
            }
            if (y53Var != null) {
                Task task = taskCompletionSource.getTask();
                a73 a73Var = az0Var.f1063m;
                Objects.requireNonNull(a73Var);
                task.addOnCompleteListener(new ExecutorC0674ob(a73Var, 3), y53Var);
            }
        }
        d63 d63Var = new d63(new p63(i, f63Var, taskCompletionSource, ae0Var), az0Var.f1059i.get(), this);
        a73 a73Var2 = az0Var.f1063m;
        a73Var2.sendMessage(a73Var2.obtainMessage(4, d63Var));
        return taskCompletionSource.getTask();
    }
}
