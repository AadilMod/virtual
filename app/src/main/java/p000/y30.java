package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class y30 {

    /* JADX INFO: renamed from: a */
    public final l72 f14708a;

    /* JADX INFO: renamed from: b */
    public final iw1 f14709b;

    /* JADX INFO: renamed from: c */
    public final p22 f14710c = p22.f10092f;

    public y30(l72 l72Var, iw1 iw1Var) {
        this.f14708a = l72Var;
        this.f14709b = iw1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m8722a(jx2 jx2Var) {
        int i;
        kx2 kx2Var = new kx2(this.f14708a, jx2Var, m8725d());
        n43 n43Var = n43.f8209b;
        synchronized (n43Var.f8210a) {
            try {
                List arrayList = (List) n43Var.f8210a.get(kx2Var);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    n43Var.f8210a.put(kx2Var, arrayList);
                }
                arrayList.add(kx2Var);
                if (!kx2Var.f6994f.m7412b()) {
                    gh0 gh0VarMo1121a = kx2Var.mo1121a(t22.m7411a(kx2Var.f6994f.f12212a));
                    List arrayList2 = (List) n43Var.f8210a.get(gh0VarMo1121a);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        n43Var.f8210a.put(gh0VarMo1121a, arrayList2);
                    }
                    arrayList2.add(kx2Var);
                }
                i = 1;
                kx2Var.f4515c = true;
                mb1.m5311s(!kx2Var.f4513a.get());
                mb1.m5311s(kx2Var.f4514b == null);
                kx2Var.f4514b = n43Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f14708a.m4996l(new h22(this, kx2Var, i));
    }

    /* JADX INFO: renamed from: b */
    public final y30 m8723b(String str) {
        if (str == null) {
            C0933v1.m7865l("Can't pass null for argument 'pathString' in child()");
            return null;
        }
        iw1 iw1Var = this.f14709b;
        if (iw1Var.isEmpty()) {
            ex2.m2855b(str);
        } else {
            ex2.m2854a(str);
        }
        return new y30(this.f14708a, iw1Var.m4222q(new iw1(str)));
    }

    /* JADX INFO: renamed from: c */
    public final Task m8724c() {
        l72 l72Var = this.f14708a;
        l72Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        l72Var.m4996l(new RunnableC0707p(l72Var, this, taskCompletionSource, l72Var, 4));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: d */
    public final t22 m8725d() {
        return new t22(this.f14709b, this.f14710c);
    }

    /* JADX INFO: renamed from: e */
    public final Task m8726e(Object obj) {
        iw1 iw1Var = this.f14709b;
        rr1 rr1VarM2062C = cy0.m2062C(iw1Var, null);
        Pattern pattern = ex2.f3692a;
        C1067yo c1067yoM4226v = iw1Var.m4226v();
        if (c1067yoM4226v != null && c1067yoM4226v.f15063a.startsWith(".")) {
            throw new v30("Invalid write location: ".concat(iw1Var.toString()));
        }
        new yl1(iw1Var).m8892g(obj);
        Object objM2880f = f10.m2880f(obj);
        ex2.m2856c(objM2880f);
        rr1 rr1VarM4667a = k61.m4667a(objM2880f, rr1VarM2062C);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        mw2 mw2Var = new mw2(taskCompletionSource);
        Task task = taskCompletionSource.getTask();
        this.f14708a.m4996l(new RunnableC0624mz(this, rr1VarM4667a, new xv1(task, mw2Var), 1, false));
        return task;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof y30) && toString().equals(obj.toString());
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        iw1 iw1Var = this.f14709b;
        iw1 iw1VarM4227w = iw1Var.m4227w();
        l72 l72Var = this.f14708a;
        y30 y30Var = iw1VarM4227w != null ? new y30(l72Var, iw1VarM4227w) : null;
        if (y30Var == null) {
            return l72Var.f7097a.toString();
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(y30Var.toString());
            sb.append("/");
            sb.append(URLEncoder.encode(iw1Var.isEmpty() ? null : iw1Var.m4225u().f15063a, "UTF-8").replace("+", "%20"));
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb2 = new StringBuilder("Failed to URLEncode key: ");
            sb2.append(iw1Var.isEmpty() ? null : iw1Var.m4225u().f15063a);
            throw new v30(sb2.toString(), e);
        }
    }
}
