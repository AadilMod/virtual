package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class az0 implements Handler.Callback {

    /* JADX INFO: renamed from: o */
    public static final Status f1047o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: p */
    public static final Status f1048p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: q */
    public static final Object f1049q = new Object();

    /* JADX INFO: renamed from: r */
    public static az0 f1050r;

    /* JADX INFO: renamed from: a */
    public long f1051a;

    /* JADX INFO: renamed from: b */
    public boolean f1052b;

    /* JADX INFO: renamed from: c */
    public rp2 f1053c;

    /* JADX INFO: renamed from: d */
    public b73 f1054d;

    /* JADX INFO: renamed from: e */
    public final Context f1055e;

    /* JADX INFO: renamed from: f */
    public final wy0 f1056f;

    /* JADX INFO: renamed from: g */
    public final sy2 f1057g;

    /* JADX INFO: renamed from: h */
    public final AtomicInteger f1058h;

    /* JADX INFO: renamed from: i */
    public final AtomicInteger f1059i;

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap f1060j;

    /* JADX INFO: renamed from: k */
    public final C1016xa f1061k;

    /* JADX INFO: renamed from: l */
    public final C1016xa f1062l;

    /* JADX INFO: renamed from: m */
    public final a73 f1063m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f1064n;

    public az0(Context context, Looper looper) {
        wy0 wy0Var = wy0.f14149e;
        this.f1051a = 10000L;
        this.f1052b = false;
        this.f1058h = new AtomicInteger(1);
        this.f1059i = new AtomicInteger(0);
        this.f1060j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f1061k = new C1016xa(0);
        this.f1062l = new C1016xa(0);
        this.f1064n = true;
        this.f1055e = context;
        a73 a73Var = new a73(looper, this);
        Looper.getMainLooper();
        this.f1063m = a73Var;
        this.f1056f = wy0Var;
        this.f1057g = new sy2(9);
        PackageManager packageManager = context.getPackageManager();
        if (e20.f3302i == null) {
            e20.f3302i = Boolean.valueOf(e20.m2509B() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (e20.f3302i.booleanValue()) {
            this.f1064n = false;
        }
        a73Var.sendMessage(a73Var.obtainMessage(6));
    }

    /* JADX INFO: renamed from: a */
    public static void m793a() {
        synchronized (f1049q) {
            try {
                az0 az0Var = f1050r;
                if (az0Var != null) {
                    az0Var.f1059i.incrementAndGet();
                    a73 a73Var = az0Var.f1063m;
                    a73Var.sendMessageAtFrontOfQueue(a73Var.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Status m794c(C0864t6 c0864t6, C0926uv c0926uv) {
        String str = (String) c0864t6.f12258b.f1600c;
        String strValueOf = String.valueOf(c0926uv);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(strValueOf);
        return new Status(17, sb.toString(), c0926uv.f13009c, c0926uv);
    }

    /* JADX INFO: renamed from: d */
    public static az0 m795d(Context context) {
        az0 az0Var;
        HandlerThread handlerThread;
        synchronized (f1049q) {
            if (f1050r == null) {
                synchronized (jn3.f6282g) {
                    try {
                        handlerThread = jn3.f6284i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            jn3.f6284i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = jn3.f6284i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = wy0.f14148d;
                f1050r = new az0(applicationContext, looper);
            }
            az0Var = f1050r;
        }
        return az0Var;
    }

    /* JADX INFO: renamed from: b */
    public final v53 m796b(uy0 uy0Var) {
        C0864t6 c0864t6 = uy0Var.f13049f;
        ConcurrentHashMap concurrentHashMap = this.f1060j;
        v53 v53Var = (v53) concurrentHashMap.get(c0864t6);
        if (v53Var == null) {
            v53Var = new v53(this, uy0Var);
            concurrentHashMap.put(c0864t6, v53Var);
        }
        if (v53Var.f13169b.mo4964c()) {
            this.f1062l.add(c0864t6);
        }
        v53Var.m7919n();
        return v53Var;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m797e() {
        int i;
        if (this.f1052b) {
            return false;
        }
        ka2 ka2Var = (ka2) ja2.m4419w().f6097b;
        if (ka2Var != null && !ka2Var.f6703b) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.f1057g.f12164b;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(203400000, -1);
        }
        return i == -1 || i == 0;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m798f(C0926uv c0926uv, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        wy0 wy0Var = this.f1056f;
        Context context = this.f1055e;
        wy0Var.getClass();
        synchronized (k61.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                Context context2 = k61.f6609a;
                if (context2 == null || (bool = k61.f6610b) == null || context2 != applicationContext) {
                    k61.f6610b = null;
                    if (e20.m2509B()) {
                        k61.f6610b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                    } else {
                        try {
                            context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                            k61.f6610b = Boolean.TRUE;
                        } catch (ClassNotFoundException unused) {
                            k61.f6610b = Boolean.FALSE;
                        }
                    }
                    k61.f6609a = applicationContext;
                    zBooleanValue = k61.f6610b.booleanValue();
                } else {
                    zBooleanValue = bool.booleanValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zBooleanValue) {
            return false;
        }
        int i2 = c0926uv.f13008b;
        if (i2 == 0 || (activity = c0926uv.f13009c) == null) {
            Intent intentM8697a = wy0Var.m8697a(i2, context, null);
            activity = intentM8697a != null ? PendingIntent.getActivity(context, 0, intentM8697a, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i3 = c0926uv.f13008b;
        int i4 = GoogleApiActivity.f1885b;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        wy0Var.m8411g(context, i3, PendingIntent.getActivity(context, 0, intent, v63.f13189a | 134217728));
        Integer num = c0926uv.f13011e;
        s53 s53Var = new s53(num == null ? -1 : num.intValue(), c0926uv.f13008b, System.currentTimeMillis(), context.getPackageName(), false);
        if (wy0Var.f14150c == null) {
            wy0Var.f14150c = new b73(context, b73.f1186l, InterfaceC0521k6.f6602g, ty0.f12569c);
        }
        b73 b73Var = wy0Var.f14150c;
        b73Var.getClass();
        C0497jj c0497jjM6286a = op2.m6286a();
        c0497jjM6286a.f6221e = new rj0[]{r43.f11363d};
        c0497jjM6286a.f6219c = false;
        c0497jjM6286a.f6220d = new wz1(s53Var, 10);
        b73Var.m7851b(2, c0497jjM6286a.m4487a());
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m799g(C0926uv c0926uv, int i) {
        if (m798f(c0926uv, i)) {
            return;
        }
        a73 a73Var = this.f1063m;
        a73Var.sendMessage(a73Var.obtainMessage(5, i, 0, c0926uv));
    }

    /* JADX WARN: Code duplicated, block: B:173:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:177:0x040b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0417  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v13 v53, still in use, count: 2, list:
          (r4v13 v53) from 0x03bc: IGET (r4v13 v53) A[WRAPPED] (LINE:957) v53.g int
          (r4v13 v53) from 0x03c2: PHI (r4 I:??) = (r4v10 v53), (r4v13 v53) binds: [B:171:0x03c1, B:226:0x03c2] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r20) {
        /*
            Method dump skipped, instruction units count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.az0.handleMessage(android.os.Message):boolean");
    }
}
