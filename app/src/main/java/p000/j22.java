package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j22 {

    /* JADX INFO: renamed from: a */
    public final i22 f5950a;

    /* JADX INFO: renamed from: b */
    public final FirebaseFirestore f5951b;

    public j22(i22 i22Var, FirebaseFirestore firebaseFirestore) {
        this.f5950a = i22Var;
        this.f5951b = firebaseFirestore;
    }

    /* JADX INFO: renamed from: a */
    public final Task m4340a(int i) {
        g22 g22Var;
        Task taskM8220a;
        int i2 = 1;
        if (li2.m5061b(1, 2) && Collections.EMPTY_LIST.isEmpty()) {
            C0933v1.m7860g("limitToLast() queries require specifying at least one orderBy() clause");
            return null;
        }
        if (i == 3) {
            o51 o51Var = this.f5951b.f2430i;
            synchronized (o51Var) {
                o51Var.m5802y();
                C0463il c0463il = (C0463il) o51Var.f8860c;
                n22 n22Var = new n22(this.f5950a);
                synchronized (((C0980wb) c0463il.f5646d).f13803a) {
                }
                taskM8220a = ((C0980wb) c0463il.f5646d).m8220a(new pj0(i2, c0463il, n22Var));
            }
            return taskM8220a.continueWith(rh0.f11518b, new ij1(this, 8));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        j40 j40Var = new j40();
        j40Var.f5993a = true;
        j40Var.f5994b = true;
        j40Var.f5995c = true;
        vz1 vz1Var = rh0.f11518b;
        e22 e22Var = new e22(taskCompletionSource, taskCompletionSource2, i);
        if (li2.m5061b(1, 2) && Collections.EMPTY_LIST.isEmpty()) {
            C0933v1.m7860g("limitToLast() queries require specifying at least one orderBy() clause");
            return null;
        }
        C0600mb c0600mb = new C0600mb(vz1Var, new f22(this, e22Var));
        o51 o51Var2 = this.f5951b.f2430i;
        synchronized (o51Var2) {
            o51Var2.m5802y();
            C0463il c0463il2 = (C0463il) o51Var2.f8860c;
            n22 n22Var2 = new n22(this.f5950a);
            synchronized (((C0980wb) c0463il2.f5646d).f13803a) {
            }
            l22 l22Var = new l22(n22Var2, j40Var, c0600mb);
            ((C0980wb) c0463il2.f5646d).m8222c(new co0(c0463il2, l22Var, i2));
            g22Var = new g22(c0600mb, c0463il2, l22Var);
        }
        taskCompletionSource2.setResult(g22Var);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: b */
    public final j22 m4341b() {
        List listAsList;
        kk0 kk0Var;
        if (ok0.f9107b.matcher("debugging").find()) {
            pt1.m6581o("Use FieldPath.of() for field names containing '~*/[]'.");
            return null;
        }
        try {
            ok0 ok0VarM5884a = ok0.m5884a("debugging".split("\\.", -1));
            Boolean bool = Boolean.FALSE;
            nk0 nk0Var = ok0VarM5884a.f9108a;
            boolean zEquals = nk0Var.equals(nk0.f8512b);
            FirebaseFirestore firebaseFirestore = this.f5951b;
            i22 i22Var = this.f5950a;
            if (zEquals) {
                w30 w30Var = firebaseFirestore.f2424c;
                SecureRandom secureRandom = jw2.f6436a;
                pt1.m6581o("Invalid query. When querying with FieldPath.documentId() you must provide a valid String or DocumentReference, but it was of type: ".concat(bool.getClass().getName()));
                return null;
            }
            lk0 lk0VarM5091e = lk0.m5091e(nk0Var, kk0.EQUAL, firebaseFirestore.f2428g.m9063i(bool));
            if (Collections.singletonList(lk0VarM5091e).isEmpty()) {
                return this;
            }
            i22 i22VarM3956a = i22Var;
            for (lk0 lk0Var : Collections.singletonList(lk0VarM5091e)) {
                kk0 kk0Var2 = lk0Var.f7316a;
                List list = i22VarM3956a.f5343d;
                int iOrdinal = kk0Var2.ordinal();
                kk0 kk0Var3 = kk0.NOT_EQUAL;
                kk0 kk0Var4 = kk0.NOT_IN;
                if (iOrdinal == 3) {
                    listAsList = Arrays.asList(kk0Var3, kk0Var4);
                } else if (iOrdinal == 7 || iOrdinal == 8) {
                    listAsList = Arrays.asList(kk0Var4);
                } else {
                    listAsList = iOrdinal != 9 ? new ArrayList() : Arrays.asList(kk0.ARRAY_CONTAINS_ANY, kk0.IN, kk0Var4, kk0Var3);
                }
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        kk0Var = null;
                        break;
                    }
                    for (lk0 lk0Var2 : ((zl0) it.next()).mo5094c()) {
                        if (listAsList.contains(lk0Var2.f7316a)) {
                            kk0Var = lk0Var2.f7316a;
                            break;
                        }
                    }
                }
                if (kk0Var != null) {
                    String str = kk0Var2.f6824a;
                    if (kk0Var == kk0Var2) {
                        pt1.m6581o(hl0.m3742g("Invalid Query. You cannot use more than one '", str, "' filter."));
                        return null;
                    }
                    pt1.m6581o(li2.m5071l(li2.m5073n("Invalid Query. You cannot use '", str, "' filters with '"), kk0Var.f6824a, "' filters."));
                    return null;
                }
                i22VarM3956a = i22VarM3956a.m3956a(lk0Var);
            }
            return new j22(i22Var.m3956a(lk0VarM5091e), firebaseFirestore);
        } catch (IllegalArgumentException unused) {
            pt1.m6581o("Invalid field path (debugging). Paths must not be empty, begin with '.', end with '.', or contain '..'");
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j22)) {
            return false;
        }
        j22 j22Var = (j22) obj;
        return this.f5950a.equals(j22Var.f5950a) && this.f5951b.equals(j22Var.f5951b);
    }

    public final int hashCode() {
        return this.f5951b.hashCode() + (this.f5950a.hashCode() * 31);
    }
}
