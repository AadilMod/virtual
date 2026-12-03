package p000;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y81 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ ha1[] f14786d = {new g02(AbstractC0573ll.NO_RECEIVER, y81.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0)};

    /* JADX INFO: renamed from: a */
    public final String f14787a;

    /* JADX INFO: renamed from: b */
    public final ThreadLocal f14788b;

    /* JADX INFO: renamed from: c */
    public final my0 f14789c;

    public y81(Context context, String str) {
        my0 my0Var;
        context.getClass();
        this.f14787a = str;
        this.f14788b = new ThreadLocal();
        int i = 0;
        b02 b02Var = new b02(new w81(this, i));
        w81 w81Var = new w81(this, 1);
        q50 q50Var = ja0.f6084a;
        c50 c50Var = c50.f1570c;
        tm2 tm2Var = new tm2();
        c50Var.getClass();
        C0585lx c0585lxM7883a = v41.m7883a(ay0.m745L(c50Var, tm2Var));
        jb1 jb1Var = new jb1(str, b02Var, w81Var, c0585lxM7883a);
        f14786d[0].getClass();
        my0 my0Var2 = (my0) jb1Var.f6109c;
        if (my0Var2 == null) {
            synchronized (jb1Var.f6108b) {
                try {
                    if (((my0) jb1Var.f6109c) == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        s30 s30Var = new s30(new kl0(new jl0(1, new yy1(applicationContext, jb1Var, 0))), AbstractC0694on.m6243i(new k20((List) w81Var.invoke(applicationContext), null, i)), b02Var, c0585lxM7883a);
                        int i2 = 27;
                        jb1Var.f6109c = new my0(new my0(s30Var, i2), i2);
                    }
                    my0Var = (my0) jb1Var.f6109c;
                    my0Var.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            my0Var2 = my0Var;
        }
        this.f14789c = my0Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m8757a(vt0 vt0Var) {
    }

    /* JADX INFO: renamed from: b */
    public final Object m8758b(zy1 zy1Var, Long l) {
        zy1Var.getClass();
        return xx0.m8687q(new C0575ln(this, zy1Var, (Object) l, (InterfaceC0659nx) null));
    }
}
