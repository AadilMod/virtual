package p000;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a21 {

    /* JADX INFO: renamed from: b */
    public static final zy1 f23b = new zy1("fire-global");

    /* JADX INFO: renamed from: c */
    public static final zy1 f24c = new zy1("fire-count");

    /* JADX INFO: renamed from: d */
    public static final zy1 f25d = new zy1("last-used-date");

    /* JADX INFO: renamed from: a */
    public final y81 f26a;

    public a21(Context context, String str) {
        this.f26a = new y81(context, "FirebaseHeartBeat".concat(str));
    }

    /* JADX INFO: renamed from: b */
    public static String m43b(long j) {
        if (Build.VERSION.SDK_INT < 26) {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
        }
        Instant instant = new Date(j).toInstant();
        ZoneOffset unused = ZoneOffset.UTC;
        LocalDateTime localDateTime = instant.atOffset(ZoneOffset.UTC).toLocalDateTime();
        DateTimeFormatter unused2 = DateTimeFormatter.ISO_LOCAL_DATE;
        return localDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /* JADX INFO: renamed from: c */
    public static zy1 m44c(mp1 mp1Var, String str) {
        for (Map.Entry entry : mp1Var.m5405a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((zy1) entry.getKey()).f15782a;
                        str2.getClass();
                        return new zy1(str2);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static void m45d(mp1 mp1Var, String str) {
        zy1 zy1VarM44c = m44c(mp1Var, str);
        if (zy1VarM44c == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) zx0.m9294k(mp1Var, zy1VarM44c, new HashSet()));
        hashSet.remove(str);
        if (!hashSet.isEmpty()) {
            mp1Var.m5408d(zy1VarM44c, hashSet);
        } else {
            mp1Var.m5406b();
            mp1Var.f7965a.remove(zy1VarM44c);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ArrayList m46a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strM43b = m43b(System.currentTimeMillis());
            y81 y81Var = this.f26a;
            y81Var.getClass();
            for (Map.Entry entry : ((Map) xx0.m8687q(new a30(y81Var, null, 3))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strM43b);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new C0420he(((zy1) entry.getKey()).f15782a, new ArrayList(hashSet)));
                    }
                }
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f26a.m8757a(new vt0() { // from class: z11
                    @Override // p000.vt0
                    public final Object invoke(Object obj) {
                        ((mp1) obj).m5407c(a21.f23b, Long.valueOf(jCurrentTimeMillis));
                        return null;
                    }
                });
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m47e(zy1 zy1Var, long j) {
        if (m43b(((Long) this.f26a.m8758b(zy1Var, -1L)).longValue()).equals(m43b(j))) {
            return false;
        }
        y81 y81Var = this.f26a;
        Long lValueOf = Long.valueOf(j);
        y81Var.getClass();
        return true;
    }
}
