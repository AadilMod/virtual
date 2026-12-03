package p000;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cb2 implements db2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1639a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ fb2 f1640b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0104cf f1641c;

    public /* synthetic */ cb2(fb2 fb2Var, C0104cf c0104cf, int i) {
        this.f1639a = i;
        this.f1640b = fb2Var;
        this.f1641c = c0104cf;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a6 A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:25:0x00a0, B:27:0x00a6, B:29:0x00b6, B:30:0x00c2), top: B:57:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:25:0x00a0, B:27:0x00a6, B:29:0x00b6, B:30:0x00c2), top: B:57:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:41:0x010e A[LOOP:4: B:39:0x0108->B:41:0x010e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00db A[SYNTHETIC] */
    @Override // p000.db2
    public final Object apply(Object obj) {
        HashMap map;
        StringBuilder sb;
        int i;
        Cursor cursorQuery;
        ListIterator listIterator;
        C0872te c0872te;
        long j;
        C1019xd c1019xdM8810c;
        long j2;
        Set hashSet;
        int i2 = this.f1639a;
        C0104cf c0104cf = this.f1641c;
        fb2 fb2Var = this.f1640b;
        switch (i2) {
            case 0:
                fb2Var.getClass();
                Long lM3025g = fb2.m3025g((SQLiteDatabase) obj, c0104cf);
                if (lM3025g == null) {
                    return Boolean.FALSE;
                }
                Cursor cursorRawQuery = fb2Var.m3026f().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM3025g.toString()});
                try {
                    return Boolean.valueOf(cursorRawQuery.moveToNext());
                } finally {
                    cursorRawQuery.close();
                }
            default:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C1093zd c1093zd = fb2Var.f3866d;
                ArrayList arrayListM3028x = fb2Var.m3028x(sQLiteDatabase, c0104cf, c1093zd.f15397b);
                for (nz1 nz1Var : nz1.values()) {
                    if (nz1Var != c0104cf.f1678c) {
                        int size = c1093zd.f15397b - arrayListM3028x.size();
                        if (size <= 0) {
                            map = new HashMap();
                            sb = new StringBuilder("event_id IN (");
                            for (i = 0; i < arrayListM3028x.size(); i++) {
                                sb.append(((C0872te) arrayListM3028x.get(i)).f12355a);
                                if (i < arrayListM3028x.size() - 1) {
                                    sb.append(',');
                                }
                            }
                            sb.append(')');
                            cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                            while (cursorQuery.moveToNext()) {
                                try {
                                    j2 = cursorQuery.getLong(0);
                                    hashSet = (Set) map.get(Long.valueOf(j2));
                                    if (hashSet == null) {
                                        hashSet = new HashSet();
                                        map.put(Long.valueOf(j2), hashSet);
                                    }
                                    hashSet.add(new eb2(cursorQuery.getString(1), cursorQuery.getString(2)));
                                } catch (Throwable th) {
                                    cursorQuery.close();
                                    throw th;
                                }
                                break;
                            }
                            cursorQuery.close();
                            listIterator = arrayListM3028x.listIterator();
                            while (listIterator.hasNext()) {
                                c0872te = (C0872te) listIterator.next();
                                j = c0872te.f12355a;
                                if (!map.containsKey(Long.valueOf(j))) {
                                    c1019xdM8810c = c0872te.f12357c.m8810c();
                                    for (eb2 eb2Var : (Set) map.get(Long.valueOf(j))) {
                                        c1019xdM8810c.m8531a(eb2Var.f3400a, eb2Var.f3401b);
                                    }
                                    listIterator.set(new C0872te(j, c0872te.f12356b, c1019xdM8810c.m8533c()));
                                }
                            }
                            return arrayListM3028x;
                        }
                        o51 o51VarM1383a = C0104cf.m1383a();
                        o51VarM1383a.m5782N(c0104cf.f1676a);
                        if (nz1Var == null) {
                            C0933v1.m7865l("Null priority");
                            return null;
                        }
                        o51VarM1383a.f8861d = nz1Var;
                        o51VarM1383a.f8860c = c0104cf.f1677b;
                        arrayListM3028x.addAll(fb2Var.m3028x(sQLiteDatabase, o51VarM1383a.m5793o(), size));
                    }
                }
                map = new HashMap();
                sb = new StringBuilder("event_id IN (");
                while (i < arrayListM3028x.size()) {
                    sb.append(((C0872te) arrayListM3028x.get(i)).f12355a);
                    if (i < arrayListM3028x.size() - 1) {
                        sb.append(',');
                    }
                }
                sb.append(')');
                cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    j2 = cursorQuery.getLong(0);
                    hashSet = (Set) map.get(Long.valueOf(j2));
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(Long.valueOf(j2), hashSet);
                    }
                    hashSet.add(new eb2(cursorQuery.getString(1), cursorQuery.getString(2)));
                    break;
                }
                cursorQuery.close();
                listIterator = arrayListM3028x.listIterator();
                while (listIterator.hasNext()) {
                    c0872te = (C0872te) listIterator.next();
                    j = c0872te.f12355a;
                    if (!map.containsKey(Long.valueOf(j))) {
                        c1019xdM8810c = c0872te.f12357c.m8810c();
                        while (r5.hasNext()) {
                            c1019xdM8810c.m8531a(eb2Var.f3400a, eb2Var.f3401b);
                        }
                        listIterator.set(new C0872te(j, c0872te.f12356b, c1019xdM8810c.m8533c()));
                    }
                }
                return arrayListM3028x;
        }
    }
}
