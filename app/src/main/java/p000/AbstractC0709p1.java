package p000;

import com.google.android.gms.tasks.Task;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.Date;
import java.util.HashSet;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: renamed from: p1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0709p1 {

    /* JADX INFO: renamed from: a */
    public o51 f10051a;

    /* JADX INFO: renamed from: b */
    public o51 f10052b;

    /* JADX INFO: renamed from: c */
    public final ao0 f10053c;

    /* JADX INFO: renamed from: d */
    public final pn1 f10054d;

    /* JADX INFO: renamed from: f */
    public final C0980wb f10056f;

    /* JADX INFO: renamed from: g */
    public final EnumC0943vb f10057g;

    /* JADX INFO: renamed from: j */
    public zn0 f10060j;

    /* JADX INFO: renamed from: k */
    public final ii0 f10061k;

    /* JADX INFO: renamed from: l */
    public final mk2 f10062l;

    /* JADX INFO: renamed from: h */
    public lk2 f10058h = lk2.f7319a;

    /* JADX INFO: renamed from: i */
    public long f10059i = 0;

    /* JADX INFO: renamed from: e */
    public final RunnableC0479j1 f10055e = new RunnableC0479j1(this, 0);

    public AbstractC0709p1(ao0 ao0Var, pn1 pn1Var, C0980wb c0980wb, EnumC0943vb enumC0943vb, EnumC0943vb enumC0943vb2, mk2 mk2Var) {
        this.f10053c = ao0Var;
        this.f10054d = pn1Var;
        this.f10056f = c0980wb;
        this.f10057g = enumC0943vb2;
        this.f10062l = mk2Var;
        this.f10061k = new ii0(c0980wb, enumC0943vb);
    }

    /* JADX INFO: renamed from: a */
    public final void m6375a(lk2 lk2Var, ak2 ak2Var) {
        ii0 ii0Var = this.f10061k;
        iw2.m4271v(m6378d(), "Only started streams should be closed.", new Object[0]);
        lk2 lk2Var2 = lk2.f7323e;
        iw2.m4271v(lk2Var == lk2Var2 || ak2Var.m240f(), "Can't provide an error when not in an error state.", new Object[0]);
        this.f10056f.m8224e();
        HashSet hashSet = z30.f15232d;
        ak2Var.getClass();
        Throwable th = ak2Var.f314c;
        if (th instanceof SSLHandshakeException) {
            th.getMessage().contains("no ciphers available");
        }
        o51 o51Var = this.f10052b;
        if (o51Var != null) {
            o51Var.m5795q();
            this.f10052b = null;
        }
        o51 o51Var2 = this.f10051a;
        if (o51Var2 != null) {
            o51Var2.m5795q();
            this.f10051a = null;
        }
        o51 o51Var3 = ii0Var.f5582f;
        if (o51Var3 != null) {
            o51Var3.m5795q();
            ii0Var.f5582f = null;
        }
        this.f10059i++;
        zj2 zj2Var = ak2Var.f312a;
        if (zj2Var == zj2.OK) {
            ii0Var.f5580d = 0L;
        } else if (zj2Var == zj2.RESOURCE_EXHAUSTED) {
            xx0.m8677e(1, getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", Integer.valueOf(System.identityHashCode(this)));
            ii0Var.f5580d = ii0Var.f5579c;
        } else if (zj2Var == zj2.UNAUTHENTICATED && this.f10058h != lk2.f7322d) {
            ao0 ao0Var = this.f10053c;
            mm0 mm0Var = ao0Var.f889b;
            synchronized (mm0Var) {
                mm0Var.f7920m = true;
            }
            synchronized (ao0Var.f890c) {
            }
        } else if (zj2Var == zj2.UNAVAILABLE && ((th instanceof UnknownHostException) || (th instanceof ConnectException))) {
            ii0Var.f5579c = 10000L;
        }
        if (lk2Var != lk2Var2) {
            xx0.m8677e(1, getClass().getSimpleName(), "(%x) Performing stream teardown", Integer.valueOf(System.identityHashCode(this)));
            mo3969h();
        }
        if (this.f10060j != null) {
            if (ak2Var.m240f()) {
                xx0.m8677e(1, getClass().getSimpleName(), "(%x) Closing stream client-side", Integer.valueOf(System.identityHashCode(this)));
                try {
                    this.f10060j.mo4979b();
                } catch (IllegalStateException e) {
                    xx0.m8677e(1, getClass().getSimpleName(), "(%x) Closing stream client-side result in exception: [%s]", Integer.valueOf(System.identityHashCode(this)), e);
                }
            }
            this.f10060j = null;
        }
        this.f10058h = lk2Var;
        this.f10062l.mo1317b(ak2Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m6376b() {
        iw2.m4271v(!m6378d(), "Can only inhibit backoff after in a stopped state", new Object[0]);
        this.f10056f.m8224e();
        this.f10058h = lk2.f7319a;
        this.f10061k.f5580d = 0L;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6377c() {
        this.f10056f.m8224e();
        lk2 lk2Var = this.f10058h;
        return lk2Var == lk2.f7321c || lk2Var == lk2.f7322d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m6378d() {
        this.f10056f.m8224e();
        lk2 lk2Var = this.f10058h;
        return lk2Var == lk2.f7320b || lk2Var == lk2.f7324f || m6377c();
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo3946e(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract void mo3947f(Object obj);

    /* JADX INFO: renamed from: g */
    public void mo3968g() {
        this.f10056f.m8224e();
        char c = 1;
        int i = 0;
        iw2.m4271v(this.f10060j == null, "Last call still set", new Object[0]);
        iw2.m4271v(this.f10052b == null, "Idle timer still set", new Object[0]);
        lk2 lk2Var = this.f10058h;
        lk2 lk2Var2 = lk2.f7323e;
        if (lk2Var != lk2Var2) {
            iw2.m4271v(lk2Var == lk2.f7319a, "Already started", new Object[0]);
            d10 d10Var = new d10(this, new C0444i1(this, this.f10059i, i));
            AbstractC0772qq[] abstractC0772qqArr = {null};
            ao0 ao0Var = this.f10053c;
            C0865t7 c0865t7 = ao0Var.f891d;
            Task taskContinueWithTask = ((Task) c0865t7.f12272a).continueWithTask(((C0980wb) c0865t7.f12273b).f13803a, new C0058b5(13, c0865t7, this.f10054d));
            taskContinueWithTask.addOnCompleteListener(ao0Var.f888a.f13803a, new v00(ao0Var, abstractC0772qqArr, d10Var, 4));
            this.f10060j = new zn0(ao0Var, abstractC0772qqArr, taskContinueWithTask);
            this.f10058h = lk2.f7320b;
            return;
        }
        iw2.m4271v(lk2Var == lk2Var2, "Should only perform backoff in an error state", new Object[0]);
        this.f10058h = lk2.f7324f;
        RunnableC0407h1 runnableC0407h1 = new RunnableC0407h1(this, c == true ? 1 : 0);
        ii0 ii0Var = this.f10061k;
        o51 o51Var = ii0Var.f5582f;
        if (o51Var != null) {
            o51Var.m5795q();
            ii0Var.f5582f = null;
        }
        long jRandom = ii0Var.f5580d + ((long) ((Math.random() - 0.5d) * ii0Var.f5580d));
        long jMax = Math.max(0L, new Date().getTime() - ii0Var.f5581e);
        long jMax2 = Math.max(0L, jRandom - jMax);
        if (ii0Var.f5580d > 0) {
            xx0.m8677e(1, ii0.class.getSimpleName(), "Backing off for %d ms (base delay: %d ms, delay with jitter: %d ms, last attempt: %d ms ago)", Long.valueOf(jMax2), Long.valueOf(ii0Var.f5580d), Long.valueOf(jRandom), Long.valueOf(jMax));
        }
        ii0Var.f5582f = ii0Var.f5577a.m8221b(ii0Var.f5578b, jMax2, new RunnableC0553l1(28, ii0Var, runnableC0407h1));
        long j = (long) (ii0Var.f5580d * 1.5d);
        ii0Var.f5580d = j;
        if (j < 1000) {
            ii0Var.f5580d = 1000L;
        } else {
            long j2 = ii0Var.f5579c;
            if (j > j2) {
                ii0Var.f5580d = j2;
            }
        }
        ii0Var.f5579c = 60000L;
    }

    /* JADX INFO: renamed from: i */
    public final void m6379i(kw0 kw0Var) {
        this.f10056f.m8224e();
        xx0.m8677e(1, getClass().getSimpleName(), "(%x) Stream sending: %s", Integer.valueOf(System.identityHashCode(this)), kw0Var);
        o51 o51Var = this.f10052b;
        if (o51Var != null) {
            o51Var.m5795q();
            this.f10052b = null;
        }
        this.f10060j.mo4981d(kw0Var);
    }

    /* JADX INFO: renamed from: h */
    public void mo3969h() {
    }
}
