package p000;

import android.text.TextUtils;
import java.text.ParseException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class bm0 {

    /* JADX INFO: renamed from: a */
    public final d12 f1340a;

    /* JADX INFO: renamed from: b */
    public Integer f1341b = null;

    public bm0(d12 d12Var) {
        this.f1340a = d12Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m1106a(C0859t1 c0859t1) throws C0821s1 {
        d12 d12Var = this.f1340a;
        if (d12Var.get() == null) {
            throw new C0821s1("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
        String[] strArr = C0859t1.f12184g;
        C0859t1.m7404b(c0859t1.m7405a());
        ArrayList arrayList = new ArrayList();
        HashMap mapM7405a = c0859t1.m7405a();
        mapM7405a.remove("triggerEvent");
        C0859t1.m7404b(mapM7405a);
        try {
            arrayList.add(new C0859t1((String) mapM7405a.get("experimentId"), (String) mapM7405a.get("variantId"), mapM7405a.containsKey("triggerEvent") ? (String) mapM7405a.get("triggerEvent") : "", C0859t1.f12185h.parse((String) mapM7405a.get("experimentStartTime")), Long.parseLong((String) mapM7405a.get("triggerTimeoutMillis")), Long.parseLong((String) mapM7405a.get("timeToLiveMillis"))));
            ((j12) d12Var.get()).getClass();
            ArrayDeque arrayDeque = new ArrayDeque(Collections.EMPTY_LIST);
            int i = 0;
            if (this.f1341b == null) {
                ((j12) d12Var.get()).getClass();
                this.f1341b = 0;
            }
            int iIntValue = this.f1341b.intValue();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                C0859t1 c0859t2 = (C0859t1) obj;
                while (arrayDeque.size() >= iIntValue) {
                    String str = ((C0862t4) arrayDeque.pollFirst()).f12232a;
                    ((j12) d12Var.get()).getClass();
                }
                C0862t4 c0862t4 = new C0862t4();
                c0859t2.f12189d.getTime();
                c0862t4.f12232a = c0859t2.f12186a;
                TextUtils.isEmpty(c0859t2.f12188c);
                ((j12) d12Var.get()).getClass();
                arrayDeque.offer(c0862t4);
            }
        } catch (NumberFormatException e) {
            throw new C0821s1("Could not process experiment: one of the durations could not be converted into a long.", e);
        } catch (ParseException e2) {
            throw new C0821s1("Could not process experiment: parsing experiment start time failed.", e2);
        }
    }
}
