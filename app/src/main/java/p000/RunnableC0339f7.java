package p000;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: f7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0339f7 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3808a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f3809b;

    public /* synthetic */ RunnableC0339f7(Context context, int i) {
        this.f3808a = i;
        this.f3809b = context;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    @Override // java.lang.Runnable
    public final void run() {
        ef1 ef1Var;
        Object systemService;
        Context context;
        int i = this.f3808a;
        Context context2 = this.f3809b;
        switch (i) {
            case 0:
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i2 >= 33) {
                            C1016xa c1016xa = AbstractC0450i7.f5404m;
                            c1016xa.getClass();
                            C0793ra c0793ra = new C0793ra(c1016xa);
                            while (true) {
                                if (c0793ra.hasNext()) {
                                    AbstractC0450i7 abstractC0450i7 = (AbstractC0450i7) ((WeakReference) c0793ra.next()).get();
                                    if (abstractC0450i7 != null && (context = ((LayoutInflaterFactory2C0752q7) abstractC0450i7).f10779q) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                ef1Var = new ef1(new ff1(AbstractC0371g2.m3257g(systemService)));
                            } else {
                                ef1Var = ef1.f3480b;
                            }
                        } else {
                            ef1Var = AbstractC0450i7.f5400c;
                            if (ef1Var == null) {
                                ef1Var = ef1.f3480b;
                            }
                        }
                        if (ef1Var.f3481a.f3911a.isEmpty()) {
                            String strM2517J = e20.m2517J(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                AbstractC0371g2.m3258h(systemService2, LocaleList.forLanguageTags(strM2517J));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                AbstractC0450i7.f5403f = true;
                return;
            case 1:
                try {
                    synchronized (C0661nz.f8744c) {
                        File file = C0661nz.f8742a;
                        C0661nz.m5732i(context2);
                        C0661nz.m5710H(context2);
                        C0661nz.m5720R(context2);
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC0339f7(context2, 3));
                return;
            default:
                AbstractC0694on.m6250r(context2, new vz1(), AbstractC0694on.f9869i, false);
                return;
        }
    }
}
