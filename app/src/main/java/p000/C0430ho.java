package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.widget.EditText;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.tls.CertificateChainCleaner;

/* JADX INFO: renamed from: ho */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0430ho implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5096a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5097b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5098c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5099d;

    public /* synthetic */ C0430ho(Object obj, Object obj2, Object obj3, int i) {
        this.f5096a = i;
        this.f5097b = obj;
        this.f5098c = obj2;
        this.f5099d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    @Override // p000.tt0
    public final Object invoke() {
        DialogInterfaceC0787r4 dialogInterfaceC0787r4;
        final Context contextM3841R;
        final String string;
        int i = 4;
        switch (this.f5096a) {
            case 0:
                C0502jo.m4554a((String) this.f5097b, (String) this.f5098c, (C0613mo) this.f5099d);
                return fu2.f4218a;
            case 1:
                CertificatePinner certificatePinner = (CertificatePinner) this.f5097b;
                Handshake handshake = (Handshake) this.f5098c;
                Address address = (Address) this.f5099d;
                CertificateChainCleaner certificateChainCleaner = certificatePinner.f9148b;
                certificateChainCleaner.getClass();
                return certificateChainCleaner.mo6190a(address.f9127h.f9226d, handshake.m5946a());
            case 2:
                HashMap map = (HashMap) this.f5097b;
                Context context = (Context) this.f5098c;
                C0257cz c0257cz = (C0257cz) this.f5099d;
                List list = C0661nz.f8751j;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    SwitchMaterial switchMaterial = (SwitchMaterial) map.get((String) obj);
                    if (switchMaterial != null && switchMaterial.isChecked()) {
                        arrayList.add(obj);
                    }
                }
                new Thread(new RunnableC0563lb(context, AbstractC0617ms.m5445e0(arrayList), c0257cz, i)).start();
                return fu2.f4218a;
            case 3:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f5097b;
                Handler handler = (Handler) this.f5098c;
                vt0 vt0Var = (vt0) this.f5099d;
                if (atomicBoolean.compareAndSet(false, true)) {
                    handler.post(new a40(vt0Var, 1));
                }
                return fu2.f4218a;
            default:
                z42 z42Var = (z42) this.f5097b;
                final s80 s80Var = (s80) this.f5098c;
                w52 w52Var = (w52) this.f5099d;
                final String string2 = al2.m275d0(((EditText) z42Var.f15249a).getText().toString()).toString();
                Context contextM3841R2 = s80Var.m3841R();
                PackageManager packageManager = contextM3841R2.getPackageManager();
                if (string2.length() == 0) {
                    s80Var.m7228d0("Enter a package name");
                } else if (string2.equals(contextM3841R2.getPackageName())) {
                    s80Var.m7228d0("This app can't be installed into itself");
                } else {
                    try {
                        packageManager.getApplicationInfo(string2, 0);
                        Handler handler2 = w70.f13731a;
                        try {
                            if ((1 & packageManager.getApplicationInfo(string2, 0).flags) != 0) {
                                s80Var.m7228d0("System apps are not supported");
                            } else {
                                e80 e80Var = e80.INSTANCE;
                                e80Var.getClass();
                                List listM2612d = e80Var.m2612d(contextM3841R2);
                                if (listM2612d.isEmpty()) {
                                    dialogInterfaceC0787r4 = (DialogInterfaceC0787r4) w52Var.f13714a;
                                    if (dialogInterfaceC0787r4 != null) {
                                        dialogInterfaceC0787r4.dismiss();
                                    }
                                    contextM3841R = s80Var.m3841R();
                                    try {
                                        string = contextM3841R.getPackageManager().getApplicationLabel(contextM3841R.getPackageManager().getApplicationInfo(string2, 0)).toString();
                                    } catch (Throwable th) {
                                        File file = C0661nz.f8742a;
                                        C0661nz.m5742s(contextM3841R, "LAUNCH", "Could not read the label of an app to install", th);
                                        string = string2;
                                    }
                                    final o51 o51VarM746P = ay0.m746P(s80Var.m3840Q(), "download", "Installing", string, "Please wait, this can take a moment");
                                    Handler handler3 = w70.f13731a;
                                    w70.m8148c(contextM3841R, string2, new vt0() { // from class: j80
                                        @Override // p000.vt0
                                        public final Object invoke(Object obj2) {
                                            String strConcat;
                                            o51 o51Var = o51VarM746P;
                                            Context context2 = contextM3841R;
                                            String str = string2;
                                            s80 s80Var2 = s80Var;
                                            String str2 = string;
                                            String str3 = (String) obj2;
                                            o51Var.m5800w();
                                            if (str3 != null) {
                                                File file2 = C0661nz.f8742a;
                                                C0661nz.m5742s(context2, "DOWNLOAD", hl0.m3743h("Developer install failed (", str, "): ", al2.m273b0(500, str3)), null);
                                            }
                                            if (str3 != null) {
                                                File file3 = C0661nz.f8742a;
                                                strConcat = C0661nz.m5712J(str3);
                                            } else {
                                                strConcat = str2.concat(" installed");
                                            }
                                            s80Var2.m7228d0(strConcat);
                                            return fu2.f4218a;
                                        }
                                    }, new C0782r(new v70(string2, string), 4));
                                } else {
                                    Iterator it = listM2612d.iterator();
                                    while (it.hasNext()) {
                                        if (mb1.m5298b(((d80) it.next()).m2196b(), string2)) {
                                            s80Var.m7228d0("Already installed");
                                        }
                                    }
                                    dialogInterfaceC0787r4 = (DialogInterfaceC0787r4) w52Var.f13714a;
                                    if (dialogInterfaceC0787r4 != null) {
                                        dialogInterfaceC0787r4.dismiss();
                                    }
                                    contextM3841R = s80Var.m3841R();
                                    string = contextM3841R.getPackageManager().getApplicationLabel(contextM3841R.getPackageManager().getApplicationInfo(string2, 0)).toString();
                                    final o51 o51VarM746P2 = ay0.m746P(s80Var.m3840Q(), "download", "Installing", string, "Please wait, this can take a moment");
                                    Handler handler4 = w70.f13731a;
                                    w70.m8148c(contextM3841R, string2, new vt0() { // from class: j80
                                        @Override // p000.vt0
                                        public final Object invoke(Object obj2) {
                                            String strConcat;
                                            o51 o51Var = o51VarM746P2;
                                            Context context2 = contextM3841R;
                                            String str = string2;
                                            s80 s80Var2 = s80Var;
                                            String str2 = string;
                                            String str3 = (String) obj2;
                                            o51Var.m5800w();
                                            if (str3 != null) {
                                                File file2 = C0661nz.f8742a;
                                                C0661nz.m5742s(context2, "DOWNLOAD", hl0.m3743h("Developer install failed (", str, "): ", al2.m273b0(500, str3)), null);
                                            }
                                            if (str3 != null) {
                                                File file3 = C0661nz.f8742a;
                                                strConcat = C0661nz.m5712J(str3);
                                            } else {
                                                strConcat = str2.concat(" installed");
                                            }
                                            s80Var2.m7228d0(strConcat);
                                            return fu2.f4218a;
                                        }
                                    }, new C0782r(new v70(string2, string), 4));
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        s80Var.m7228d0("App not found on this device");
                    }
                }
                return fu2.f4218a;
        }
    }
}
