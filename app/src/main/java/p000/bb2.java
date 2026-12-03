package p000;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bb2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1228b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1229c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1230d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1231e;

    public /* synthetic */ bb2(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.f1227a = i2;
        this.f1229c = obj;
        this.f1230d = obj2;
        this.f1228b = i;
        this.f1231e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1227a) {
            case 0:
                s31 s31Var = (s31) this.f1229c;
                byte[] bArr = (byte[]) this.f1230d;
                int i = this.f1228b;
                Map map = (Map) this.f1231e;
                C0834se c0834seM7206q = s31Var.m7206q(bArr, i);
                synchronized (map) {
                    map.put(c0834seM7206q.f11933b.f8636a, c0834seM7206q);
                    break;
                }
                return;
            default:
                final C0640ne c0640ne = (C0640ne) this.f1229c;
                final C0104cf c0104cf = (C0104cf) this.f1230d;
                final int i2 = this.f1228b;
                Runnable runnable = (Runnable) this.f1231e;
                fb2 fb2Var = (fb2) c0640ne.f8401f;
                int i3 = 1;
                try {
                    try {
                        fb2 fb2Var2 = (fb2) c0640ne.f8399d;
                        Objects.requireNonNull(fb2Var2);
                        fb2Var.m3030z(new kv2(fb2Var2, i3));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) c0640ne.f8397b).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            fb2Var.m3030z(new ho2() { // from class: lv2
                                @Override // p000.ho2
                                /* JADX INFO: renamed from: c */
                                public final Object mo919c() {
                                    ((s31) c0640ne.f8396a).m7192T(c0104cf, i2 + 1, false);
                                    return null;
                                }
                            });
                        } else {
                            c0640ne.m5609c(c0104cf, i2);
                        }
                        break;
                    } catch (go2 unused) {
                        ((s31) c0640ne.f8396a).m7192T(c0104cf, i2 + 1, false);
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }
}
