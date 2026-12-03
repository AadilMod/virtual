package p000;

import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class p13 {

    /* JADX INFO: renamed from: k */
    public static long f10073k;

    /* JADX INFO: renamed from: a */
    public sy2 f10074a;

    /* JADX INFO: renamed from: b */
    public boolean f10075b = false;

    /* JADX INFO: renamed from: c */
    public boolean f10076c = false;

    /* JADX INFO: renamed from: d */
    public long f10077d = 0;

    /* JADX INFO: renamed from: e */
    public tk2 f10078e;

    /* JADX INFO: renamed from: f */
    public final C0851sv f10079f;

    /* JADX INFO: renamed from: g */
    public ScheduledFuture f10080g;

    /* JADX INFO: renamed from: h */
    public ScheduledFuture f10081h;

    /* JADX INFO: renamed from: i */
    public final ScheduledExecutorService f10082i;

    /* JADX INFO: renamed from: j */
    public final s31 f10083j;

    public p13(ur2 ur2Var, C1027xl c1027xl, String str, String str2, C0851sv c0851sv, String str3) {
        this.f10082i = (ScheduledExecutorService) ur2Var.f12958a;
        this.f10079f = c0851sv;
        long j = f10073k;
        f10073k = 1 + j;
        this.f10083j = new s31((ug1) ur2Var.f12961d, "WebSocket", ky2.m4902c("ws_", j), 7);
        str = str == null ? c1027xl.f14482b : str;
        boolean z = c1027xl.f14484d;
        String str4 = c1027xl.f14483c;
        String str5 = (z ? "wss" : "ws") + "://" + str + "/.ws?ns=" + str4 + "&v=5";
        URI uriCreate = URI.create(str3 != null ? li2.m5068i(str5, "&ls=", str3) : str5);
        HashMap map = new HashMap();
        map.put("User-Agent", (String) ur2Var.f12962e);
        map.put("X-Firebase-GMPID", (String) ur2Var.f12963f);
        map.put("X-Firebase-AppCheck", str2);
        this.f10074a = new sy2(this, new j13(ur2Var, uriCreate, map));
    }

    /* JADX INFO: renamed from: a */
    public static void m6381a(p13 p13Var) {
        s31 s31Var = p13Var.f10083j;
        if (!p13Var.f10076c) {
            if (s31Var.m7184K()) {
                s31Var.m7205p("closing itself", null, new Object[0]);
            }
            p13Var.m6386f();
        }
        p13Var.f10074a = null;
        ScheduledFuture scheduledFuture = p13Var.f10080g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6382b(String str) {
        s31 s31Var = this.f10083j;
        tk2 tk2Var = this.f10078e;
        if (tk2Var.f12437m) {
            C0933v1.m7860g("Trying to add string after reading");
            return;
        }
        if (str.length() > 0) {
            tk2Var.f12431a.add(str);
        }
        long j = this.f10077d - 1;
        this.f10077d = j;
        if (j == 0) {
            try {
                tk2 tk2Var2 = this.f10078e;
                if (tk2Var2.f12437m) {
                    throw new IllegalStateException("Trying to freeze frozen StringListReader");
                }
                tk2Var2.f12437m = true;
                HashMap mapM1256u = by0.m1256u(tk2Var2.toString());
                this.f10078e = null;
                if (s31Var.m7184K()) {
                    s31Var.m7205p("handleIncomingFrame complete frame: " + mapM1256u, null, new Object[0]);
                }
                this.f10079f.m7366f(mapM1256u);
            } catch (IOException e) {
                s31Var.m7208s("Error parsing frame: ".concat(this.f10078e.toString()), e);
                m6383c();
                m6386f();
            } catch (ClassCastException e2) {
                s31Var.m7208s("Error parsing frame (cast error): ".concat(this.f10078e.toString()), e2);
                m6383c();
                m6386f();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6383c() {
        s31 s31Var = this.f10083j;
        if (s31Var.m7184K()) {
            s31Var.m7205p("websocket is being closed", null, new Object[0]);
        }
        this.f10076c = true;
        ((j13) this.f10074a.f12164b).m4333a();
        ScheduledFuture scheduledFuture = this.f10081h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledFuture scheduledFuture2 = this.f10080g;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6384d(int i) {
        this.f10077d = i;
        this.f10078e = new tk2();
        s31 s31Var = this.f10083j;
        if (s31Var.m7184K()) {
            s31Var.m7205p("HandleNewFrameCount: " + this.f10077d, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6385e() {
        if (this.f10076c) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f10080g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        s31 s31Var = this.f10083j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            if (s31Var.m7184K()) {
                s31Var.m7205p("Reset keepAlive. Remaining: " + this.f10080g.getDelay(timeUnit), null, new Object[0]);
            }
        } else if (s31Var.m7184K()) {
            s31Var.m7205p("Reset keepAlive", null, new Object[0]);
        }
        this.f10080g = this.f10082i.schedule(new n13(this, 1), 45000L, timeUnit);
    }

    /* JADX INFO: renamed from: f */
    public final void m6386f() {
        this.f10076c = true;
        boolean z = this.f10075b;
        C0851sv c0851sv = this.f10079f;
        s31 s31Var = (s31) c0851sv.f12123e;
        c0851sv.f12121c = null;
        if (z || c0851sv.f12119a != 1) {
            if (s31Var.m7184K()) {
                s31Var.m7205p("Realtime connection lost", null, new Object[0]);
            }
        } else if (s31Var.m7184K()) {
            s31Var.m7205p("Realtime connection failed", null, new Object[0]);
        }
        c0851sv.m7361a(2);
    }
}
