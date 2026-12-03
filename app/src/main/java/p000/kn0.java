package p000;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kn0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ln0 f6863b;

    public /* synthetic */ kn0(ln0 ln0Var, int i) {
        this.f6862a = i;
        this.f6863b = ln0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0946ve c0946veM2824H;
        C0946ve c0946veM5110g;
        int i = this.f6862a;
        ln0 ln0Var = this.f6863b;
        switch (i) {
            case 0:
                ln0Var.m5104a();
                return;
            case 1:
                Object obj = ln0.f7350m;
                synchronized (obj) {
                    try {
                        hm0 hm0Var = ln0Var.f7351a;
                        hm0Var.m3763b();
                        C0097c8 c0097c8M1319c = C0097c8.m1319c(hm0Var.f5066a);
                        try {
                            c0946veM2824H = ln0Var.f7353c.m2824H();
                            if (c0097c8M1319c != null) {
                                c0097c8M1319c.m1348z();
                            }
                        } catch (Throwable th) {
                            if (c0097c8M1319c != null) {
                                c0097c8M1319c.m1348z();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    int i2 = c0946veM2824H.f13329b;
                    boolean z = false;
                    if (i2 == 5) {
                        c0946veM5110g = ln0Var.m5110g(c0946veM2824H);
                    } else if (i2 == 3) {
                        c0946veM5110g = ln0Var.m5110g(c0946veM2824H);
                    } else if (!ln0Var.f7354d.m6363a(c0946veM2824H)) {
                        return;
                    } else {
                        c0946veM5110g = ln0Var.m5105b(c0946veM2824H);
                    }
                    synchronized (obj) {
                        try {
                            hm0 hm0Var2 = ln0Var.f7351a;
                            hm0Var2.m3763b();
                            C0097c8 c0097c8M1319c2 = C0097c8.m1319c(hm0Var2.f5066a);
                            try {
                                ln0Var.f7353c.m2818B(c0946veM5110g);
                                if (c0097c8M1319c2 != null) {
                                    c0097c8M1319c2.m1348z();
                                }
                            } catch (Throwable th3) {
                                if (c0097c8M1319c2 != null) {
                                    c0097c8M1319c2.m1348z();
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    synchronized (ln0Var) {
                        try {
                            boolean z2 = c0946veM5110g.f13329b == 4;
                            String str = c0946veM5110g.f13328a;
                            if (z2 && !TextUtils.isEmpty(str)) {
                                z = TextUtils.equals(c0946veM2824H.f13328a, str) ? !(c0946veM2824H.f13329b == 4) : true;
                            }
                            if (z) {
                                Iterator it = ln0Var.f7361k.iterator();
                                while (it.hasNext()) {
                                    FirebaseMessaging firebaseMessaging = ((pn0) it.next()).f10391a;
                                    if (firebaseMessaging.m1748d() != null) {
                                        Log.isLoggable("FirebaseMessaging", 3);
                                        synchronized (firebaseMessaging) {
                                            try {
                                                if (!firebaseMessaging.f2470l) {
                                                    firebaseMessaging.m1751g(0L);
                                                }
                                            } catch (Throwable th5) {
                                                throw th5;
                                            }
                                            break;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    if (c0946veM5110g.f13329b == 4) {
                        String str2 = c0946veM5110g.f13328a;
                        synchronized (ln0Var) {
                            ln0Var.f7360j = str2;
                        }
                    }
                    int i3 = c0946veM5110g.f13329b;
                    if (i3 == 5) {
                        ln0Var.m5111h(new nn0());
                        return;
                    } else if (i3 == 2 || i3 == 1) {
                        ln0Var.m5111h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        ln0Var.m5112i(c0946veM5110g);
                        return;
                    }
                } catch (nn0 e) {
                    ln0Var.m5111h(e);
                    return;
                }
            default:
                ln0Var.m5104a();
                return;
        }
    }
}
