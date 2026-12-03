package p000;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class pi2 implements j20, i20 {

    /* JADX INFO: renamed from: a */
    public final i40 f10342a;

    /* JADX INFO: renamed from: b */
    public final k40 f10343b;

    /* JADX INFO: renamed from: c */
    public volatile int f10344c;

    /* JADX INFO: renamed from: d */
    public volatile b20 f10345d;

    /* JADX INFO: renamed from: e */
    public volatile Object f10346e;

    /* JADX INFO: renamed from: f */
    public volatile do1 f10347f;

    /* JADX INFO: renamed from: m */
    public volatile c20 f10348m;

    public pi2(i40 i40Var, k40 k40Var) {
        this.f10342a = i40Var;
        this.f10343b = k40Var;
    }

    @Override // p000.i20
    /* JADX INFO: renamed from: a */
    public final void mo3954a(na1 na1Var, Exception exc, h20 h20Var, int i) {
        this.f10343b.mo3954a(na1Var, exc, h20Var, this.f10347f.f3091c.mo252g());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    @Override // p000.j20
    /* JADX INFO: renamed from: b */
    public final boolean mo876b() {
        boolean z;
        if (this.f10346e == null) {
            if (this.f10345d != null) {
            }
            this.f10345d = null;
            this.f10347f = null;
            z = false;
            while (!z) {
                ArrayList arrayListM3964b = this.f10342a.m3964b();
                int i = this.f10344c;
                this.f10344c = i + 1;
                this.f10347f = (do1) arrayListM3964b.get(i);
                if (this.f10347f == null) {
                }
            }
            return z;
        }
        Object obj = this.f10346e;
        this.f10346e = null;
        try {
            if (m6496d(obj)) {
                if (this.f10345d != null || !this.f10345d.mo876b()) {
                    this.f10345d = null;
                    this.f10347f = null;
                    z = false;
                    while (!z && this.f10344c < this.f10342a.m3964b().size()) {
                        ArrayList arrayListM3964b2 = this.f10342a.m3964b();
                        int i2 = this.f10344c;
                        this.f10344c = i2 + 1;
                        this.f10347f = (do1) arrayListM3964b2.get(i2);
                        if (this.f10347f == null && (this.f10342a.f5372p.m7464a(this.f10347f.f3091c.mo252g()) || this.f10342a.m3965c(this.f10347f.f3091c.mo249a()) != null)) {
                            this.f10347f.f3091c.mo251e(this.f10342a.f5371o, new ev1(22, this, this.f10347f, false));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException unused) {
            Log.isLoggable("SourceGenerator", 3);
        }
        return true;
    }

    @Override // p000.i20
    /* JADX INFO: renamed from: c */
    public final void mo3955c(na1 na1Var, Object obj, h20 h20Var, int i, na1 na1Var2) {
        this.f10343b.mo3955c(na1Var, obj, h20Var, this.f10347f.f3091c.mo252g(), na1Var);
    }

    @Override // p000.j20
    public final void cancel() {
        do1 do1Var = this.f10347f;
        if (do1Var != null) {
            do1Var.f3091c.cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6496d(Object obj) throws Throwable {
        Throwable th;
        int i = sf1.f11944a;
        SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            p20 p20VarM5558g = this.f10342a.f5359c.m2866a().m5558g(obj);
            Object objMo1495i = p20VarM5558g.mo1495i();
            qf0 qf0VarM3966d = this.f10342a.m3966d(objMo1495i);
            o51 o51Var = new o51(qf0VarM3966d, objMo1495i, this.f10342a.f5365i, 16);
            na1 na1Var = this.f10347f.f3089a;
            i40 i40Var = this.f10342a;
            c20 c20Var = new c20(na1Var, i40Var.f5370n);
            s90 s90VarM3943a = i40Var.f5364h.m3943a();
            s90VarM3943a.mo1001f(c20Var, o51Var);
            if (Log.isLoggable("SourceGenerator", 2)) {
                c20Var.toString();
                obj.toString();
                qf0VarM3966d.toString();
                SystemClock.elapsedRealtimeNanos();
            }
            if (s90VarM3943a.mo1002g(c20Var) != null) {
                this.f10348m = c20Var;
                this.f10345d = new b20(Collections.singletonList(this.f10347f.f3089a), this.f10342a, this);
                this.f10347f.f3091c.mo250d();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f10348m);
                obj.toString();
            }
            try {
                this.f10343b.mo3955c(this.f10347f.f3089a, p20VarM5558g.mo1495i(), this.f10347f.f3091c, this.f10347f.f3091c.mo252g(), this.f10347f.f3089a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f10347f.f3091c.mo250d();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
