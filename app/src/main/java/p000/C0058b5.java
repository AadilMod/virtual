package p000;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Toast;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;
import org.json.JSONObject;

/* JADX INFO: renamed from: b5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0058b5 implements c60, InterfaceC1008x2, InterfaceC0813ru, OnFailureListener, InterfaceC0500jm, OnCompleteListener, FirebaseInAppMessagingDisplay, Continuation, ku0, um2, tu0, ho2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1143b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1144c;

    public /* synthetic */ C0058b5(int i, Object obj, Object obj2) {
        this.f1142a = i;
        this.f1143b = obj;
        this.f1144c = obj2;
    }

    @Override // p000.c60
    /* JADX INFO: renamed from: a */
    public void mo918a(d12 d12Var) {
        switch (this.f1142a) {
            case 0:
                final ExecutorService executorService = (ExecutorService) this.f1143b;
                final kr2 kr2Var = (kr2) this.f1144c;
                ((b71) d12Var.get()).mo980b(new i31() { // from class: c5
                    @Override // p000.i31
                    /* JADX INFO: renamed from: a */
                    public final void mo1305a(x71 x71Var) {
                        executorService.execute(new RunnableC0553l1(3, kr2Var, x71Var));
                    }
                });
                return;
            case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                c60 c60Var = (c60) this.f1143b;
                c60 c60Var2 = (c60) this.f1144c;
                c60Var.mo918a(d12Var);
                c60Var2.mo918a(d12Var);
                return;
            default:
                i12 i12Var = (i12) this.f1143b;
                ae0 ae0Var = (ae0) this.f1144c;
                if (((i12) i12Var.f5333b) == i12.f5331c) {
                    return;
                }
                i12 i12VarM4331b = ((j12) d12Var.get()).m4331b(ae0Var);
                i12Var.f5333b = i12VarM4331b;
                synchronized (i12Var) {
                    try {
                        if (!((HashSet) i12Var.f5332a).isEmpty()) {
                            i12VarM4331b.m3945c((HashSet) i12Var.f5332a);
                            i12Var.f5332a = new HashSet();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // p000.ku0
    public Object apply(Object obj) throws Throwable {
        String str;
        Throwable th;
        Throwable th2;
        int i = 3;
        boolean z = true;
        z = true;
        final int i2 = 0;
        switch (this.f1142a) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                final k41 k41Var = (k41) this.f1143b;
                C0916ul c0916ul = (C0916ul) this.f1144c;
                k41Var.getClass();
                C0953vl c0953vlM8286x = C0990wl.m8286x((C0990wl) obj);
                c0953vlM8286x.m3527d();
                C0990wl.m8283t((C0990wl) c0953vlM8286x.f4710b, c0916ul);
                final C0990wl c0990wl = (C0990wl) c0953vlM8286x.m3525b();
                r02 r02Var = k41Var.f6567a;
                r02Var.getClass();
                return new C0655nt(new pj0(i, r02Var, c0990wl), z ? 1 : 0).m3514a(new InterfaceC1008x2() { // from class: j41
                    @Override // p000.InterfaceC1008x2
                    public final void run() {
                        int i3 = i2;
                        C0990wl c0990wl2 = c0990wl;
                        k41 k41Var2 = k41Var;
                        switch (i3) {
                            case 0:
                                k41Var2.getClass();
                                k41Var2.f6568b = xj1.m8563a(c0990wl2);
                                break;
                            default:
                                k41Var2.getClass();
                                k41Var2.f6568b = xj1.m8563a(c0990wl2);
                                break;
                        }
                    }
                });
            case 15:
                final k41 k41Var2 = (k41) this.f1143b;
                HashSet hashSet = (HashSet) this.f1144c;
                C0990wl c0990wl2 = (C0990wl) obj;
                k41Var2.getClass();
                "Existing impressions: ".concat(c0990wl2.toString());
                zx0.m9300q();
                C0953vl c0953vlM8285w = C0990wl.m8285w();
                for (C0916ul c0916ul2 : c0990wl2.m8288u()) {
                    if (!hashSet.contains(c0916ul2.m7770v())) {
                        c0953vlM8285w.m3527d();
                        C0990wl.m8283t((C0990wl) c0953vlM8285w.f4710b, c0916ul2);
                    }
                }
                final C0990wl c0990wl3 = (C0990wl) c0953vlM8285w.m3525b();
                "New cleared impression list: ".concat(c0990wl3.toString());
                zx0.m9300q();
                r02 r02Var2 = k41Var2.f6567a;
                r02Var2.getClass();
                C0655nt c0655nt = new C0655nt(new pj0(i, r02Var2, c0990wl3), z ? 1 : 0);
                final int i3 = z ? 1 : 0;
                return c0655nt.m3514a(new InterfaceC1008x2() { // from class: j41
                    @Override // p000.InterfaceC1008x2
                    public final void run() {
                        int i4 = i3;
                        C0990wl c0990wl4 = c0990wl3;
                        k41 k41Var3 = k41Var2;
                        switch (i4) {
                            case 0:
                                k41Var3.getClass();
                                k41Var3.f6568b = xj1.m8563a(c0990wl4);
                                break;
                            default:
                                k41Var3.getClass();
                                k41Var3.f6568b = xj1.m8563a(c0990wl4);
                                break;
                        }
                    }
                });
            case 16:
                s41 s41Var = (s41) this.f1143b;
                fk1 fk1Var = (fk1) this.f1144c;
                C0990wl c0990wl4 = (C0990wl) obj;
                if (!s41Var.f11824n.m1335l()) {
                    zx0.m9301r();
                    xj0 xj0VarM8866x = yj0.m8866x();
                    xj0VarM8866x.m3527d();
                    yj0.m8864t((yj0) xj0VarM8866x.f4710b, 1L);
                    return xj1.m8563a((yj0) xj0VarM8866x.m3525b());
                }
                ik1 ik1Var = new ik1(new fk1(fk1Var, new qm0(28), i2), new C0058b5(18, s41Var, c0990wl4), z ? 1 : 0);
                xj0 xj0VarM8866x2 = yj0.m8866x();
                xj0VarM8866x2.m3527d();
                yj0.m8864t((yj0) xj0VarM8866x2.f4710b, 1L);
                int i4 = 2;
                fk1 fk1Var2 = new fk1(ik1Var, xj1.m8563a((yj0) xj0VarM8866x2.m3525b()), i4);
                qm0 qm0Var = new qm0(29);
                w11 w11Var = xx0.f14612n;
                qk1 qk1Var = new qk1(new qk1(fk1Var2, qm0Var, w11Var), new o41(s41Var, i2), w11Var);
                C0899u4 c0899u4 = s41Var.f11820j;
                Objects.requireNonNull(c0899u4);
                qk1 qk1Var2 = new qk1(qk1Var, new C1084z4(c0899u4, 21), w11Var);
                C0616mr c0616mr = s41Var.f11821k;
                Objects.requireNonNull(c0616mr);
                return new ik1(new qk1(new qk1(qk1Var2, new C1084z4(c0616mr, 22), w11Var), w11Var, new p41(i2)), new w90(dk1.f3026a, z ? 1 : 0), i4);
            case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                s41 s41Var2 = (s41) this.f1143b;
                C0990wl c0990wl5 = (C0990wl) this.f1144c;
                C0492je c0492je = (C0492je) obj;
                C0632n6 c0632n6 = s41Var2.f11815e;
                c0632n6.getClass();
                zx0.m9301r();
                g12 g12Var = c0632n6.f8239d;
                g12Var.getClass();
                try {
                    h12.m3591a(g12Var.f4330a);
                } catch (rz0 | sz0 e) {
                    e.printStackTrace();
                }
                t01 t01Var = (t01) c0632n6.f8236a.get();
                vj0 vj0VarM8281y = wj0.m8281y();
                hm0 hm0Var = c0632n6.f8237b;
                hm0Var.m3763b();
                String str2 = hm0Var.f5068c.f13462e;
                vj0VarM8281y.m3527d();
                wj0.m8276t((wj0) vj0VarM8281y.f4710b, str2);
                x61 x61VarM8288u = c0990wl5.m8288u();
                vj0VarM8281y.m3527d();
                wj0.m8277u((wj0) vj0VarM8281y.f4710b, x61VarM8288u);
                C0396gr c0396grM3836x = C0433hr.m3836x();
                String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
                c0396grM3836x.m3527d();
                C0433hr.m3834v((C0433hr) c0396grM3836x.f4710b, strValueOf);
                String string = Locale.getDefault().toString();
                c0396grM3836x.m3527d();
                C0433hr.m3835w((C0433hr) c0396grM3836x.f4710b, string);
                String id = TimeZone.getDefault().getID();
                c0396grM3836x.m3527d();
                C0433hr.m3833u((C0433hr) c0396grM3836x.f4710b, id);
                Application application = c0632n6.f8238c;
                try {
                    str = application.getPackageManager().getPackageInfo(application.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.e("FIAM.Headless", "Error finding versionName : " + e2.getMessage());
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    c0396grM3836x.m3527d();
                    C0433hr.m3832t((C0433hr) c0396grM3836x.f4710b, str);
                }
                C0433hr c0433hr = (C0433hr) c0396grM3836x.m3525b();
                vj0VarM8281y.m3527d();
                wj0.m8278v((wj0) vj0VarM8281y.f4710b, c0433hr);
                C0615mq c0615mqM6290w = C0697oq.m6290w();
                hm0 hm0Var2 = c0632n6.f8237b;
                hm0Var2.m3763b();
                String str3 = hm0Var2.f5068c.f13459b;
                c0615mqM6290w.m3527d();
                C0697oq.m6287t((C0697oq) c0615mqM6290w.f4710b, str3);
                String str4 = c0492je.f6150a;
                c0615mqM6290w.m3527d();
                C0697oq.m6288u((C0697oq) c0615mqM6290w.f4710b, str4);
                String str5 = c0492je.f6151b.f7200a;
                c0615mqM6290w.m3527d();
                C0697oq.m6289v((C0697oq) c0615mqM6290w.f4710b, str5);
                C0697oq c0697oq = (C0697oq) c0615mqM6290w.m3525b();
                vj0VarM8281y.m3527d();
                wj0.m8279w((wj0) vj0VarM8281y.f4710b, c0697oq);
                wj0 wj0Var = (wj0) vj0VarM8281y.m3525b();
                u41 u41Var = t01Var.f12172a;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                AbstractC0538kn abstractC0538kn = (AbstractC0538kn) u41Var.f10621a;
                C0499jl c0499jl = (C0499jl) u41Var.f10622b;
                c0499jl.getClass();
                Objects.requireNonNull(timeUnit, "units");
                d40 d40Var = new d40(30000000000L);
                C0463il c0463ilM4493c = C0499jl.m4493c(c0499jl);
                c0463ilM4493c.f5643a = d40Var;
                C0499jl c0499jl2 = new C0499jl(c0463ilM4493c);
                wx0.m8388l(abstractC0538kn, "channel");
                pn1 pn1Var = v41.f13138a;
                if (pn1Var == null) {
                    synchronized (v41.class) {
                        try {
                            pn1Var = v41.f13138a;
                            if (pn1Var == null) {
                                on1 on1Var = on1.f9877a;
                                String strM6512a = pn1.m6512a("google.internal.firebase.inappmessaging.v1.sdkserving.InAppMessagingSdkServing", "FetchEligibleCampaigns");
                                wj0 wj0VarM8280x = wj0.m8280x();
                                qi0 qi0Var = p02.f10050a;
                                pn1 pn1Var2 = new pn1(on1Var, strM6512a, new o02(wj0VarM8280x), new o02(yj0.m8865u()), true);
                                v41.f13138a = pn1Var2;
                                pn1Var = pn1Var2;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                Logger logger = AbstractC0043ar.f941a;
                ExecutorC1069yq executorC1069yq = new ExecutorC1069yq();
                C0463il c0463ilM4493c2 = C0499jl.m4493c(c0499jl2.m4496d(AbstractC0043ar.f943c, EnumC1032xq.f14560a));
                c0463ilM4493c2.f5644b = executorC1069yq;
                AbstractC0772qq abstractC0772qqMo2354g = abstractC0538kn.mo2354g(pn1Var, new C0499jl(c0463ilM4493c2));
                try {
                    try {
                        C0995wq c0995wqM609b = AbstractC0043ar.m609b(abstractC0772qqMo2354g, wj0Var);
                        while (!c0995wqM609b.isDone()) {
                            try {
                                executorC1069yq.m8907a();
                            } catch (InterruptedException e3) {
                                try {
                                    abstractC0772qqMo2354g.mo3387a("Thread interrupted", e3);
                                    i2 = 1;
                                } catch (Error e4) {
                                    e = e4;
                                    th = e;
                                    AbstractC0043ar.m608a(abstractC0772qqMo2354g, th);
                                    throw null;
                                } catch (RuntimeException e5) {
                                    e = e5;
                                    th = e;
                                    AbstractC0043ar.m608a(abstractC0772qqMo2354g, th);
                                    throw null;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    i2 = 1;
                                    if (i2 == 0) {
                                        throw th2;
                                    }
                                    Thread.currentThread().interrupt();
                                    throw th2;
                                }
                            }
                        }
                        executorC1069yq.shutdown();
                        Object objM610c = AbstractC0043ar.m610c(c0995wqM609b);
                        if (i2 != 0) {
                            Thread.currentThread().interrupt();
                        }
                        yj0 yj0Var = (yj0) objM610c;
                        if (yj0Var.m8868v() >= System.currentTimeMillis() + 60000 && yj0Var.m8868v() <= System.currentTimeMillis() + 259200000) {
                            return yj0Var;
                        }
                        xj0 xj0Var = (xj0) yj0Var.m4891s();
                        long jCurrentTimeMillis = System.currentTimeMillis() + 86400000;
                        xj0Var.m3527d();
                        yj0.m8864t((yj0) xj0Var.f4710b, jCurrentTimeMillis);
                        return (yj0) xj0Var.m3525b();
                    } catch (Throwable th5) {
                        th2 = th5;
                    }
                } catch (Error | RuntimeException e6) {
                    th = e6;
                }
                break;
            case 24:
                a42 a42Var = (a42) this.f1143b;
                C1020xe c1020xe = (C1020xe) this.f1144c;
                x32 x32Var = (x32) obj;
                w32 w32VarM8463A = x32.m8463A(x32Var);
                w32VarM8463A.m3527d();
                x32.m8465u((x32) w32VarM8463A.f4710b);
                long jM8470y = x32Var.m8470y() + 1;
                w32VarM8463A.m3527d();
                x32.m8464t((x32) w32VarM8463A.f4710b, jM8470y);
                x32 x32Var2 = (x32) w32VarM8463A.m3525b();
                y32 y32VarM62w = a42.m62w(a42Var);
                c1020xe.getClass();
                y32VarM62w.m3527d();
                a42.m60t((a42) y32VarM62w.f4710b).put("APP_FOREGROUND_ONE_PER_DAY_LIMITER_KEY", x32Var2);
                return (a42) y32VarM62w.m3525b();
            default:
                o22 o22Var = (o22) this.f1143b;
                Set set = (Set) this.f1144c;
                kp1 kp1Var = (kp1) obj;
                if (!o22Var.m5759b(kp1Var) && !set.contains(kp1Var.f6890a)) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    @Override // p000.ho2
    /* JADX INFO: renamed from: c */
    public Object mo919c() {
        int i = this.f1142a;
        Object obj = this.f1144c;
        C0640ne c0640ne = (C0640ne) this.f1143b;
        switch (i) {
            case 28:
                ArrayList arrayList = (ArrayList) obj;
                fb2 fb2Var = (fb2) c0640ne.f8399d;
                fb2Var.getClass();
                if (arrayList.iterator().hasNext()) {
                    fb2Var.m3026f().compileStatement("DELETE FROM events WHERE _id in ".concat(fb2.m3023A(arrayList))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((fb2) c0640ne.f8404i).m3029y(((Integer) entry.getValue()).intValue(), nf1.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay
    public void displayMessage(l41 l41Var, gn0 gn0Var) {
        dn0 dn0Var = (dn0) this.f1143b;
        Activity activity = (Activity) this.f1144c;
        if (dn0Var.f3059p != null) {
            yx0.m8972m();
            return;
        }
        dn0Var.f3050a.getClass();
        dn0Var.f3059p = l41Var;
        dn0Var.f3060q = gn0Var;
        dn0Var.m2287d(activity);
    }

    @Override // p000.um2
    public Object get() {
        Long lValueOf;
        Long lValueOf2;
        int i;
        long jLongValue;
        int i2 = this.f1142a;
        Object obj = this.f1144c;
        final int i3 = 1;
        final int i4 = 0;
        C1019xd c1019xd = (C1019xd) this.f1143b;
        switch (i2) {
            case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                ry0 ry0Var = (ry0) obj;
                op1 op1Var = (op1) ry0Var.f11742b;
                ArrayList arrayList = (ArrayList) ry0Var.f11744d;
                C0482j4 c0482j4 = (C0482j4) c1019xd.f14351d;
                AbstractC0074bl abstractC0074bl = (AbstractC0074bl) ry0Var.f11745e;
                c0482j4.getClass();
                abstractC0074bl.getClass();
                c0482j4.f5992f = abstractC0074bl;
                c0482j4.m4342A();
                if2 if2Var = (if2) c1019xd.f14353f;
                HashSet<jb0> hashSetM6285b = op1Var.m6285b();
                List list = op1Var.f9904d;
                for (jb0 jb0Var : hashSetM6285b) {
                    kp1 kp1VarM4028A = if2Var.m4028A(jb0Var);
                    gi2 gi2Var = (gi2) ((b41) ry0Var.f11746f).mo908d(jb0Var);
                    iw2.m4271v(gi2Var != null, "docVersions should contain every doc in the write.", new Object[0]);
                    if (kp1VarM4028A.f6892c.compareTo(gi2Var) < 0) {
                        int size = list.size();
                        iw2.m4271v(arrayList.size() == size, "Mismatch between mutations length (%d) and results length (%d)", Integer.valueOf(size), Integer.valueOf(arrayList.size()));
                        for (int i5 = 0; i5 < size; i5++) {
                            np1 np1Var = (np1) list.get(i5);
                            if (np1Var.f8636a.equals(kp1VarM4028A.f6890a)) {
                                np1Var.mo2192b(kp1VarM4028A, (pp1) arrayList.get(i5));
                            }
                        }
                        if (kp1VarM4028A.m4852e()) {
                            if2Var.m4057e(kp1VarM4028A, (gi2) ry0Var.f11743c);
                        }
                    }
                }
                ((C0482j4) c1019xd.f14351d).m4364v(op1Var);
                ((C0482j4) c1019xd.f14351d).m4359q();
                ((s31) c1019xd.f14352e).m7190R(op1Var.f9901a);
                if2 if2Var2 = (if2) c1019xd.f14354g;
                HashSet hashSet = new HashSet();
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    if (!((pp1) arrayList.get(i6)).f10434b.isEmpty()) {
                        hashSet.add(((np1) list.get(i6)).f8636a);
                    }
                }
                if2Var2.m4060f0(((if2) if2Var2.f5506b).m4032E(hashSet));
                return ((if2) c1019xd.f14354g).m4035H(op1Var.m6285b());
            default:
                SparseArray sparseArray = (SparseArray) c1019xd.f14358k;
                jb2 jb2Var = (jb2) ((w73) obj).f13766a;
                ob2 ob2Var = jb2Var.f6110a;
                Cursor cursorM7194V = ob2Var.m5840g("PRAGMA page_count").m7194V();
                try {
                    if (cursorM7194V.moveToFirst()) {
                        lValueOf = Long.valueOf(cursorM7194V.getLong(0));
                        cursorM7194V.close();
                    } else {
                        cursorM7194V.close();
                        lValueOf = null;
                    }
                    long jLongValue2 = lValueOf.longValue();
                    Cursor cursorM7194V2 = ob2Var.m5840g("PRAGMA page_size").m7194V();
                    try {
                        if (cursorM7194V2.moveToFirst()) {
                            lValueOf2 = Long.valueOf(cursorM7194V2.getLong(0));
                            cursorM7194V2.close();
                        } else {
                            cursorM7194V2.close();
                            lValueOf2 = null;
                        }
                        long jLongValue3 = lValueOf2.longValue() * jLongValue2;
                        if (jLongValue3 < 104857600) {
                            xx0.m8677e(1, "LruGarbageCollector", "Garbage collection skipped; Cache size " + jLongValue3 + " is lower than threshold 104857600", new Object[0]);
                            return new tg1();
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ob2 ob2Var2 = jb2Var.f6110a;
                        long j = ob2Var2.f8926c.f12731f;
                        Cursor cursorM7194V3 = ob2Var2.m5840g("SELECT COUNT(*) FROM (SELECT sequence_number FROM target_documents GROUP BY path HAVING COUNT(*) = 1 AND target_id = 0)").m7194V();
                        try {
                            Long lValueOf3 = cursorM7194V3.moveToFirst() ? Long.valueOf(cursorM7194V3.getLong(0)) : null;
                            cursorM7194V3.close();
                            int iLongValue = (int) (0.1f * (lValueOf3.longValue() + j));
                            if (iLongValue > 1000) {
                                xx0.m8677e(1, "LruGarbageCollector", hl0.m3740e(iLongValue, "Capping sequence numbers to collect down to the maximum of 1000 from "), new Object[0]);
                                i = 1000;
                            } else {
                                i = iLongValue;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            if (i == 0) {
                                jLongValue = -1;
                            } else {
                                final ug1 ug1Var = new ug1(i, 0);
                                InterfaceC1075yw interfaceC1075yw = new InterfaceC1075yw() { // from class: rg1
                                    @Override // p000.InterfaceC1075yw
                                    public final void accept(Object obj2) {
                                        int i7 = i4;
                                        ug1 ug1Var2 = ug1Var;
                                        switch (i7) {
                                            case 0:
                                                ug1Var2.m7692b(Long.valueOf(((ip2) obj2).f5715c));
                                                break;
                                            default:
                                                ug1Var2.m7692b((Long) obj2);
                                                break;
                                        }
                                    }
                                };
                                ub2 ub2Var = jb2Var.f6110a.f8926c;
                                Cursor cursorM7194V4 = ub2Var.f12726a.m5840g("SELECT target_proto FROM targets").m7194V();
                                while (cursorM7194V4.moveToNext()) {
                                    try {
                                        interfaceC1075yw.accept(ub2Var.m7676a(cursorM7194V4.getBlob(0)));
                                    } catch (Throwable th) {
                                        if (cursorM7194V4 == null) {
                                            throw th;
                                        }
                                        try {
                                            cursorM7194V4.close();
                                            throw th;
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                            throw th;
                                        }
                                    }
                                }
                                cursorM7194V4.close();
                                InterfaceC1075yw interfaceC1075yw2 = new InterfaceC1075yw() { // from class: rg1
                                    @Override // p000.InterfaceC1075yw
                                    public final void accept(Object obj2) {
                                        int i7 = i3;
                                        ug1 ug1Var2 = ug1Var;
                                        switch (i7) {
                                            case 0:
                                                ug1Var2.m7692b(Long.valueOf(((ip2) obj2).f5715c));
                                                break;
                                            default:
                                                ug1Var2.m7692b((Long) obj2);
                                                break;
                                        }
                                    }
                                };
                                Cursor cursorM7194V5 = jb2Var.f6110a.m5840g("select sequence_number from target_documents group by path having COUNT(*) = 1 AND target_id = 0").m7194V();
                                while (cursorM7194V5.moveToNext()) {
                                    try {
                                        interfaceC1075yw2.accept(Long.valueOf(cursorM7194V5.getLong(0)));
                                    } catch (Throwable th3) {
                                        if (cursorM7194V5 == null) {
                                            throw th3;
                                        }
                                        try {
                                            cursorM7194V5.close();
                                            throw th3;
                                        } catch (Throwable th4) {
                                            th3.addSuppressed(th4);
                                            throw th3;
                                        }
                                    }
                                }
                                cursorM7194V5.close();
                                jLongValue = ((Long) ((PriorityQueue) ug1Var.f12786c).peek()).longValue();
                            }
                            long j2 = jLongValue;
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            ub2 ub2Var2 = jb2Var.f6110a.f8926c;
                            int[] iArr = new int[1];
                            s31 s31VarM5840g = ub2Var2.f12726a.m5840g("SELECT target_id FROM targets WHERE last_listen_sequence_number <= ?");
                            s31VarM5840g.m7203m(Long.valueOf(j2));
                            s31VarM5840g.m7209t(new kb2(ub2Var2, sparseArray, iArr, 2));
                            ub2Var2.m7681f();
                            int i7 = iArr[0];
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            ob2 ob2Var3 = jb2Var.f6110a;
                            int[] iArr2 = new int[1];
                            ArrayList arrayList2 = new ArrayList();
                            v82[] v82VarArr = {v82.f13205b};
                            while (true) {
                                s31 s31VarM5840g2 = ob2Var3.m5840g("select path from target_documents group by path having COUNT(*) = 1 AND target_id = 0 AND sequence_number <= ? AND path > ? LIMIT ?");
                                int i8 = i4;
                                long j3 = jCurrentTimeMillis;
                                s31VarM5840g2.m7203m(Long.valueOf(j2), mb1.m5304h(v82VarArr[i4]), 100);
                                ob2 ob2Var4 = ob2Var3;
                                if (s31VarM5840g2.m7209t(new ib2(jb2Var, iArr2, arrayList2, v82VarArr, 0)) != 100) {
                                    ob2Var4.f8927d.m4062g0(arrayList2);
                                    int i9 = iArr2[i8];
                                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                                    String strM3744i = hl0.m3744i(new StringBuilder("LRU Garbage Collection:\n\tCounted targets in "), jCurrentTimeMillis2 - j3, "ms\n");
                                    Locale locale = Locale.ROOT;
                                    String strConcat = strM3744i.concat("\tDetermined least recently used " + i + " sequence numbers in " + (jCurrentTimeMillis3 - jCurrentTimeMillis2) + "ms\n").concat("\tRemoved " + i7 + " targets in " + (jCurrentTimeMillis4 - jCurrentTimeMillis3) + "ms\n").concat("\tRemoved " + i9 + " documents in " + (jCurrentTimeMillis5 - jCurrentTimeMillis4) + "ms\n");
                                    StringBuilder sb = new StringBuilder("Total Duration: ");
                                    sb.append(jCurrentTimeMillis5 - j3);
                                    sb.append("ms");
                                    xx0.m8677e(1, "LruGarbageCollector", strConcat.concat(sb.toString()), new Object[i8]);
                                    return new tg1();
                                }
                                ob2Var3 = ob2Var4;
                                i4 = i8;
                                jCurrentTimeMillis = j3;
                            }
                            break;
                        } catch (Throwable th5) {
                            if (cursorM7194V3 == null) {
                                throw th5;
                            }
                            try {
                                cursorM7194V3.close();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } catch (Throwable th7) {
                        if (cursorM7194V2 == null) {
                            throw th7;
                        }
                        try {
                            cursorM7194V2.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                } catch (Throwable th9) {
                    if (cursorM7194V == null) {
                        throw th9;
                    }
                    try {
                        cursorM7194V.close();
                        throw th9;
                    } catch (Throwable th10) {
                        th9.addSuppressed(th10);
                        throw th9;
                    }
                }
                break;
        }
    }

    @Override // p000.InterfaceC0500jm
    public void onCancel() {
        Animator animator = (Animator) this.f1143b;
        ui2 ui2Var = (ui2) this.f1144c;
        animator.end();
        if (at0.m668F(2)) {
            ui2Var.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x010d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121  */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        boolean z;
        final String str;
        final String str2;
        String string;
        String string2;
        String string3;
        kotlinData = null;
        kotlinData = null;
        String kotlinData = null;
        switch (this.f1142a) {
            case 9:
                ((FirebaseMessagingService) this.f1143b).m1754a((Intent) this.f1144c);
                break;
            case 10:
                uj0 uj0Var = (uj0) this.f1143b;
                RunnableC0590m1 runnableC0590m1 = (RunnableC0590m1) this.f1144c;
                task.getClass();
                uj0Var.f12837f0.removeCallbacks(runnableC0590m1);
                if (!uj0Var.f12841j0) {
                    if (!task.isSuccessful()) {
                        uj0Var.m7764X(false);
                        Exception exception = task.getException();
                        vm0 vm0Var = exception instanceof vm0 ? (vm0) exception : null;
                        if (vm0Var != null) {
                            File file = C0661nz.f8742a;
                            String str3 = "Sending feedback failed: " + vm0Var.f13444a;
                            File file2 = C0661nz.f8742a;
                            if (file2 != null) {
                                C0661nz.m5721S(file2, "FEEDBACK", str3, vm0Var);
                            }
                        } else {
                            File file3 = C0661nz.f8742a;
                            Exception exception2 = task.getException();
                            File file4 = C0661nz.f8742a;
                            if (file4 != null) {
                                C0661nz.m5721S(file4, "FEEDBACK", "Sending feedback failed", exception2);
                            }
                        }
                        ks0 ks0VarM3852m = uj0Var.m3852m();
                        if (ks0VarM3852m != null) {
                            ae0.m158j(ks0VarM3852m, "error_outline", "Couldn't send", "Check your internet connection and try again.", null, null, null, "Close", null, null, null, 16240);
                        }
                        break;
                    } else {
                        uj0Var.f12841j0 = true;
                        ks0 ks0VarM3852m2 = uj0Var.m3852m();
                        if (ks0VarM3852m2 != null) {
                            at0 at0VarM3857r = uj0Var.m3857r();
                            if (uj0Var.f12836e0 != null) {
                                at0VarM3857r.m681N();
                            }
                            ae0.m158j(ks0VarM3852m2, "check_circle", uj0Var.m7763W() ? "Request sent" : "Report sent", uj0Var.m7763W() ? "Thanks! We will review your request and add it if possible." : "Thanks! We will look into this problem as soon as we can.", null, null, null, "Close", null, null, null, 16240);
                            break;
                        }
                    }
                }
                break;
            default:
                final gv0 gv0Var = (gv0) this.f1143b;
                final String str4 = (String) this.f1144c;
                hv0 hv0Var = hv0.f5238a;
                task.getClass();
                if (!task.isSuccessful()) {
                    gv0Var.f4700b.m7180G();
                    Toast.makeText(gv0Var.f4699a, "Couldn't create the link. Try again.", 1).show();
                    hv0.m3888d(gv0Var, str4);
                } else {
                    Object objM7408b = ((t20) task.getResult()).m7407a("url").m7408b();
                    String string4 = (objM7408b == null || (string3 = objM7408b.toString()) == null) ? null : al2.m275d0(string3).toString();
                    String str5 = string4 == null ? "" : string4;
                    Object objM7408b2 = ((t20) task.getResult()).m7407a("key").m7408b();
                    String string5 = (objM7408b2 == null || (string2 = objM7408b2.toString()) == null) ? null : al2.m275d0(string2).toString();
                    final String str6 = string5 == null ? "" : string5;
                    Object objM7408b3 = ((t20) task.getResult()).m7407a("scriptUrl").m7408b();
                    String string6 = (objM7408b3 == null || (string = objM7408b3.toString()) == null) ? null : al2.m275d0(string).toString();
                    String str7 = string6 != null ? string6 : "";
                    Object objM7408b4 = ((t20) task.getResult()).m7407a("usePost").m7408b();
                    if (!mb1.m5298b(objM7408b4, Boolean.TRUE)) {
                        String str8 = objM7408b4 instanceof String ? (String) objM7408b4 : null;
                        z = il2.m4149C(str8 != null ? al2.m275d0(str8).toString() : null, "true");
                    }
                    if (z) {
                        kotlinData = NativeBridge.INSTANCE.decrypt(str5);
                    } else if (!z) {
                        if (!al2.m260O(str5) && !al2.m260O(str6) && !al2.m260O(str7)) {
                            String str9 = str7;
                            kotlinData = NativeBridge.INSTANCE.getKotlinData(1, str6, str5, str9, str4);
                            str = str9;
                            str4 = str4;
                        }
                        str2 = kotlinData;
                        if (str2 == null) {
                            final boolean z2 = z;
                            by0.m1226A("link-resolve", new tt0() { // from class: fv0
                                @Override // p000.tt0
                                public final Object invoke() {
                                    String string7;
                                    boolean z3 = z2;
                                    String str10 = str4;
                                    String str11 = str2;
                                    String str12 = "";
                                    String str13 = null;
                                    try {
                                        if (z3) {
                                            String kotlinData2 = NativeBridge.INSTANCE.getKotlinData(5, str6, str, str10, null);
                                            if (!al2.m260O(str11) && kotlinData2 != null && !al2.m260O(kotlinData2)) {
                                                Request.Builder builder = new Request.Builder();
                                                builder.m5973c(str11);
                                                int i = RequestBody.f9314a;
                                                b62 b62Var = MediaType.f9239c;
                                                builder.m5972b("POST", RequestBody.Companion.m5974a(kotlinData2, MediaType.Companion.m5967a("application/json")));
                                                Request request = new Request(builder);
                                                OkHttpClient okHttpClientM2481c = dz0.m2481c();
                                                okHttpClientM2481c.getClass();
                                                Response responseM6059c = new RealCall(okHttpClientM2481c, request).m6059c();
                                                try {
                                                    String string8 = al2.m275d0(responseM6059c.f9324m.m5978x()).toString();
                                                    if (string8 != null) {
                                                        str12 = string8;
                                                    }
                                                    JSONObject jSONObject = new JSONObject(str12);
                                                    String strOptString = jSONObject.optString("shortenedUrl");
                                                    strOptString.getClass();
                                                    string7 = al2.m275d0(strOptString).toString();
                                                    if (!mb1.m5298b(jSONObject.optString("status"), "success") || string7.length() <= 0) {
                                                        string7 = null;
                                                    }
                                                    responseM6059c.close();
                                                    str13 = string7;
                                                } catch (Throwable th) {
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th2) {
                                                        ho3.m3799c(responseM6059c, th);
                                                        throw th2;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (z3) {
                                                p41.m6402a();
                                                return null;
                                            }
                                            OkHttpClient okHttpClientM2481c2 = dz0.m2481c();
                                            Request.Builder builder2 = new Request.Builder();
                                            builder2.m5973c(str11);
                                            Request request2 = new Request(builder2);
                                            okHttpClientM2481c2.getClass();
                                            Response responseM6059c2 = new RealCall(okHttpClientM2481c2, request2).m6059c();
                                            try {
                                                String string9 = al2.m275d0(responseM6059c2.f9324m.m5978x()).toString();
                                                if (string9 != null) {
                                                    str12 = string9;
                                                }
                                                JSONObject jSONObject2 = new JSONObject(str12);
                                                String strOptString2 = jSONObject2.optString("shortenedUrl");
                                                strOptString2.getClass();
                                                string7 = al2.m275d0(strOptString2).toString();
                                                if (!mb1.m5298b(jSONObject2.optString("status"), "success") || !il2.m4153G(string7, "http", false)) {
                                                    string7 = null;
                                                }
                                                responseM6059c2.close();
                                                str13 = string7;
                                            } catch (Throwable th3) {
                                                try {
                                                    throw th3;
                                                } catch (Throwable th4) {
                                                    ho3.m3799c(responseM6059c2, th3);
                                                    throw th4;
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    hv0.f5239b.post(new RunnableC0563lb(gv0Var, str13, str10, 14));
                                    return fu2.f4218a;
                                }
                            }, 23);
                        } else {
                            gv0Var.f4700b.m7180G();
                            Toast.makeText(gv0Var.f4699a, "Free activation isn't available right now.", 1).show();
                            hv0.m3888d(gv0Var, str4);
                        }
                    } else {
                        p41.m6402a();
                    }
                    str = str7;
                    str2 = kotlinData;
                    if (str2 == null) {
                        final boolean z3 = z;
                        by0.m1226A("link-resolve", new tt0() { // from class: fv0
                            @Override // p000.tt0
                            public final Object invoke() {
                                String string7;
                                boolean z4 = z3;
                                String str10 = str4;
                                String str11 = str2;
                                String str12 = "";
                                String str13 = null;
                                try {
                                    if (z4) {
                                        String kotlinData2 = NativeBridge.INSTANCE.getKotlinData(5, str6, str, str10, null);
                                        if (!al2.m260O(str11) && kotlinData2 != null && !al2.m260O(kotlinData2)) {
                                            Request.Builder builder = new Request.Builder();
                                            builder.m5973c(str11);
                                            int i = RequestBody.f9314a;
                                            b62 b62Var = MediaType.f9239c;
                                            builder.m5972b("POST", RequestBody.Companion.m5974a(kotlinData2, MediaType.Companion.m5967a("application/json")));
                                            Request request = new Request(builder);
                                            OkHttpClient okHttpClientM2481c = dz0.m2481c();
                                            okHttpClientM2481c.getClass();
                                            Response responseM6059c = new RealCall(okHttpClientM2481c, request).m6059c();
                                            try {
                                                String string8 = al2.m275d0(responseM6059c.f9324m.m5978x()).toString();
                                                if (string8 != null) {
                                                    str12 = string8;
                                                }
                                                JSONObject jSONObject = new JSONObject(str12);
                                                String strOptString = jSONObject.optString("shortenedUrl");
                                                strOptString.getClass();
                                                string7 = al2.m275d0(strOptString).toString();
                                                if (!mb1.m5298b(jSONObject.optString("status"), "success") || string7.length() <= 0) {
                                                    string7 = null;
                                                }
                                                responseM6059c.close();
                                                str13 = string7;
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    ho3.m3799c(responseM6059c, th);
                                                    throw th2;
                                                }
                                            }
                                        }
                                    } else {
                                        if (z4) {
                                            p41.m6402a();
                                            return null;
                                        }
                                        OkHttpClient okHttpClientM2481c2 = dz0.m2481c();
                                        Request.Builder builder2 = new Request.Builder();
                                        builder2.m5973c(str11);
                                        Request request2 = new Request(builder2);
                                        okHttpClientM2481c2.getClass();
                                        Response responseM6059c2 = new RealCall(okHttpClientM2481c2, request2).m6059c();
                                        try {
                                            String string9 = al2.m275d0(responseM6059c2.f9324m.m5978x()).toString();
                                            if (string9 != null) {
                                                str12 = string9;
                                            }
                                            JSONObject jSONObject2 = new JSONObject(str12);
                                            String strOptString2 = jSONObject2.optString("shortenedUrl");
                                            strOptString2.getClass();
                                            string7 = al2.m275d0(strOptString2).toString();
                                            if (!mb1.m5298b(jSONObject2.optString("status"), "success") || !il2.m4153G(string7, "http", false)) {
                                                string7 = null;
                                            }
                                            responseM6059c2.close();
                                            str13 = string7;
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                ho3.m3799c(responseM6059c2, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                } catch (Throwable unused) {
                                }
                                hv0.f5239b.post(new RunnableC0563lb(gv0Var, str13, str10, 14));
                                return fu2.f4218a;
                            }
                        }, 23);
                    } else {
                        gv0Var.f4700b.m7180G();
                        Toast.makeText(gv0Var.f4699a, "Free activation isn't available right now.", 1).show();
                        hv0.m3888d(gv0Var, str4);
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        tw0 qw0Var;
        tw0 qw0Var2;
        int i = this.f1142a;
        Object obj = this.f1144c;
        Object obj2 = this.f1143b;
        int i2 = 0;
        switch (i) {
            case 4:
                i00 i00Var = (i00) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof C0826s6) && j00.f5913b.contains(Integer.valueOf(((C0826s6) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int iHashCode = str.hashCode();
                if (iHashCode != -1567968963) {
                    if (iHashCode != -154594663) {
                        if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                            qw0Var = new mr1(str2);
                        } else {
                            qw0Var = new uw0(str2, 2);
                        }
                    } else if (str.equals("GET_INTERRUPTED")) {
                        qw0Var = new uw0(str2, 0);
                    } else {
                        qw0Var = new uw0(str2, 2);
                    }
                } else if (str.equals("GET_CANCELED_TAG")) {
                    qw0Var = new qw0(str2);
                } else {
                    qw0Var = new uw0(str2, 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!x00.m8421a(cancellationSignal)) {
                    i00Var.m3916e().execute(new f00(i00Var, qw0Var, i2));
                    break;
                }
                break;
            default:
                p00 p00Var = (p00) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof C0826s6) && j00.f5913b.contains(Integer.valueOf(((C0826s6) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str4 = "During get sign-in intent, failure response from one tap: " + exc.getMessage();
                int iHashCode2 = str3.hashCode();
                if (iHashCode2 != -1567968963) {
                    if (iHashCode2 != -154594663) {
                        if (iHashCode2 == 1996705159 && str3.equals("GET_NO_CREDENTIALS")) {
                            qw0Var2 = new mr1(str4);
                        } else {
                            qw0Var2 = new uw0(str4, 2);
                        }
                    } else if (str3.equals("GET_INTERRUPTED")) {
                        qw0Var2 = new uw0(str4, 0);
                    } else {
                        qw0Var2 = new uw0(str4, 2);
                    }
                } else if (str3.equals("GET_CANCELED_TAG")) {
                    qw0Var2 = new qw0(str4);
                } else {
                    qw0Var2 = new uw0(str4, 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!x00.m8421a(cancellationSignal2)) {
                    p00Var.m6372e().execute(new o00(p00Var, qw0Var2, i2));
                    break;
                }
                break;
        }
    }

    @Override // p000.InterfaceC0813ru
    /* JADX INFO: renamed from: q */
    public Object mo167q(C0865t7 c0865t7) {
        int i = this.f1142a;
        Object obj = this.f1144c;
        String str = (String) this.f1143b;
        switch (i) {
            case 2:
                C0083bu c0083bu = (C0083bu) obj;
                try {
                    Trace.beginSection(str);
                    return c0083bu.f1452f.mo167q(c0865t7);
                } finally {
                    Trace.endSection();
                }
            default:
                return new C0603me(str, ((sb1) obj).mo6800a((Context) c0865t7.mo5687a(Context.class)));
        }
    }

    @Override // p000.InterfaceC1008x2
    public void run() {
        int i = this.f1142a;
        Object obj = this.f1144c;
        Object obj2 = this.f1143b;
        switch (i) {
            case 1:
                ((C0841sl) obj2).f12041d = (yj0) obj;
                return;
            case 7:
                na0 na0Var = (na0) obj2;
                fn0 fn0Var = (fn0) obj;
                vn1 vn1Var = (vn1) na0Var.f8325g;
                l41 l41Var = (l41) na0Var.f8327i;
                vn1Var.getClass();
                if (!l41Var.f7060b.f14484d) {
                    ((ln0) vn1Var.f13470c).m5106c().addOnSuccessListener(vn1Var.f13474g, new v00(vn1Var, l41Var, fn0Var, 6));
                }
                Iterator it = vn1Var.f13473f.f12300d.values().iterator();
                if (it.hasNext()) {
                    throw hl0.m3739d(it);
                }
                return;
            case 8:
                na0 na0Var2 = (na0) obj2;
                en0 en0Var = (en0) obj;
                vn1 vn1Var2 = (vn1) na0Var2.f8325g;
                l41 l41Var2 = (l41) na0Var2.f8327i;
                vn1Var2.getClass();
                if (!l41Var2.f7060b.f14484d) {
                    ((ln0) vn1Var2.f13470c).m5106c().addOnSuccessListener(vn1Var2.f13474g, new v00(vn1Var2, l41Var2, en0Var, 7));
                    vn1Var2.m8021c(l41Var2, "fiam_dismiss", false);
                }
                Iterator it2 = vn1Var2.f13473f.f12299c.values().iterator();
                if (it2.hasNext()) {
                    throw hl0.m3739d(it2);
                }
                return;
            default:
                d42 d42Var = (d42) obj2;
                d42Var.getClass();
                d42Var.f2853c = xj1.m8563a((a42) obj);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f1142a) {
            case 13:
                C0865t7 c0865t7 = (C0865t7) this.f1143b;
                pn1 pn1Var = (pn1) this.f1144c;
                c0865t7.getClass();
                return Tasks.forResult(((ah1) task.getResult()).mo2354g(pn1Var, (C0499jl) c0865t7.f12274c));
            default:
                ev1 ev1Var = (ev1) this.f1143b;
                String str = (String) this.f1144c;
                synchronized (ev1Var) {
                    ((C0942va) ev1Var.f3683c).remove(str);
                    break;
                }
                return task;
        }
    }
}
