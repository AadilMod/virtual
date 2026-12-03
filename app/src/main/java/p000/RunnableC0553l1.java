package p000;

import android.content.Intent;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.aadil.virtual.data.model.Payments;
import com.aadil.virtual.helper.BootActivity;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: l1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0553l1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7012a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7013b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7014c;

    public /* synthetic */ RunnableC0553l1(ArrayList arrayList, ui2 ui2Var, z50 z50Var) {
        this.f7012a = 24;
        this.f7013b = arrayList;
        this.f7014c = ui2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set<String> setUnmodifiableSet;
        c60 c60Var;
        switch (this.f7012a) {
            case 0:
                d10 d10Var = (d10) this.f7013b;
                fn1 fn1Var = (fn1) this.f7014c;
                AbstractC0709p1 abstractC0709p1 = (AbstractC0709p1) d10Var.f2811d;
                HashMap map = new HashMap();
                int i = fn1Var.f4072b;
                if (i == 0) {
                    setUnmodifiableSet = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet(gf2.m3352a(i));
                    for (int i2 = 0; i2 < fn1Var.f4072b; i2++) {
                        hashSet.add(new String(fn1Var.m3110e(i2), 0));
                    }
                    setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
                }
                for (String str : setUnmodifiableSet) {
                    if (z30.f15232d.contains(str.toLowerCase(Locale.ENGLISH))) {
                        eh1 eh1Var = fn1.f4069d;
                        BitSet bitSet = cn1.f1766d;
                        map.put(str, (String) fn1Var.m3108c(new an1(str, eh1Var)));
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                xx0.m8677e(1, abstractC0709p1.getClass().getSimpleName(), "(%x) Stream received headers: %s", Integer.valueOf(System.identityHashCode(abstractC0709p1)), map);
                return;
            case 1:
                d10 d10Var2 = (d10) this.f7013b;
                ak2 ak2Var = (ak2) this.f7014c;
                boolean zM240f = ak2Var.m240f();
                AbstractC0709p1 abstractC0709p2 = (AbstractC0709p1) d10Var2.f2811d;
                if (zM240f) {
                    xx0.m8677e(1, abstractC0709p2.getClass().getSimpleName(), "(%x) Stream closed.", Integer.valueOf(System.identityHashCode(abstractC0709p2)));
                } else {
                    xx0.m8677e(2, abstractC0709p2.getClass().getSimpleName(), "(%x) Stream closed with status: %s.", Integer.valueOf(System.identityHashCode(abstractC0709p2)), ak2Var);
                }
                iw2.m4271v(abstractC0709p2.m6378d(), "Can't handle server close on non-started stream!", new Object[0]);
                abstractC0709p2.m6375a(lk2.f7323e, ak2Var);
                return;
            case 2:
                C0896u1 c0896u1 = (C0896u1) this.f7013b;
                hi0 hi0Var = (hi0) this.f7014c;
                c0896u1.getClass();
                try {
                    "Updating active experiment: ".concat(hi0Var.toString());
                    zx0.m9300q();
                    c0896u1.f12600a.m1106a(new C0859t1(hi0Var.m3714u(), hi0Var.m3719z(), hi0Var.m3717x(), new Date(hi0Var.m3715v()), hi0Var.m3718y(), hi0Var.m3716w()));
                    return;
                } catch (C0821s1 e) {
                    Log.e("FIAM.Headless", "Unable to set experiment as active with ABT, missing analytics?\n" + e.getMessage());
                    return;
                }
            case 3:
                ((kr2) this.f7013b).mo4856e(((x71) this.f7014c).f14272a);
                return;
            case 4:
                ExecutorC0376g7 executorC0376g7 = (ExecutorC0376g7) this.f7013b;
                try {
                    ((Runnable) this.f7014c).run();
                    return;
                } finally {
                    executorC0376g7.m3275a();
                }
            case 5:
                C0598m9.m5271c((Payments) this.f7013b, (C0782r) this.f7014c);
                return;
            case 6:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f7013b;
                try {
                    taskCompletionSource.setResult(((Callable) this.f7014c).call());
                    return;
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                    qm0.m6797h(e2);
                    return;
                }
            case 7:
                Runnable runnable = (Runnable) this.f7013b;
                InterfaceC0984wf interfaceC0984wf = (InterfaceC0984wf) this.f7014c;
                try {
                    runnable.run();
                    return;
                } finally {
                    ((C0947vf) interfaceC0984wf).f13351a.release();
                }
            case 8:
                BootActivity bootActivity = (BootActivity) this.f7013b;
                String str2 = (String) this.f7014c;
                TextView textView = bootActivity.f1812a;
                if (textView != null) {
                    textView.setText(str2);
                    return;
                } else {
                    mb1.m5284A("status");
                    throw null;
                }
            case 9:
                ((C0613mo) this.f7013b).invoke(new f92((Serializable) this.f7014c));
                return;
            case 10:
                ks0 ks0Var = (ks0) this.f7013b;
                ks0Var.f7459a.m4445a(new C0325eu((mu1) this.f7014c, ks0Var));
                return;
            case 11:
                vu1 vu1Var = (vu1) this.f7013b;
                d12 d12Var = (d12) this.f7014c;
                if (vu1Var.f13552b != vu1.f13550d) {
                    C0933v1.m7860g("provide() can be called only once.");
                    return;
                }
                synchronized (vu1Var) {
                    c60Var = vu1Var.f13551a;
                    vu1Var.f13551a = null;
                    vu1Var.f13552b = d12Var;
                    break;
                }
                c60Var.mo918a(d12Var);
                return;
            case 12:
                kb1 kb1Var = (kb1) this.f7013b;
                d12 d12Var2 = (d12) this.f7014c;
                synchronized (kb1Var) {
                    try {
                        if (kb1Var.f6718b == null) {
                            kb1Var.f6717a.add(d12Var2);
                        } else {
                            kb1Var.f6718b.add(d12Var2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 13:
                ((i00) this.f7013b).m3915d().onResult((xw0) this.f7014c);
                return;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                ((i00) this.f7013b).m3915d().mo815i(((w52) this.f7014c).f13714a);
                return;
            case 15:
                ((i00) this.f7013b).m3915d().mo815i((uw0) this.f7014c);
                return;
            case 16:
                ((b00) this.f7013b).mo815i(this.f7014c);
                return;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                ((p00) this.f7013b).m6371d().mo815i(((w52) this.f7014c).f13714a);
                return;
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                ((p00) this.f7013b).m6371d().onResult((xw0) this.f7014c);
                return;
            case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                ((p00) this.f7013b).m6371d().mo815i((zw0) this.f7014c);
                return;
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                ((p00) this.f7013b).m6371d().mo815i((uw0) this.f7014c);
                return;
            case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$2$0$0$0((b00) this.f7013b, (Exception) this.f7014c);
                return;
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$3$0$0((b00) this.f7013b, (w52) this.f7014c);
                return;
            case 23:
                n10 n10Var = (n10) this.f7013b;
                Runnable runnable2 = (Runnable) this.f7014c;
                Process.setThreadPriority(n10Var.f8128c);
                StrictMode.ThreadPolicy threadPolicy = n10Var.f8129d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable2.run();
                return;
            case 24:
                ArrayList arrayList = (ArrayList) this.f7013b;
                ui2 ui2Var = (ui2) this.f7014c;
                if (arrayList.contains(ui2Var)) {
                    arrayList.remove(ui2Var);
                    View view = ui2Var.f12814c.f5168N;
                    int i3 = ui2Var.f12812a;
                    view.getClass();
                    hl0.m3736a(view, i3);
                    return;
                }
                return;
            case 25:
                Callable callable = (Callable) this.f7013b;
                w73 w73Var = (w73) this.f7014c;
                try {
                    Object objCall = callable.call();
                    c70 c70Var = (c70) w73Var.f13766a;
                    if (objCall == null) {
                        objCall = AbstractFutureC0296e1.f3272m;
                    }
                    if (AbstractFutureC0296e1.f3271f.mo832c(c70Var, null, objCall)) {
                        AbstractFutureC0296e1.m2493d(c70Var);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    w73Var.m8168x(e3);
                    return;
                }
            case 26:
                ((ay0) ((RunnableC0592m3) this.f7013b).f7601b).mo759B((vp1) this.f7014c);
                return;
            case 27:
                RunnableC0592m3 runnableC0592m3 = (RunnableC0592m3) this.f7013b;
                IOException iOException = (IOException) this.f7014c;
                ay0 ay0Var = (ay0) runnableC0592m3.f7601b;
                s31 s31VarM8024a = vp1.m8024a();
                ak2 ak2VarM241g = ak2.f309n.m242h("Unable to resolve host " + ((za0) runnableC0592m3.f7602c).f15341m).m241g(iOException);
                dk2 dk2Var = new dk2(ak2VarM241g, null);
                wx0.m8382f(ak2VarM241g, "cannot use OK status: %s", true ^ ak2VarM241g.m240f());
                s31VarM8024a.f11801b = dk2Var;
                ay0Var.mo759B(new vp1(dk2Var, (C0490jc) s31VarM8024a.f11802c, (up1) s31VarM8024a.f11803d));
                return;
            case 28:
                ii0 ii0Var = (ii0) this.f7013b;
                RunnableC0407h1 runnableC0407h1 = (RunnableC0407h1) this.f7014c;
                ii0Var.getClass();
                ii0Var.f5581e = new Date().getTime();
                runnableC0407h1.run();
                return;
            default:
                ((C0368g) this.f7013b).m3222a((Intent) this.f7014c);
                return;
        }
    }

    public /* synthetic */ RunnableC0553l1(int i, Object obj, Object obj2) {
        this.f7012a = i;
        this.f7013b = obj;
        this.f7014c = obj2;
    }
}
