package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.zacm;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class v53 implements yy0, zy0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC0558l6 f13169b;

    /* JADX INFO: renamed from: c */
    public final C0864t6 f13170c;

    /* JADX INFO: renamed from: d */
    public final p53 f13171d;

    /* JADX INFO: renamed from: g */
    public final int f13174g;

    /* JADX INFO: renamed from: h */
    public final zacm f13175h;

    /* JADX INFO: renamed from: i */
    public boolean f13176i;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ az0 f13180m;

    /* JADX INFO: renamed from: a */
    public final LinkedList f13168a = new LinkedList();

    /* JADX INFO: renamed from: e */
    public final HashSet f13172e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final HashMap f13173f = new HashMap();

    /* JADX INFO: renamed from: j */
    public final ArrayList f13177j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public C0926uv f13178k = null;

    /* JADX INFO: renamed from: l */
    public int f13179l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public v53(az0 az0Var, uy0 uy0Var) {
        this.f13180m = az0Var;
        Looper looper = az0Var.f1063m.getLooper();
        o51 o51VarM7850a = uy0Var.m7850a();
        C0359fr c0359fr = new C0359fr((C1016xa) o51VarM7850a.f8859b, (String) o51VarM7850a.f8860c, (String) o51VarM7850a.f8861d);
        AbstractC0449i6 abstractC0449i6 = (AbstractC0449i6) uy0Var.f13047d.f1599b;
        do0.m2306i(abstractC0449i6);
        InterfaceC0558l6 interfaceC0558l6Mo3278a = abstractC0449i6.mo3278a(uy0Var.f13044a, looper, c0359fr, uy0Var.f13048e, this, this);
        ja2 ja2Var = uy0Var.f13046c;
        if (ja2Var == null || !(interfaceC0558l6Mo3278a instanceof AbstractC0679og)) {
            String str = uy0Var.f13045b;
            if (str != null && (interfaceC0558l6Mo3278a instanceof AbstractC0679og)) {
                ((AbstractC0679og) interfaceC0558l6Mo3278a).f9009r = str;
            }
        } else {
            ((AbstractC0679og) interfaceC0558l6Mo3278a).f9010s = ja2Var;
        }
        this.f13169b = interfaceC0558l6Mo3278a;
        this.f13170c = uy0Var.f13049f;
        this.f13171d = new p53();
        this.f13174g = uy0Var.f13051h;
        if (!interfaceC0558l6Mo3278a.mo4964c()) {
            this.f13175h = null;
            return;
        }
        Context context = az0Var.f1055e;
        a73 a73Var = az0Var.f1063m;
        o51 o51VarM7850a2 = uy0Var.m7850a();
        this.f13175h = new zacm(context, a73Var, new C0359fr((C1016xa) o51VarM7850a2.f8859b, (String) o51VarM7850a2.f8860c, (String) o51VarM7850a2.f8861d));
    }

    /* JADX INFO: renamed from: a */
    public final void m7906a() {
        az0 az0Var = this.f13180m;
        do0.m2303f(az0Var.f1063m);
        this.f13178k = null;
        m7914i(C0926uv.f13006f);
        if (this.f13176i) {
            a73 a73Var = az0Var.f1063m;
            C0864t6 c0864t6 = this.f13170c;
            a73Var.removeMessages(11, c0864t6);
            az0Var.f1063m.removeMessages(9, c0864t6);
            this.f13176i = false;
        }
        Iterator it = this.f13173f.values().iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
        m7909d();
        m7913h();
    }

    /* JADX INFO: renamed from: b */
    public final void m7907b(int i) {
        do0.m2303f(this.f13180m.f1063m);
        this.f13178k = null;
        this.f13176i = true;
        String str = ((AbstractC0679og) this.f13169b).f8992a;
        p53 p53Var = this.f13171d;
        p53Var.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        p53Var.m6419a(new Status(20, sb.toString(), null, null), true);
        C0864t6 c0864t6 = this.f13170c;
        az0 az0Var = this.f13180m;
        a73 a73Var = az0Var.f1063m;
        a73Var.sendMessageDelayed(Message.obtain(a73Var, 9, c0864t6), 5000L);
        a73 a73Var2 = az0Var.f1063m;
        a73Var2.sendMessageDelayed(Message.obtain(a73Var2, 11, c0864t6), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) az0Var.f1057g.f12164b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f13173f.values().iterator();
        if (it.hasNext()) {
            throw hl0.m3739d(it);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7908c(C0926uv c0926uv) {
        synchronized (az0.f1049q) {
            this.f13180m.getClass();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m7909d() {
        LinkedList linkedList = this.f13168a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r63 r63Var = (r63) arrayList.get(i);
            if (!((AbstractC0679og) this.f13169b).m5870m()) {
                return;
            }
            if (m7910e(r63Var)) {
                linkedList.remove(r63Var);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7910e(r63 r63Var) {
        if (!(r63Var instanceof a63)) {
            p53 p53Var = this.f13171d;
            InterfaceC0558l6 interfaceC0558l6 = this.f13169b;
            r63Var.mo4695c(p53Var, interfaceC0558l6.mo4964c());
            try {
                r63Var.mo4696d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                interfaceC0558l6.mo4492a("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        a63 a63Var = (a63) r63Var;
        rj0[] rj0VarArrMo100f = a63Var.mo100f(this);
        rj0 rj0Var = null;
        if (rj0VarArrMo100f != null && rj0VarArrMo100f.length != 0) {
            vk3 vk3Var = ((AbstractC0679og) this.f13169b).f9013v;
            rj0[] rj0VarArr = vk3Var == null ? null : vk3Var.f13407b;
            if (rj0VarArr == null) {
                rj0VarArr = new rj0[0];
            }
            C0942va c0942va = new C0942va(rj0VarArr.length);
            for (rj0 rj0Var2 : rj0VarArr) {
                c0942va.put(rj0Var2.f11565a, Long.valueOf(rj0Var2.m7036c()));
            }
            for (rj0 rj0Var3 : rj0VarArrMo100f) {
                Long l = (Long) c0942va.get(rj0Var3.f11565a);
                if (l == null || l.longValue() < rj0Var3.m7036c()) {
                    rj0Var = rj0Var3;
                    break;
                }
            }
        }
        if (rj0Var == null) {
            p53 p53Var2 = this.f13171d;
            InterfaceC0558l6 interfaceC0558l7 = this.f13169b;
            r63Var.mo4695c(p53Var2, interfaceC0558l7.mo4964c());
            try {
                r63Var.mo4696d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                interfaceC0558l7.mo4492a("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.f13169b.getClass().getName();
        String str = rj0Var.f11565a;
        long jM7036c = rj0Var.m7036c();
        StringBuilder sb = new StringBuilder(name.length() + 53 + String.valueOf(str).length() + 2 + String.valueOf(jM7036c).length() + 2);
        sb.append(name);
        sb.append(" could not execute call because it requires feature (");
        sb.append(str);
        sb.append(", ");
        sb.append(jM7036c);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        az0 az0Var = this.f13180m;
        if (!az0Var.f1064n || !a63Var.mo101g(this)) {
            a63Var.mo4694b(new av2(rj0Var));
            return true;
        }
        int iMo102h = a63Var.mo102h(this);
        w53 w53Var = new w53(this.f13170c, rj0Var);
        ArrayList arrayList = this.f13177j;
        int iIndexOf = arrayList.indexOf(w53Var);
        if (iIndexOf >= 0) {
            w53 w53Var2 = (w53) arrayList.get(iIndexOf);
            az0Var.f1063m.removeMessages(15, w53Var2);
            az0Var.f1063m.sendMessageDelayed(Message.obtain(az0Var.f1063m, 15, w53Var2), 5000L);
            return false;
        }
        arrayList.add(w53Var);
        az0Var.f1063m.sendMessageDelayed(Message.obtain(az0Var.f1063m, 15, w53Var), 5000L);
        az0Var.f1063m.sendMessageDelayed(Message.obtain(az0Var.f1063m, 16, w53Var), 120000L);
        C0926uv c0926uv = new C0926uv(1, 2, null, null, Integer.valueOf(iMo102h));
        if (m7908c(c0926uv)) {
            String str2 = rj0Var.f11565a;
            long jM7036c2 = rj0Var.m7036c();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jM7036c2).length());
            sb2.append("A dialog should be displayed for missing feature: ");
            sb2.append(str2);
            sb2.append(", version: ");
            sb2.append(jM7036c2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (az0Var.m798f(c0926uv, this.f13174g)) {
            String str3 = rj0Var.f11565a;
            long jM7036c3 = rj0Var.m7036c();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jM7036c3).length());
            sb3.append("Notification displayed for missing feature: ");
            sb3.append(str3);
            sb3.append(", version: ");
            sb3.append(jM7036c3);
            Log.w("GoogleApiManager", sb3.toString());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m7911f(Status status, Exception exc, boolean z) {
        do0.m2303f(this.f13180m.f1063m);
        if ((status == null) == (exc == null)) {
            pt1.m6581o("Status XOR exception should be null");
            return;
        }
        Iterator it = this.f13168a.iterator();
        while (it.hasNext()) {
            r63 r63Var = (r63) it.next();
            if (!z || r63Var.f11385a == 2) {
                if (status != null) {
                    r63Var.mo4693a(status);
                } else {
                    r63Var.mo4694b(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7912g(Status status) {
        do0.m2303f(this.f13180m.f1063m);
        m7911f(status, null, false);
    }

    /* JADX INFO: renamed from: h */
    public final void m7913h() {
        az0 az0Var = this.f13180m;
        a73 a73Var = az0Var.f1063m;
        C0864t6 c0864t6 = this.f13170c;
        a73Var.removeMessages(12, c0864t6);
        a73 a73Var2 = az0Var.f1063m;
        a73Var2.sendMessageDelayed(a73Var2.obtainMessage(12, c0864t6), az0Var.f1051a);
    }

    /* JADX INFO: renamed from: i */
    public final void m7914i(C0926uv c0926uv) {
        HashSet hashSet = this.f13172e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            qm0.m6792b();
            return;
        }
        if (gf2.m3360n(c0926uv, C0926uv.f13006f)) {
            AbstractC0679og abstractC0679og = (AbstractC0679og) this.f13169b;
            if (!abstractC0679og.m5870m() || abstractC0679og.f8993b == null) {
                pt1.m6575i("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final void m7915j(C0926uv c0926uv) {
        do0.m2303f(this.f13180m.f1063m);
        InterfaceC0558l6 interfaceC0558l6 = this.f13169b;
        String name = interfaceC0558l6.getClass().getName();
        String strValueOf = String.valueOf(c0926uv);
        StringBuilder sb = new StringBuilder(name.length() + 25 + strValueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(strValueOf);
        interfaceC0558l6.mo4492a(sb.toString());
        m7916k(c0926uv, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m7916k(C0926uv c0926uv, RuntimeException runtimeException) {
        az0 az0Var = this.f13180m;
        do0.m2303f(az0Var.f1063m);
        zacm zacmVar = this.f13175h;
        if (zacmVar != null) {
            zacmVar.zad();
        }
        do0.m2303f(this.f13180m.f1063m);
        this.f13178k = null;
        SparseIntArray sparseIntArray = (SparseIntArray) az0Var.f1057g.f12164b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        m7914i(c0926uv);
        if ((this.f13169b instanceof d73) && c0926uv.f13008b != 24) {
            az0Var.f1052b = true;
            a73 a73Var = az0Var.f1063m;
            a73Var.sendMessageDelayed(a73Var.obtainMessage(19), 300000L);
        }
        int i = c0926uv.f13008b;
        if (i == 4) {
            m7912g(az0.f1048p);
            return;
        }
        if (i == 25) {
            m7912g(az0.m794c(this.f13170c, c0926uv));
            return;
        }
        LinkedList linkedList = this.f13168a;
        if (linkedList.isEmpty()) {
            this.f13178k = c0926uv;
            return;
        }
        if (runtimeException != null) {
            do0.m2303f(az0Var.f1063m);
            m7911f(null, runtimeException, false);
            return;
        }
        boolean z = az0Var.f1064n;
        C0864t6 c0864t6 = this.f13170c;
        if (!z) {
            m7912g(az0.m794c(c0864t6, c0926uv));
            return;
        }
        m7911f(az0.m794c(c0864t6, c0926uv), null, true);
        if (linkedList.isEmpty() || m7908c(c0926uv) || az0Var.m798f(c0926uv, this.f13174g)) {
            return;
        }
        if (c0926uv.f13008b == 18) {
            this.f13176i = true;
        }
        if (!this.f13176i) {
            m7912g(az0.m794c(c0864t6, c0926uv));
        } else {
            a73 a73Var2 = az0Var.f1063m;
            a73Var2.sendMessageDelayed(Message.obtain(a73Var2, 9, c0864t6), 5000L);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m7917l(r63 r63Var) {
        do0.m2303f(this.f13180m.f1063m);
        boolean zM5870m = ((AbstractC0679og) this.f13169b).m5870m();
        LinkedList linkedList = this.f13168a;
        if (zM5870m) {
            if (m7910e(r63Var)) {
                m7913h();
                return;
            } else {
                linkedList.add(r63Var);
                return;
            }
        }
        linkedList.add(r63Var);
        C0926uv c0926uv = this.f13178k;
        if (c0926uv == null || c0926uv.f13008b == 0 || c0926uv.f13009c == null) {
            m7919n();
        } else {
            m7916k(c0926uv, null);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7918m() {
        az0 az0Var = this.f13180m;
        do0.m2303f(az0Var.f1063m);
        Status status = az0.f1047o;
        m7912g(status);
        this.f13171d.m6419a(status, false);
        for (ge1 ge1Var : (ge1[]) this.f13173f.keySet().toArray(new ge1[0])) {
            m7917l(new q63(null, new TaskCompletionSource()));
        }
        m7914i(new C0926uv(4, null, null));
        if (((AbstractC0679og) this.f13169b).m5870m()) {
            az0Var.f1063m.post(new pm2(new b02(this), 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: n */
    public final void m7919n() {
        az0 az0Var = this.f13180m;
        do0.m2303f(az0Var.f1063m);
        InterfaceC0558l6 interfaceC0558l6 = this.f13169b;
        if (((AbstractC0679og) interfaceC0558l6).m5870m()) {
            return;
        }
        AbstractC0679og abstractC0679og = (AbstractC0679og) interfaceC0558l6;
        if (abstractC0679og.m5871n()) {
            return;
        }
        try {
            int iM7393t = az0Var.f1057g.m7393t(az0Var.f1055e, interfaceC0558l6);
            if (iM7393t != 0) {
                C0926uv c0926uv = new C0926uv(iM7393t, null, null);
                String name = interfaceC0558l6.getClass().getName();
                String string = c0926uv.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                m7916k(c0926uv, null);
                return;
            }
            pn1 pn1Var = new pn1(az0Var, interfaceC0558l6, this.f13170c);
            if (interfaceC0558l6.mo4964c()) {
                zacm zacmVar = this.f13175h;
                do0.m2306i(zacmVar);
                zacmVar.zac(pn1Var);
            }
            try {
                abstractC0679og.f9000i = pn1Var;
                abstractC0679og.m5873q(2, null);
            } catch (SecurityException e) {
                m7916k(new C0926uv(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            m7916k(new C0926uv(10, null, null), e2);
        }
    }

    @Override // p000.yy0
    public final void onConnected(Bundle bundle) {
        az0 az0Var = this.f13180m;
        if (Looper.myLooper() == az0Var.f1063m.getLooper()) {
            m7906a();
        } else {
            az0Var.f1063m.post(new pm2(this, 6));
        }
    }

    @Override // p000.zy0
    public final void onConnectionFailed(C0926uv c0926uv) {
        m7916k(c0926uv, null);
    }

    @Override // p000.yy0
    public final void onConnectionSuspended(int i) {
        az0 az0Var = this.f13180m;
        if (Looper.myLooper() == az0Var.f1063m.getLooper()) {
            m7907b(i);
        } else {
            az0Var.f1063m.post(new RunnableC0627n1(i, this, 6));
        }
    }
}
