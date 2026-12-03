package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: k1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0516k1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6470a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f6471b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6472c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f6473d;

    public /* synthetic */ RunnableC0516k1(int i, AtomicLong atomicLong, File file) {
        this.f6470a = 3;
        this.f6471b = i;
        this.f6472c = atomicLong;
        this.f6473d = file;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.f6470a) {
            case 0:
                d10 d10Var = (d10) this.f6472c;
                int i = this.f6471b;
                Object obj = this.f6473d;
                AbstractC0709p1 abstractC0709p1 = (AbstractC0709p1) d10Var.f2811d;
                xx0.m8677e(1, abstractC0709p1.getClass().getSimpleName(), "(%x) Stream received (%s): %s", Integer.valueOf(System.identityHashCode(abstractC0709p1)), Integer.valueOf(i), obj);
                if (i != 1) {
                    abstractC0709p1.mo3947f(obj);
                } else {
                    abstractC0709p1.mo3946e(obj);
                }
                break;
            case 1:
                C0545ku c0545ku = (C0545ku) this.f6472c;
                int i2 = this.f6471b;
                Serializable serializable = (Serializable) ((ja2) this.f6473d).f6097b;
                String str = (String) c0545ku.f6947a.get(Integer.valueOf(i2));
                if (str != null) {
                    C0336f4 c0336f4 = (C0336f4) c0545ku.f6951e.get(str);
                    if ((c0336f4 != null ? c0336f4.f3756a : null) != null) {
                        InterfaceC0057b4 interfaceC0057b4 = c0336f4.f3756a;
                        if (c0545ku.f6950d.remove(str)) {
                            interfaceC0057b4.mo892g(serializable);
                        }
                    } else {
                        c0545ku.f6953g.remove(str);
                        c0545ku.f6952f.put(str, serializable);
                    }
                    break;
                }
                break;
            case 2:
                ((C0545ku) this.f6472c).m4866a(this.f6471b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f6473d));
                break;
            case 3:
                int i3 = this.f6471b;
                AtomicLong atomicLong = (AtomicLong) this.f6472c;
                File file = (File) this.f6473d;
                try {
                    Thread.sleep(20000L);
                    if (i3 == C0661nz.f8759r && atomicLong.get() <= 0) {
                        File file2 = C0661nz.f8742a;
                        if (!C0661nz.m5739p("logcat-silent")) {
                            if (!il2.m4149C(Build.MANUFACTURER, "vivo")) {
                                String str2 = Build.BRAND;
                                z = il2.m4149C(str2, "vivo") || il2.m4149C(str2, "iqoo");
                            }
                            C0661nz.m5725b(file, new Date() + " [LOG] This phone gives the app NO system log lines (logcat is empty), so only the app's own events are recorded." + (z ? " vivo / iQOO phones switch system logging off by default. On many models it can be turned on from the Phone app's hidden menu (dial *#*#112#*#*, then enable the log switch), then restart Aadil Virtual." : " The phone maker has probably disabled app logging (check Developer options > Logger buffer size).") + "\n");
                            break;
                        }
                    }
                } catch (InterruptedException unused) {
                    return;
                }
                break;
            default:
                ((v80) this.f6472c).f13197b.mo2260m(this.f6471b, this.f6473d);
                break;
        }
    }

    public /* synthetic */ RunnableC0516k1(Object obj, int i, int i2, Object obj2) {
        this.f6470a = i2;
        this.f6472c = obj;
        this.f6471b = i;
        this.f6473d = obj2;
    }
}
