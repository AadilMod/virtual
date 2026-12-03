package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nb0 {

    /* JADX INFO: renamed from: a */
    public final jb0 f8349a;

    /* JADX INFO: renamed from: b */
    public final FirebaseFirestore f8350b;

    public nb0(jb0 jb0Var, FirebaseFirestore firebaseFirestore) {
        jb0Var.getClass();
        this.f8349a = jb0Var;
        firebaseFirestore.getClass();
        this.f8350b = firebaseFirestore;
    }

    /* JADX INFO: renamed from: a */
    public final Task m5602a(HashMap map, kf2 kf2Var) {
        s31 s31Var;
        Task task;
        yx0.m8961b(kf2Var, "Provided options must not be null.");
        boolean z = kf2Var.f6770a;
        FirebaseFirestore firebaseFirestore = this.f8350b;
        if (z) {
            z42 z42Var = firebaseFirestore.f2428g;
            d10 d10Var = new d10(2);
            s31Var = new s31(z42Var.m9061c(map, new ph2(d10Var, nk0.f8515e, false)), new mk0((HashSet) d10Var.f2810c), Collections.unmodifiableList((ArrayList) d10Var.f2811d));
        } else {
            z42 z42Var2 = firebaseFirestore.f2428g;
            d10 d10Var2 = new d10(1);
            s31Var = new s31(z42Var2.m9061c(map, new ph2(d10Var2, nk0.f8515e, false)), (mk0) null, Collections.unmodifiableList((ArrayList) d10Var2.f2811d));
        }
        jb0 jb0Var = this.f8349a;
        uy1 uy1Var = uy1.f13055c;
        mk0 mk0Var = (mk0) s31Var.f11803d;
        zs1 zs1Var = (zs1) s31Var.f11801b;
        List list = (List) s31Var.f11802c;
        List listSingletonList = Collections.singletonList(mk0Var != null ? new fw1(jb0Var, zs1Var, mk0Var, uy1Var, list) : new jf2(jb0Var, zs1Var, uy1Var, list));
        o51 o51Var = this.f8350b.f2430i;
        synchronized (o51Var) {
            o51Var.m5802y();
            C0463il c0463il = (C0463il) o51Var.f8860c;
            synchronized (((C0980wb) c0463il.f5646d).f13803a) {
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            ((C0980wb) c0463il.f5646d).m8222c(new RunnableC0563lb(c0463il, listSingletonList, taskCompletionSource, 12));
            task = taskCompletionSource.getTask();
        }
        return task.continueWith(rh0.f11518b, jw2.f6437b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb0)) {
            return false;
        }
        nb0 nb0Var = (nb0) obj;
        return this.f8349a.equals(nb0Var.f8349a) && this.f8350b.equals(nb0Var.f8350b);
    }

    public final int hashCode() {
        return this.f8350b.hashCode() + (this.f8349a.f6106a.hashCode() * 31);
    }

    public final String toString() {
        return "DocumentReference{key=" + this.f8349a + ", firestore=" + this.f8350b + '}';
    }
}
