package p000;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v00 implements OnFailureListener, ho2, SuccessContinuation, OnCompleteListener, um2, OnSuccessListener, db2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13069a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13070b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13071c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13072d;

    public /* synthetic */ v00(Object obj, Object obj2, Object obj3, int i) {
        this.f13069a = i;
        this.f13070b = obj;
        this.f13071c = obj2;
        this.f13072d = obj3;
    }

    @Override // p000.db2
    public Object apply(Object obj) {
        ArrayList arrayList;
        fb2 fb2Var;
        String str;
        ArrayList arrayList2;
        int i;
        long jInsert;
        byte[] bArrArray;
        nf1 nf1Var;
        int i2 = this.f13069a;
        String str2 = "bytes";
        int i3 = 6;
        int i4 = 5;
        int i5 = 3;
        nf1 nf1Var2 = nf1.CACHE_FULL;
        int i6 = 2;
        ArrayList arrayList3 = null;
        int i7 = 4;
        int i8 = 1;
        Object obj2 = this.f13072d;
        Object obj3 = this.f13071c;
        Object obj4 = this.f13070b;
        int i9 = 0;
        switch (i2) {
            case 8:
                int i10 = 4;
                fb2 fb2Var2 = (fb2) obj4;
                ArrayList arrayList4 = (ArrayList) obj3;
                C0104cf c0104cf = (C0104cf) obj2;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    long j = cursor.getLong(0);
                    boolean z = cursor.getInt(7) != 0;
                    C1019xd c1019xd = new C1019xd();
                    c1019xd.f14348a = new HashMap();
                    String string = cursor.getString(1);
                    if (string == null) {
                        ArrayList arrayList5 = arrayList3;
                        C0933v1.m7865l("Null transportName");
                        return arrayList5;
                    }
                    c1019xd.f14349b = string;
                    c1019xd.f14355h = Long.valueOf(cursor.getLong(i6));
                    c1019xd.f14356i = Long.valueOf(cursor.getLong(i5));
                    if (z) {
                        String string2 = cursor.getString(i10);
                        c1019xd.f14354g = new of0(string2 == null ? fb2.f3862f : new uf0(string2), cursor.getBlob(5));
                        fb2Var = fb2Var2;
                        str = str2;
                        arrayList = arrayList3;
                    } else {
                        String string3 = cursor.getString(4);
                        uf0 uf0Var = string3 == null ? fb2.f3862f : new uf0(string3);
                        Cursor cursorQuery = fb2Var2.m3026f().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList6 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList6.add(blob);
                                length += blob.length;
                                arrayList3 = arrayList3;
                            }
                            arrayList = arrayList3;
                            byte[] bArr = new byte[length];
                            int i11 = 0;
                            int length2 = 0;
                            while (i11 < arrayList6.size()) {
                                byte[] bArr2 = (byte[]) arrayList6.get(i11);
                                fb2 fb2Var3 = fb2Var2;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i11++;
                                fb2Var2 = fb2Var3;
                                str2 = str3;
                            }
                            fb2Var = fb2Var2;
                            str = str2;
                            cursorQuery.close();
                            c1019xd.f14354g = new of0(uf0Var, bArr);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        c1019xd.f14352e = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        c1019xd.f14353f = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        c1019xd.f14350c = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        c1019xd.f14357j = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        c1019xd.f14358k = cursor.getBlob(11);
                    }
                    if (!cursor.isNull(12)) {
                        byte[] blob2 = cursor.getBlob(12);
                        if (blob2 == null || blob2.length == 0) {
                            arrayList2 = arrayList;
                        } else {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(blob2);
                            arrayList2 = new ArrayList();
                            while (byteBufferWrap.hasRemaining() && (i = byteBufferWrap.getInt()) <= byteBufferWrap.remaining()) {
                                byte[] bArr3 = new byte[i];
                                byteBufferWrap.get(bArr3);
                                arrayList2.add(bArr3);
                            }
                        }
                        c1019xd.f14359l = arrayList2;
                    }
                    if (!cursor.isNull(13)) {
                        c1019xd.f14351d = cursor.getString(13);
                    }
                    arrayList4.add(new C0872te(j, c0104cf, c1019xd.m8533c()));
                    arrayList3 = arrayList;
                    fb2Var2 = fb2Var;
                    str2 = str;
                    i5 = 3;
                    i6 = 2;
                    i10 = 4;
                }
                return arrayList3;
            case 9:
                fb2 fb2Var4 = (fb2) obj4;
                C1056yd c1056yd = (C1056yd) obj3;
                of0 of0Var = c1056yd.f14875c;
                String str4 = c1056yd.f14873a;
                C0104cf c0104cf2 = (C0104cf) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = fb2Var4.m3026f().compileStatement("PRAGMA page_size").simpleQueryForLong() * fb2Var4.m3026f().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C1093zd c1093zd = fb2Var4.f3866d;
                if (jSimpleQueryForLong >= c1093zd.f15396a) {
                    fb2Var4.m3029y(1L, nf1Var2, str4);
                    return -1L;
                }
                Long lM3025g = fb2.m3025g(sQLiteDatabase, c0104cf2);
                if (lM3025g != null) {
                    jInsert = lM3025g.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c0104cf2.f1676a);
                    contentValues.put("priority", Integer.valueOf(rz1.m7151a(c0104cf2.f1678c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr4 = c0104cf2.f1677b;
                    if (bArr4 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr4, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i12 = c1093zd.f15400e;
                byte[] bArr5 = of0Var.f8983b;
                boolean z2 = bArr5.length <= i12;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str4);
                contentValues2.put("timestamp_ms", Long.valueOf(c1056yd.f14876d));
                contentValues2.put("uptime_ms", Long.valueOf(c1056yd.f14877e));
                contentValues2.put("payload_encoding", of0Var.f8982a.f12766a);
                contentValues2.put("code", c1056yd.f14874b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z2));
                contentValues2.put("payload", z2 ? bArr5 : new byte[0]);
                contentValues2.put("product_id", c1056yd.f14879g);
                contentValues2.put("pseudonymous_id", c1056yd.f14880h);
                contentValues2.put("experiment_ids_clear_blob", c1056yd.f14881i);
                contentValues2.put("experiment_ids_encrypted_blob", c1056yd.f14882j);
                List list = c1056yd.f14883k;
                if (list == null) {
                    bArrArray = new byte[0];
                } else {
                    byte[][] bArr6 = (byte[][]) list.toArray(new byte[0][]);
                    int length3 = bArr6.length * 4;
                    int length4 = 0;
                    for (byte[] bArr7 : bArr6) {
                        length4 += bArr7.length;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length4 + length3);
                    for (byte[] bArr8 : bArr6) {
                        byteBufferAllocate.putInt(bArr8.length);
                        byteBufferAllocate.put(bArr8);
                    }
                    bArrArray = byteBufferAllocate.array();
                }
                contentValues2.put("experiment_ids_encrypted_list_blob", bArrArray);
                contentValues2.put("pseudonymous_id_update_receiver_class_name", c1056yd.f14884l);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z2) {
                    int iCeil = (int) Math.ceil(((double) bArr5.length) / ((double) i12));
                    for (int i13 = 1; i13 <= iCeil; i13++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr5, (i13 - 1) * i12, Math.min(i13 * i12, bArr5.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i13));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(c1056yd.f14878f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                fb2 fb2Var5 = (fb2) obj4;
                HashMap map = (HashMap) obj3;
                if2 if2Var = (if2) obj2;
                ArrayList arrayList7 = (ArrayList) if2Var.f5508d;
                Cursor cursor2 = (Cursor) obj;
                fb2Var5.getClass();
                while (cursor2.moveToNext()) {
                    String string4 = cursor2.getString(i9);
                    int i14 = cursor2.getInt(i8);
                    nf1 nf1Var3 = nf1.REASON_UNKNOWN;
                    if (i14 != 0) {
                        if (i14 == i8) {
                            nf1Var3 = nf1.MESSAGE_TOO_OLD;
                        } else if (i14 == 2) {
                            nf1Var = nf1Var2;
                        } else if (i14 == 3) {
                            nf1Var3 = nf1.PAYLOAD_TOO_BIG;
                        } else if (i14 == i7) {
                            nf1Var3 = nf1.MAX_RETRIES_REACHED;
                        } else if (i14 == i4) {
                            nf1Var3 = nf1.INVALID_PAYLOD;
                        } else if (i14 == i3) {
                            nf1Var3 = nf1.SERVER_ERROR;
                        } else {
                            ay0.m751h("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i14));
                        }
                        nf1Var = nf1Var3;
                    } else {
                        nf1Var = nf1Var3;
                    }
                    long j2 = cursor2.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new of1(j2, nf1Var));
                    i7 = i7;
                    i3 = 6;
                    i4 = 5;
                    i8 = 1;
                    i9 = 0;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i15 = rf1.f11493c;
                    new ArrayList();
                    arrayList7.add(new rf1((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jM7995k = fb2Var5.f3864b.m7995k();
                SQLiteDatabase sQLiteDatabaseM3026f = fb2Var5.m3026f();
                sQLiteDatabaseM3026f.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM3026f.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        wq2 wq2Var = new wq2(cursorRawQuery.getLong(0), jM7995k);
                        cursorRawQuery.close();
                        sQLiteDatabaseM3026f.setTransactionSuccessful();
                        sQLiteDatabaseM3026f.endTransaction();
                        if2Var.f5507c = wq2Var;
                        if2Var.f5509e = new ny0(new jk2(fb2Var5.m3026f().compileStatement("PRAGMA page_size").simpleQueryForLong() * fb2Var5.m3026f().compileStatement("PRAGMA page_count").simpleQueryForLong(), C1093zd.f15395f.f15396a));
                        if2Var.f5506b = (String) fb2Var5.f3867e.get();
                        return new C0322er((wq2) if2Var.f5507c, Collections.unmodifiableList(arrayList7), (ny0) if2Var.f5509e, (String) if2Var.f5506b);
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    sQLiteDatabaseM3026f.endTransaction();
                    throw th3;
                }
        }
    }

    @Override // p000.ho2
    /* JADX INFO: renamed from: c */
    public Object mo919c() {
        int i = this.f13069a;
        Object obj = this.f13072d;
        Object obj2 = this.f13071c;
        Object obj3 = this.f13070b;
        switch (i) {
            case 1:
                r50 r50Var = (r50) obj3;
                C0104cf c0104cf = (C0104cf) obj2;
                C1056yd c1056yd = (C1056yd) obj;
                fb2 fb2Var = r50Var.f11371d;
                fb2Var.getClass();
                nz1 nz1Var = c0104cf.f1678c;
                if (Log.isLoggable(ay0.m756n("SQLiteEventStore"), 3)) {
                    new StringBuilder("Storing event with priority=").append(nz1Var);
                }
                ((Long) fb2Var.m3027w(new v00(fb2Var, c1056yd, c0104cf, 9))).getClass();
                r50Var.f11368a.m7192T(c0104cf, 1, false);
                return null;
            default:
                C0640ne c0640ne = (C0640ne) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                C0104cf c0104cf2 = (C0104cf) obj;
                fb2 fb2Var2 = (fb2) c0640ne.f8399d;
                fb2Var2.getClass();
                if (arrayList.iterator().hasNext()) {
                    String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(fb2.m3023A(arrayList));
                    SQLiteDatabase sQLiteDatabaseM3026f = fb2Var2.m3026f();
                    sQLiteDatabaseM3026f.beginTransaction();
                    try {
                        sQLiteDatabaseM3026f.compileStatement(strConcat).execute();
                        Cursor cursorRawQuery = sQLiteDatabaseM3026f.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                fb2Var2.m3029y(cursorRawQuery.getInt(0), nf1.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                            } catch (Throwable th) {
                                cursorRawQuery.close();
                                throw th;
                            }
                        }
                        cursorRawQuery.close();
                        sQLiteDatabaseM3026f.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                        sQLiteDatabaseM3026f.setTransactionSuccessful();
                        sQLiteDatabaseM3026f.endTransaction();
                    } catch (Throwable th2) {
                        sQLiteDatabaseM3026f.endTransaction();
                        throw th2;
                    }
                }
                fb2Var2.m3027w(new sw1(((vh1) c0640ne.f8402g).m7995k(), c0104cf2));
                return null;
        }
    }

    @Override // p000.um2
    public Object get() {
        C1019xd c1019xd = (C1019xd) this.f13070b;
        ry0 ry0Var = (ry0) this.f13071c;
        gi2 gi2Var = (gi2) this.f13072d;
        SparseArray sparseArray = (SparseArray) c1019xd.f14358k;
        ub2 ub2Var = (ub2) c1019xd.f14357j;
        Map map = (Map) ry0Var.f11743c;
        ob2 ob2Var = (ob2) c1019xd.f14349b;
        long jM4442a = ob2Var.m5839f().m4442a();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            int iIntValue = num.intValue();
            hp2 hp2Var = (hp2) entry.getValue();
            ip2 ip2Var = (ip2) sparseArray.get(iIntValue);
            if (ip2Var != null) {
                d41 d41Var = hp2Var.f5130e;
                AbstractC0074bl abstractC0074bl = hp2Var.f5126a;
                ob2 ob2Var2 = ub2Var.f12726a;
                Iterator it2 = it;
                ob2 ob2Var3 = ob2Var;
                SQLiteStatement sQLiteStatementCompileStatement = ob2Var2.f8930g.compileStatement("DELETE FROM target_documents WHERE target_id = ? AND path = ?");
                jb2 jb2Var = ob2Var2.f8928e;
                Iterator it3 = d41Var.iterator();
                while (true) {
                    C0078bp c0078bp = (C0078bp) it3;
                    Iterator it4 = it3;
                    if (!((Iterator) c0078bp.f1368b).hasNext()) {
                        break;
                    }
                    jb0 jb0Var = (jb0) c0078bp.next();
                    gi2 gi2Var2 = gi2Var;
                    Object[] objArr = {Integer.valueOf(iIntValue), mb1.m5304h(jb0Var.f6106a)};
                    sQLiteStatementCompileStatement.clearBindings();
                    ob2.m5834a(sQLiteStatementCompileStatement, objArr);
                    sQLiteStatementCompileStatement.executeUpdateDelete();
                    jb2Var.m4444c(jb0Var);
                    it3 = it4;
                    gi2Var = gi2Var2;
                }
                gi2 gi2Var3 = gi2Var;
                d41 d41Var2 = hp2Var.f5128c;
                ob2 ob2Var4 = ub2Var.f12726a;
                SQLiteStatement sQLiteStatementCompileStatement2 = ob2Var4.f8930g.compileStatement("INSERT OR IGNORE INTO target_documents (target_id, path) VALUES (?, ?)");
                jb2 jb2Var2 = ob2Var4.f8928e;
                Iterator it5 = d41Var2.iterator();
                while (true) {
                    C0078bp c0078bp2 = (C0078bp) it5;
                    if (!((Iterator) c0078bp2.f1368b).hasNext()) {
                        break;
                    }
                    jb0 jb0Var2 = (jb0) c0078bp2.next();
                    Iterator it6 = it5;
                    Object[] objArr2 = {Integer.valueOf(iIntValue), mb1.m5304h(jb0Var2.f6106a)};
                    sQLiteStatementCompileStatement2.clearBindings();
                    ob2.m5834a(sQLiteStatementCompileStatement2, objArr2);
                    sQLiteStatementCompileStatement2.executeUpdateDelete();
                    jb2Var2.m4444c(jb0Var2);
                    it5 = it6;
                }
                ip2 ip2VarM4191b = ip2Var.m4191b(jM4442a);
                if (((Map) ry0Var.f11744d).containsKey(num)) {
                    C1100zk c1100zk = AbstractC0074bl.f1327b;
                    gi2 gi2Var4 = gi2.f4541b;
                    ip2 ip2VarM4190a = ip2VarM4191b.m4190a(c1100zk, gi2Var4);
                    ip2VarM4191b = new ip2(ip2VarM4190a.f5713a, ip2VarM4190a.f5714b, ip2VarM4190a.f5715c, ip2VarM4190a.f5716d, ip2VarM4190a.f5717e, gi2Var4, ip2VarM4190a.f5719g, null);
                } else if (!abstractC0074bl.isEmpty()) {
                    ip2VarM4191b = ip2VarM4191b.m4190a(abstractC0074bl, (gi2) ry0Var.f11742b);
                }
                sparseArray.put(iIntValue, ip2VarM4191b);
                if (C1019xd.m8530g(ip2Var, ip2VarM4191b, hp2Var)) {
                    ub2Var.m7680e(ip2VarM4191b);
                }
                it = it2;
                ob2Var = ob2Var3;
                gi2Var = gi2Var3;
            }
        }
        gi2 gi2Var5 = gi2Var;
        ob2 ob2Var5 = ob2Var;
        Map map2 = (Map) ry0Var.f11745e;
        Set set = (Set) ry0Var.f11746f;
        for (jb0 jb0Var3 : map2.keySet()) {
            if (set.contains(jb0Var3)) {
                ob2Var5.m5839f().m4444c(jb0Var3);
            }
        }
        HashMap map3 = new HashMap();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        if2 if2Var = (if2) c1019xd.f14353f;
        HashMap mapM4032E = if2Var.m4032E(map2.keySet());
        Iterator it7 = map2.entrySet().iterator();
        while (true) {
            if (!it7.hasNext()) {
                break;
            }
            Map.Entry entry2 = (Map.Entry) it7.next();
            jb0 jb0Var4 = (jb0) entry2.getKey();
            kp1 kp1Var = (kp1) entry2.getValue();
            kp1 kp1Var2 = (kp1) mapM4032E.get(jb0Var4);
            if (kp1Var.m4851d() != kp1Var2.m4851d()) {
                hashSet.add(jb0Var4);
            }
            if (li2.m5061b(kp1Var.f6891b, 3) && kp1Var.f6892c.equals(gi2.f4541b)) {
                arrayList.add(kp1Var.f6890a);
                map3.put(jb0Var4, kp1Var);
            } else if (!kp1Var2.m4852e() || kp1Var.f6892c.compareTo(kp1Var2.f6892c) > 0 || (kp1Var.f6892c.compareTo(kp1Var2.f6892c) == 0 && (kp1Var2.m4850c() || li2.m5061b(kp1Var2.f6895f, 2)))) {
                iw2.m4271v(true ^ gi2.f4541b.equals(kp1Var.f6893d), "Cannot add a document when the remote version is zero", new Object[0]);
                if2Var.m4057e(kp1Var, kp1Var.f6893d);
                map3.put(jb0Var4, kp1Var);
            } else {
                xx0.m8677e(1, "LocalStore", "Ignoring outdated watch update for %s.Current version: %s  Watch version: %s", jb0Var4, kp1Var2.f6892c, kp1Var.f6892c);
            }
        }
        if2Var.m4062g0(arrayList);
        gi2 gi2VarM7677b = ub2Var.m7677b();
        if (!gi2Var5.equals(gi2.f4541b)) {
            iw2.m4271v(gi2Var5.compareTo(gi2VarM7677b) >= 0, "Watch stream reverted to previous snapshot?? (%s < %s)", gi2Var5, gi2VarM7677b);
            ub2Var.f12730e = gi2Var5;
            ub2Var.m7681f();
        }
        return ((if2) c1019xd.f14354g).m4041Q(map3, hashSet);
    }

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
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i = 0;
        switch (this.f13069a) {
            case 3:
                Task task2 = (Task) this.f13070b;
                gn1 gn1Var = (gn1) this.f13071c;
                Task task3 = (Task) this.f13072d;
                fn1 fn1Var = new fn1();
                if (task2.isSuccessful()) {
                    String str = (String) task2.getResult();
                    xx0.m8677e(1, "FirestoreCallCredentials", "Successfully fetched auth token.", new Object[0]);
                    if (str != null) {
                        fn1Var.m3111f(xn0.f14514c, "Bearer ".concat(str));
                    }
                } else {
                    Exception exception = task2.getException();
                    if (exception instanceof cm0) {
                        xx0.m8677e(1, "FirestoreCallCredentials", "Firebase Auth API not available, not using authentication.", new Object[0]);
                    } else {
                        if (!(exception instanceof un0)) {
                            xx0.m8677e(2, "FirestoreCallCredentials", "Failed to get auth token: %s.", exception);
                            gn1Var.m3431a(ak2.f305j.m241g(exception));
                            return;
                        }
                        xx0.m8677e(1, "FirestoreCallCredentials", "No user signed in, not using authentication.", new Object[0]);
                    }
                }
                if (task3.isSuccessful()) {
                    String str2 = (String) task3.getResult();
                    if (str2 != null && !str2.isEmpty()) {
                        xx0.m8677e(1, "FirestoreCallCredentials", "Successfully fetched AppCheck token.", new Object[0]);
                        fn1Var.m3111f(xn0.f14515d, str2);
                    }
                } else {
                    Exception exception2 = task3.getException();
                    if (!(exception2 instanceof cm0)) {
                        xx0.m8677e(2, "FirestoreCallCredentials", "Failed to get AppCheck token: %s.", exception2);
                        gn1Var.m3431a(ak2.f305j.m241g(exception2));
                        return;
                    }
                    xx0.m8677e(1, "FirestoreCallCredentials", "Firebase AppCheck API not available.", new Object[0]);
                }
                wx0.m8393q("apply() or fail() already called", !gn1Var.f4593j);
                fn1 fn1Var2 = gn1Var.f4586c;
                fn1Var2.m3109d(fn1Var);
                C0548kx c0548kx = gn1Var.f4588e;
                C0548kx c0548kxM4896a = c0548kx.m4896a();
                try {
                    InterfaceC0469ir interfaceC0469irMo3091e = gn1Var.f4584a.mo3091e(gn1Var.f4585b, fn1Var2, gn1Var.f4587d, gn1Var.f4590g);
                    c0548kx.m4897c(c0548kxM4896a);
                    gn1Var.m3432b(interfaceC0469irMo3091e);
                    return;
                } catch (Throwable th) {
                    c0548kx.m4897c(c0548kxM4896a);
                    throw th;
                }
            default:
                ao0 ao0Var = (ao0) this.f13070b;
                AbstractC0772qq[] abstractC0772qqArr = (AbstractC0772qq[]) this.f13071c;
                d10 d10Var = (d10) this.f13072d;
                ao0Var.getClass();
                AbstractC0772qq abstractC0772qq = (AbstractC0772qq) task.getResult();
                abstractC0772qqArr[0] = abstractC0772qq;
                yn0 yn0Var = new yn0(ao0Var, d10Var, abstractC0772qqArr);
                fn1 fn1Var3 = new fn1();
                fn1Var3.m3111f(ao0.f884g, ao0.f887j + " fire/27.1.0 grpc/");
                fn1Var3.m3111f(ao0.f885h, ao0Var.f892e);
                fn1Var3.m3111f(ao0.f886i, ao0Var.f892e);
                pm0 pm0Var = ao0Var.f893f;
                if (pm0Var != null) {
                    d12 d12Var = pm0Var.f10385b;
                    d12 d12Var2 = pm0Var.f10384a;
                    if (d12Var2.get() != null && d12Var.get() != null) {
                        int iM5079t = li2.m5079t(((x40) ((y11) d12Var2.get())).m8472a());
                        if (iM5079t != 0) {
                            fn1Var3.m3111f(pm0.f10381d, Integer.toString(iM5079t));
                        }
                        fn1Var3.m3111f(pm0.f10382e, ((b60) d12Var.get()).m969a());
                        vn0 vn0Var = pm0Var.f10386c;
                        if (vn0Var != null) {
                            String str3 = vn0Var.f13459b;
                            if (str3.length() != 0) {
                                fn1Var3.m3111f(pm0.f10383f, str3);
                            }
                        }
                    }
                }
                abstractC0772qq.mo3388e(yn0Var, fn1Var3);
                ((C0444i1) d10Var.f2810c).m3941h(new RunnableC0590m1(d10Var, i));
                abstractC0772qqArr[0].mo4980c(1);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        CredentialProviderPlayServicesImpl.onClearCredential$lambda$3((CancellationSignal) this.f13070b, (Executor) this.f13071c, (b00) this.f13072d, exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i = this.f13069a;
        Object obj2 = this.f13072d;
        Object obj3 = this.f13071c;
        vn1 vn1Var = (vn1) this.f13070b;
        l41 l41Var = (l41) obj3;
        switch (i) {
            case 6:
                ij1 ij1Var = vn1Var.f13468a;
                f72 f72Var = (f72) vn1.f13466h.get((fn0) obj2);
                C0729pl c0729plM8020a = vn1Var.m8020a(l41Var, (String) obj);
                c0729plM8020a.m3527d();
                C0767ql.m6786w((C0767ql) c0729plM8020a.f4710b, f72Var);
                ij1Var.m4114e(((C0767ql) c0729plM8020a.m3525b()).m6880d());
                break;
            default:
                ij1 ij1Var2 = vn1Var.f13468a;
                da0 da0Var = (da0) vn1.f13467i.get((en0) obj2);
                C0729pl c0729plM8020a2 = vn1Var.m8020a(l41Var, (String) obj);
                c0729plM8020a2.m3527d();
                C0767ql.m6785v((C0767ql) c0729plM8020a2.f4710b, da0Var);
                ij1Var2.m4114e(((C0767ql) c0729plM8020a2.m3525b()).m6880d());
                break;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f13070b;
        String str = (String) this.f13071c;
        kk2 kk2Var = (kk2) this.f13072d;
        String str2 = (String) obj;
        b02 b02VarM1746c = FirebaseMessaging.m1746c(firebaseMessaging.f2460b);
        hm0 hm0Var = firebaseMessaging.f2459a;
        hm0Var.m3763b();
        String strM3765g = "[DEFAULT]".equals(hm0Var.f5067b) ? "" : hm0Var.m3765g();
        String strM2409a = firebaseMessaging.f2468j.m2409a();
        synchronized (b02VarM1746c) {
            String strM4798a = kk2.m4798a(str2, strM2409a, System.currentTimeMillis());
            if (strM4798a != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) b02VarM1746c.f1076a).edit();
                editorEdit.putString(strM3765g + "|T|" + str + "|*", strM4798a);
                editorEdit.commit();
            }
        }
        if (firebaseMessaging.f2462d.m7145d() || kk2Var == null || !str2.equals(kk2Var.f6828a)) {
            hm0 hm0Var2 = firebaseMessaging.f2459a;
            hm0Var2.m3763b();
            if ("[DEFAULT]".equals(hm0Var2.f5067b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    hm0Var2.m3763b();
                }
                boolean zM7145d = firebaseMessaging.f2462d.m7145d();
                Intent intent = new Intent();
                intent.putExtra("token", str2);
                if (zM7145d) {
                    intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
                } else {
                    intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
                }
                new C0097c8(firebaseMessaging.f2460b, 1).m1344u(intent);
            }
        }
        return Tasks.forResult(str2);
    }
}
