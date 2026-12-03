package p000;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bf1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1019xd f1263b;

    public /* synthetic */ bf1(C1019xd c1019xd, int i) {
        this.f1262a = i;
        this.f1263b = c1019xd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1262a;
        C1019xd c1019xd = this.f1263b;
        int i2 = 1;
        switch (i) {
            case 0:
                hb2 hb2Var = (hb2) c1019xd.f14350c;
                hb2Var.getClass();
                HashMap map = new HashMap();
                ob2 ob2Var = hb2Var.f4901a;
                s31 s31VarM5840g = ob2Var.m5840g("SELECT index_id, sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id FROM index_state WHERE uid = ?");
                s31VarM5840g.m7203m(hb2Var.f4903c);
                s31VarM5840g.m7209t(new gb2(map, 0));
                ob2Var.m5840g("SELECT index_id, collection_group, index_proto FROM index_configuration").m7209t(new b72(i2, hb2Var, map));
                hb2Var.f4908h = true;
                return;
            default:
                C0482j4 c0482j4 = (C0482j4) c1019xd.f14351d;
                c0482j4.getClass();
                ArrayList arrayList = new ArrayList();
                ob2 ob2Var2 = (ob2) c0482j4.f5988b;
                Cursor cursorM7194V = ob2Var2.m5840g("SELECT uid FROM mutation_queues").m7194V();
                while (cursorM7194V.moveToNext()) {
                    try {
                        arrayList.add(cursorM7194V.getString(0));
                    } catch (Throwable th) {
                        if (cursorM7194V != null) {
                            try {
                                cursorM7194V.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            break;
                        }
                        throw th;
                    }
                }
                cursorM7194V.close();
                c0482j4.f5987a = 0;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    s31 s31VarM5840g2 = ob2Var2.m5840g("SELECT MAX(batch_id) FROM mutations WHERE uid = ?");
                    s31VarM5840g2.m7203m((String) obj);
                    Cursor cursorM7194V2 = s31VarM5840g2.m7194V();
                    while (cursorM7194V2.moveToNext()) {
                        try {
                            c0482j4.f5987a = Math.max(c0482j4.f5987a, cursorM7194V2.getInt(0));
                        } catch (Throwable th3) {
                            if (cursorM7194V2 != null) {
                                try {
                                    cursorM7194V2.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                break;
                            }
                            throw th3;
                        }
                    }
                    cursorM7194V2.close();
                }
                c0482j4.f5987a++;
                s31 s31VarM5840g3 = ob2Var2.m5840g("SELECT last_stream_token FROM mutation_queues WHERE uid = ?");
                s31VarM5840g3.m7203m((String) c0482j4.f5991e);
                Cursor cursorM7194V3 = s31VarM5840g3.m7194V();
                try {
                    if (!cursorM7194V3.moveToFirst()) {
                        cursorM7194V3.close();
                        c0482j4.m4342A();
                        return;
                    } else {
                        byte[] blob = cursorM7194V3.getBlob(0);
                        C1100zk c1100zk = AbstractC0074bl.f1327b;
                        c0482j4.f5992f = AbstractC0074bl.m1078w(blob, 0, blob.length);
                        cursorM7194V3.close();
                        return;
                    }
                } catch (Throwable th5) {
                    if (cursorM7194V3 != null) {
                        try {
                            cursorM7194V3.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        break;
                    }
                    throw th5;
                }
        }
    }
}
