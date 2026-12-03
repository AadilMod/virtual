package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.util.Log;

/* JADX INFO: renamed from: g5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0374g5 extends ah1 {

    /* JADX INFO: renamed from: a */
    public final ah1 f4360a;

    /* JADX INFO: renamed from: b */
    public final Context f4361b;

    /* JADX INFO: renamed from: c */
    public final ConnectivityManager f4362c;

    /* JADX INFO: renamed from: d */
    public final Object f4363d = new Object();

    /* JADX INFO: renamed from: e */
    public Runnable f4364e;

    public C0374g5(ah1 ah1Var, Context context) {
        this.f4360a = ah1Var;
        this.f4361b = context;
        if (context == null) {
            this.f4362c = null;
            return;
        }
        this.f4362c = (ConnectivityManager) context.getSystemService("connectivity");
        try {
            m3273l();
        } catch (SecurityException e) {
            Log.w("AndroidChannelBuilder", "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE permission?", e);
        }
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: f */
    public final String mo2353f() {
        return this.f4360a.mo2353f();
    }

    @Override // p000.AbstractC0538kn
    /* JADX INFO: renamed from: g */
    public final AbstractC0772qq mo2354g(pn1 pn1Var, C0499jl c0499jl) {
        return this.f4360a.mo2354g(pn1Var, c0499jl);
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: h */
    public final void mo204h() {
        this.f4360a.mo204h();
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: i */
    public final EnumC0254cw mo205i() {
        return this.f4360a.mo205i();
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: j */
    public final void mo206j(EnumC0254cw enumC0254cw, r01 r01Var) {
        this.f4360a.mo206j(enumC0254cw, r01Var);
    }

    @Override // p000.ah1
    /* JADX INFO: renamed from: k */
    public final ah1 mo207k() {
        synchronized (this.f4363d) {
            try {
                Runnable runnable = this.f4364e;
                if (runnable != null) {
                    runnable.run();
                    this.f4364e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f4360a.mo207k();
    }

    /* JADX INFO: renamed from: l */
    public final void m3273l() {
        int i = 0;
        ConnectivityManager connectivityManager = this.f4362c;
        if (connectivityManager != null) {
            C0300e5 c0300e5 = new C0300e5(this, i);
            connectivityManager.registerDefaultNetworkCallback(c0300e5);
            this.f4364e = new RunnableC0592m3(4, this, c0300e5);
        } else {
            C0337f5 c0337f5 = new C0337f5(this, 0);
            this.f4361b.registerReceiver(c0337f5, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f4364e = new RunnableC0592m3(5, this, c0337f5);
        }
    }
}
