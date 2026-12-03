package p000;

import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t00 implements OnFailureListener, InterfaceC0500jm, um2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f12168a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12169b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12170c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f12171d;

    public /* synthetic */ t00(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f12168a = obj;
        this.f12169b = obj2;
        this.f12170c = obj3;
        this.f12171d = obj4;
    }

    /* JADX INFO: renamed from: a */
    public void m7403a(vv2 vv2Var) {
        C0463il c0463il = (C0463il) this.f12168a;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f12169b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f12170c;
        C0980wb c0980wb = (C0980wb) this.f12171d;
        int i = 0;
        if (!atomicBoolean.compareAndSet(false, true)) {
            c0980wb.m8222c(new bo0(i, c0463il, vv2Var));
        } else {
            iw2.m4271v(!taskCompletionSource.getTask().isComplete(), "Already fulfilled first user task", new Object[0]);
            taskCompletionSource.setResult(vv2Var);
        }
    }

    @Override // p000.um2
    public Object get() {
        C1019xd c1019xd = (C1019xd) this.f12168a;
        HashSet hashSet = (HashSet) this.f12169b;
        List<np1> list = (List) this.f12170c;
        fr2 fr2Var = (fr2) this.f12171d;
        HashMap mapM4032E = ((if2) c1019xd.f14353f).m4032E(hashSet);
        HashSet hashSet2 = new HashSet();
        for (Map.Entry entry : mapM4032E.entrySet()) {
            if (!((kp1) entry.getValue()).m4852e()) {
                hashSet2.add((jb0) entry.getKey());
            }
        }
        if2 if2Var = (if2) c1019xd.f14354g;
        if2Var.getClass();
        HashMap map = new HashMap();
        if2Var.m4056d0(map, mapM4032E.keySet());
        HashMap mapM4081t = if2Var.m4081t(mapM4032E, map, new HashSet());
        ArrayList arrayList = new ArrayList();
        for (np1 np1Var : list) {
            kp1 kp1Var = ((rv1) mapM4081t.get(np1Var.f8636a)).f11688a;
            zs1 zs1Var = null;
            for (rk0 rk0Var : np1Var.f8638c) {
                gx2 gx2VarMo1034c = rk0Var.f11579b.mo1034c(kp1Var.f6894e.m9255e(rk0Var.f11578a));
                if (gx2VarMo1034c != null) {
                    if (zs1Var == null) {
                        zs1Var = new zs1();
                    }
                    zs1Var.m9256f(rk0Var.f11578a, gx2VarMo1034c);
                }
            }
            if (zs1Var != null) {
                arrayList.add(new fw1(np1Var.f8636a, zs1Var, zs1.m9251c(zs1Var.m9254b().m3555P()), new uy1(null, Boolean.TRUE)));
            }
        }
        C0482j4 c0482j4 = (C0482j4) c1019xd.f14351d;
        int i = c0482j4.f5987a;
        c0482j4.f5987a = i + 1;
        op1 op1Var = new op1(i, fr2Var, arrayList, list);
        C0777qv c0777qv = (C0777qv) c0482j4.f5989c;
        c0777qv.getClass();
        b43 b43VarM1292D = c43.m1292D();
        b43VarM1292D.m3527d();
        c43 c43Var = (c43) b43VarM1292D.f4710b;
        int i2 = op1Var.f9901a;
        c43.m1295t(c43Var, i2);
        x30 x30Var = (x30) c0777qv.f11180b;
        er2 er2VarM8453l = x30.m8453l(op1Var.f9902b);
        b43VarM1292D.m3527d();
        c43.m1298w((c43) b43VarM1292D.f4710b, er2VarM8453l);
        ArrayList arrayList2 = op1Var.f9903c;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            a43 a43VarM8460i = x30Var.m8460i((np1) obj);
            b43VarM1292D.m3527d();
            c43.m1296u((c43) b43VarM1292D.f4710b, a43VarM8460i);
        }
        Iterator it = op1Var.f9904d.iterator();
        while (it.hasNext()) {
            a43 a43VarM8460i2 = x30Var.m8460i((np1) it.next());
            b43VarM1292D.m3527d();
            c43.m1297v((c43) b43VarM1292D.f4710b, a43VarM8460i2);
        }
        c43 c43Var2 = (c43) b43VarM1292D.m3525b();
        ob2 ob2Var = (ob2) c0482j4.f5988b;
        String str = (String) c0482j4.f5991e;
        ob2Var.m5835b("INSERT INTO mutations (uid, batch_id, mutations) VALUES (?, ?, ?)", str, Integer.valueOf(i), c43Var2.m6880d());
        HashSet hashSet3 = new HashSet();
        SQLiteStatement sQLiteStatementCompileStatement = ob2Var.f8930g.compileStatement("INSERT INTO document_mutations (uid, path, batch_id) VALUES (?, ?, ?)");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            jb0 jb0Var = ((np1) it2.next()).f8636a;
            if (hashSet3.add(jb0Var)) {
                Object[] objArr = {str, mb1.m5304h(jb0Var.f6106a), Integer.valueOf(i)};
                sQLiteStatementCompileStatement.clearBindings();
                ob2.m5834a(sQLiteStatementCompileStatement, objArr);
                sQLiteStatementCompileStatement.executeUpdateDelete();
                ((hb2) c0482j4.f5990d).m3675a(jb0Var.m4440s());
            }
        }
        HashMap map2 = new HashMap();
        for (jb0 jb0Var2 : op1Var.m6285b()) {
            kp1 kp1Var2 = ((rv1) mapM4081t.get(jb0Var2)).f11688a;
            mk0 mk0VarM6284a = op1Var.m6284a(kp1Var2, ((rv1) mapM4081t.get(jb0Var2)).f11689b);
            if (hashSet2.contains(jb0Var2)) {
                mk0VarM6284a = null;
            }
            np1 np1VarM5667c = np1.m5667c(kp1Var2, mk0VarM6284a);
            if (np1VarM5667c != null) {
                map2.put(jb0Var2, np1VarM5667c);
            }
            if (!kp1Var2.m4852e()) {
                kp1Var2.m4849b(gi2.f4541b);
            }
        }
        ((s31) c1019xd.f14352e).m7191S(i2, map2);
        return af1.m181a(i2, mapM4081t);
    }

    @Override // p000.InterfaceC0500jm
    public void onCancel() {
        View view = (View) this.f12168a;
        z50 z50Var = (z50) this.f12169b;
        v50 v50Var = (v50) this.f12170c;
        ui2 ui2Var = (ui2) this.f12171d;
        view.clearAnimation();
        z50Var.f15252a.endViewTransition(view);
        v50Var.m6621e();
        if (at0.m668F(2)) {
            ui2Var.toString();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$2((CredentialProviderPlayServicesImpl) this.f12168a, (CancellationSignal) this.f12169b, (Executor) this.f12170c, (b00) this.f12171d, exc);
    }
}
