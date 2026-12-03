package p000;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: p */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0707p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10038a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10039b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10040c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f10041d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f10042e;

    public RunnableC0707p(View view, d23 d23Var, sy2 sy2Var, ValueAnimator valueAnimator) {
        this.f10038a = 7;
        this.f10039b = view;
        this.f10040c = d23Var;
        this.f10041d = sy2Var;
        this.f10042e = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 4;
        int i2 = 0;
        switch (this.f10038a) {
            case 0:
                ((qt1) this.f10042e).m6846e((ak2) this.f10039b, (EnumC0505jr) this.f10040c, (fn1) this.f10041d);
                return;
            case 1:
                ViewOnKeyListenerC0954vm viewOnKeyListenerC0954vm = (ViewOnKeyListenerC0954vm) ((w73) this.f10042e).f13766a;
                hl1 hl1Var = (hl1) this.f10040c;
                C0917um c0917um = (C0917um) this.f10039b;
                if (c0917um != null) {
                    viewOnKeyListenerC0954vm.f13424F = true;
                    c0917um.f12873b.m2758c(false);
                    viewOnKeyListenerC0954vm.f13424F = false;
                }
                if (hl1Var.isEnabled() && hl1Var.hasSubMenu()) {
                    ((el1) this.f10041d).m2772q(hl1Var, null, 4);
                    return;
                }
                return;
            case 2:
                y30 y30Var = (y30) this.f10042e;
                l72 l72Var = y30Var.f14708a;
                iw1 iw1Var = y30Var.f14709b;
                C0363fv c0363fv = (C0363fv) this.f10039b;
                f41 f41Var = c0363fv.f4220a;
                mw2 mw2Var = (mw2) ((xv1) this.f10040c).f14600b;
                Map map = (Map) this.f10041d;
                s31 s31Var = l72Var.f7107k;
                s31 s31Var2 = l72Var.f7105i;
                if (s31Var2.m7184K()) {
                    s31Var2.m7205p("update: " + iw1Var, null, new Object[0]);
                }
                if (s31Var.m7184K()) {
                    s31Var.m7205p("update: " + iw1Var + " " + map, null, new Object[0]);
                }
                if (f41Var.isEmpty()) {
                    if (s31Var2.m7184K()) {
                        s31Var2.m7205p("update called with no changes. No-op", null, new Object[0]);
                    }
                    l72Var.m4990f(mw2Var, null, iw1Var);
                    return;
                }
                C0363fv c0363fvM2468u = dy0.m2468u(c0363fv, l72Var.f7110n, iw1Var, dy0.m2457h(l72Var.f7098b));
                long j = l72Var.f7108l;
                l72Var.f7108l = j + 1;
                do2 do2Var = l72Var.f7110n;
                l72Var.m4993i((List) do2Var.f3098g.m8922a(new yn2(do2Var, true, iw1Var, c0363fv, j, c0363fvM2468u, 1)));
                l72Var.f7099c.m3179e("m", iw1Var.m4220a(), map, null, new i72(l72Var, iw1Var, j, mw2Var, 0));
                Iterator it = f41Var.iterator();
                while (it.hasNext()) {
                    l72Var.m4995k(l72Var.m4988a(iw1Var.m4222q((iw1) ((Map.Entry) it.next()).getKey())));
                }
                return;
            case 3:
                ((t60) this.f10042e).f12261a.mo2837j((ak2) this.f10039b, (EnumC0505jr) this.f10040c, (fn1) this.f10041d);
                return;
            case 4:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f10040c;
                l72 l72Var2 = (l72) this.f10042e;
                do2 do2Var2 = l72Var2.f7110n;
                t30 t30Var = l72Var2.f7104h;
                y30 y30Var2 = (y30) this.f10039b;
                l72 l72Var3 = y30Var2.f14708a;
                iw1 iw1Var2 = y30Var2.f14709b;
                rr1 rr1Var = (rr1) do2Var2.f3098g.m8922a(new pj0(i, do2Var2, y30Var2.m8725d()));
                if (rr1Var != null) {
                    taskCompletionSource.setResult(new t20(new y30(l72Var3, iw1Var2), i51.m3971d(rr1Var)));
                    return;
                }
                do2 do2Var3 = l72Var2.f7110n;
                do2Var3.f3098g.m8922a(new un2(do2Var3, y30Var2.m8725d(), i2));
                do2 do2Var4 = l72Var2.f7110n;
                do2Var4.getClass();
                y30 y30Var3 = new y30(l72Var3, iw1Var2);
                i51 i51Var = do2Var4.f3098g.m8923b(y30Var2.m8725d()).f3541a;
                t20 t20Var = new t20(y30Var3, i51Var);
                if (!i51Var.f5391a.isEmpty()) {
                    ((C0831sb) t30Var.f12221e.f8859b).schedule(new bo0(13, taskCompletionSource, t20Var), 3000L, TimeUnit.MILLISECONDS);
                }
                fx1 fx1Var = l72Var2.f7099c;
                ArrayList arrayListM4220a = iw1Var2.m4220a();
                HashMap mapM6392a = y30Var2.m8725d().f12213b.m6392a();
                fx1Var.getClass();
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                long j2 = fx1Var.f4267j;
                fx1Var.f4267j = 1 + j2;
                HashMap map2 = new HashMap();
                map2.put("p", xx0.m8684n(arrayListM4220a));
                map2.put("q", mapM6392a);
                fx1Var.f4272o.put(Long.valueOf(j2), new bx1(map2, new rw1(taskCompletionSource2)));
                if (fx1Var.f4265h == ax1.f1035e) {
                    fx1Var.m3185k(Long.valueOf(j2));
                }
                fx1Var.m3176b();
                taskCompletionSource2.getTask().addOnCompleteListener((C0831sb) t30Var.f12221e.f8859b, new r00(this, taskCompletionSource, t20Var, y30Var2, (l72) this.f10041d, 3));
                return;
            case 5:
                fh1 fh1Var = (fh1) this.f10042e;
                fh1Var.f3985z = true;
                fh1Var.f3980u.mo2837j((ak2) this.f10039b, (EnumC0505jr) this.f10040c, (fn1) this.f10041d);
                return;
            case 6:
                synchronized (((og2) this.f10042e)) {
                    try {
                        if (((mg2) this.f10039b).f7770b != 0) {
                            return;
                        }
                        ((og2) this.f10042e).f9032a.remove((ng2) this.f10040c);
                        if (((og2) this.f10042e).f9032a.isEmpty()) {
                            ((og2) this.f10042e).f9034c.shutdown();
                            ((og2) this.f10042e).f9034c = null;
                        }
                        ((ng2) this.f10040c).mo2754b(this.f10041d);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                y13.m8713i((View) this.f10039b, (d23) this.f10040c, (sy2) this.f10041d);
                ((ValueAnimator) this.f10042e).start();
                return;
        }
    }

    public /* synthetic */ RunnableC0707p(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f10038a = i;
        this.f10042e = obj;
        this.f10039b = obj2;
        this.f10040c = obj3;
        this.f10041d = obj4;
    }
}
