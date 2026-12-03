package p000;

import android.R;
import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import androidx.viewpager2.widget.ViewPager2;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.net.Socket;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class if2 implements hi2, tr1 {

    /* JADX INFO: renamed from: f */
    public static if2 f5499f;

    /* JADX INFO: renamed from: n */
    public static if2 f5501n;

    /* JADX INFO: renamed from: q */
    public static if2 f5504q;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5505a;

    /* JADX INFO: renamed from: b */
    public Object f5506b;

    /* JADX INFO: renamed from: c */
    public Object f5507c;

    /* JADX INFO: renamed from: d */
    public Object f5508d;

    /* JADX INFO: renamed from: e */
    public Object f5509e;

    /* JADX INFO: renamed from: m */
    public static final Object f5500m = new Object();

    /* JADX INFO: renamed from: o */
    public static final di1 f5502o = new di1(1);

    /* JADX INFO: renamed from: p */
    public static final gu2 f5503p = new gu2(2);

    /* JADX WARN: Multi-variable type inference failed */
    public if2(es1 es1Var) {
        int i;
        ArrayList arrayList;
        int i2;
        this.f5505a = 19;
        this.f5509e = new Bundle();
        this.f5508d = es1Var;
        Context context = es1Var.f3644a;
        ArrayList arrayList2 = es1Var.f3663t;
        ArrayList arrayList3 = es1Var.f3646c;
        ArrayList arrayList4 = es1Var.f3647d;
        this.f5506b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f5507c = AbstractC0595m6.m5233a(context, es1Var.f3660q);
        } else {
            this.f5507c = new Notification.Builder(context);
        }
        Notification notification = es1Var.f3662s;
        Context context2 = null;
        ((Notification.Builder) this.f5507c).setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(es1Var.f3648e).setContentText(es1Var.f3649f).setContentInfo(null).setContentIntent(es1Var.f3650g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(es1Var.f3652i).setProgress(0, 0, false);
        Notification.Builder builder = (Notification.Builder) this.f5507c;
        IconCompat iconCompat = es1Var.f3651h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.m390f(context));
        ((Notification.Builder) this.f5507c).setSubText(null).setUsesChronometer(false).setPriority(es1Var.f3653j);
        ArrayList arrayList5 = es1Var.f3645b;
        int size = arrayList5.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList5.get(i3);
            i3++;
            as1 as1Var = (as1) obj;
            if (as1Var.f952b == null && (i2 = as1Var.f955e) != 0) {
                as1Var.f952b = IconCompat.m386b(i2);
            }
            IconCompat iconCompat2 = as1Var.f952b;
            boolean z = as1Var.f953c;
            Bundle bundle = as1Var.f951a;
            ArrayList arrayList6 = arrayList5;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(iconCompat2 != null ? iconCompat2.m390f(context2) : context2, as1Var.f956f, as1Var.f957g);
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            builder2.setAllowGeneratedReplies(z);
            bundle2.putInt("android.support.action.semanticAction", 0);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 28) {
                AbstractC0940v8.m7937q(builder2);
            }
            if (i4 >= 29) {
                AbstractC0978w9.m8205i(builder2);
            }
            if (i4 >= 31) {
                fs1.m3147a(builder2);
            }
            if (i4 >= 37) {
                gs1.m3504a(builder2);
                gs1.m3505b(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", as1Var.f954d);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.f5507c).addAction(builder2.build());
            arrayList5 = arrayList6;
            context2 = null;
        }
        Bundle bundle3 = es1Var.f3657n;
        if (bundle3 != null) {
            ((Bundle) this.f5509e).putAll(bundle3);
        }
        ((Notification.Builder) this.f5507c).setShowWhen(es1Var.f3654k);
        ((Notification.Builder) this.f5507c).setLocalOnly(es1Var.f3656m);
        ((Notification.Builder) this.f5507c).setGroup(null);
        ((Notification.Builder) this.f5507c).setSortKey(null);
        ((Notification.Builder) this.f5507c).setGroupSummary(false);
        ((Notification.Builder) this.f5507c).setCategory(null);
        ((Notification.Builder) this.f5507c).setColor(es1Var.f3658o);
        ((Notification.Builder) this.f5507c).setVisibility(es1Var.f3659p);
        ((Notification.Builder) this.f5507c).setPublicVersion(null);
        ((Notification.Builder) this.f5507c).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    throw hl0.m3739d(it);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C1016xa c1016xa = new C1016xa(arrayList2.size() + arrayList.size());
                    c1016xa.addAll(arrayList);
                    c1016xa.addAll(arrayList2);
                    arrayList2 = new ArrayList(c1016xa);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                ((Notification.Builder) this.f5507c).addPerson((String) obj2);
            }
        }
        if (arrayList4.size() > 0) {
            if (es1Var.f3657n == null) {
                es1Var.f3657n = new Bundle();
            }
            Bundle bundle4 = es1Var.f3657n.getBundle("android.car.EXTENSIONS");
            bundle4 = bundle4 == null ? new Bundle() : bundle4;
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                String string = Integer.toString(i6);
                as1 as1Var2 = (as1) arrayList4.get(i6);
                Bundle bundle7 = new Bundle();
                if (as1Var2.f952b == null && (i = as1Var2.f955e) != 0) {
                    as1Var2.f952b = IconCompat.m386b(i);
                }
                IconCompat iconCompat3 = as1Var2.f952b;
                Bundle bundle8 = as1Var2.f951a;
                bundle7.putInt("icon", iconCompat3 != null ? iconCompat3.m387c() : 0);
                bundle7.putCharSequence("title", as1Var2.f956f);
                bundle7.putParcelable("actionIntent", as1Var2.f957g);
                Bundle bundle9 = bundle8 != null ? new Bundle(bundle8) : new Bundle();
                bundle9.putBoolean("android.support.allowGeneratedReplies", as1Var2.f953c);
                bundle7.putBundle("extras", bundle9);
                bundle7.putParcelableArray("remoteInputs", null);
                bundle7.putBoolean("showsUserInterface", as1Var2.f954d);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(string, bundle7);
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            if (es1Var.f3657n == null) {
                es1Var.f3657n = new Bundle();
            }
            es1Var.f3657n.putBundle("android.car.EXTENSIONS", bundle4);
            ((Bundle) this.f5509e).putBundle("android.car.EXTENSIONS", bundle5);
        }
        ((Notification.Builder) this.f5507c).setExtras(es1Var.f3657n);
        ((Notification.Builder) this.f5507c).setRemoteInputHistory(null);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            AbstractC0595m6.m5243k((Notification.Builder) this.f5507c);
            AbstractC0595m6.m5249q((Notification.Builder) this.f5507c);
            AbstractC0595m6.m5250r((Notification.Builder) this.f5507c);
            AbstractC0595m6.m5251s((Notification.Builder) this.f5507c);
            AbstractC0595m6.m5245m((Notification.Builder) this.f5507c);
            if (!TextUtils.isEmpty(es1Var.f3660q)) {
                ((Notification.Builder) this.f5507c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i7 >= 28) {
            Iterator it2 = arrayList3.iterator();
            if (it2.hasNext()) {
                throw hl0.m3739d(it2);
            }
        }
        if (i7 >= 29) {
            AbstractC0978w9.m8203g((Notification.Builder) this.f5507c, es1Var.f3661r);
            AbstractC0978w9.m8204h((Notification.Builder) this.f5507c);
        }
        if (i7 >= 36) {
            AbstractC0445i2.m3953e((Notification.Builder) this.f5507c);
        }
    }

    /* JADX INFO: renamed from: N */
    public static synchronized if2 m4022N() {
        try {
            if (f5499f == null) {
                f5499f = new if2(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5499f;
    }

    /* JADX INFO: renamed from: O */
    public static if2 m4023O(ks0 ks0Var) {
        if2 if2Var;
        synchronized (f5500m) {
            try {
                if (f5501n == null) {
                    f5501n = new if2(ks0Var.getApplicationContext());
                }
                if2Var = f5501n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return if2Var;
    }

    /* JADX INFO: renamed from: P */
    public static if2 m4024P() {
        if (f5504q == null) {
            f5504q = new if2(24);
        }
        return f5504q;
    }

    /* JADX INFO: renamed from: i0 */
    public static b41 m4025i0(Map map, Map map2, tu0 tu0Var) {
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey())) {
                map2.put((jb0) entry.getKey(), kp1.m4846f((jb0) entry.getKey()));
            }
        }
        b41 b41VarMo915w = fb0.f3858a;
        for (Map.Entry entry2 : map2.entrySet()) {
            C0834se c0834se = (C0834se) map.get(entry2.getKey());
            if (c0834se != null) {
                c0834se.f11933b.mo2191a((kp1) entry2.getValue(), mk0.f7888b, new fr2(new Date()));
            }
            if (((Boolean) tu0Var.apply((kp1) entry2.getValue())).booleanValue()) {
                b41VarMo915w = b41VarMo915w.mo915w((jb0) entry2.getKey(), (kp1) entry2.getValue());
            }
        }
        return b41VarMo915w;
    }

    /* JADX INFO: renamed from: o */
    public static m32 m4026o(List list, Map map, Comparator comparator) {
        if2 if2Var = new if2(list, map);
        Collections.sort(list, comparator);
        l32 l32Var = new l32(list.size());
        int i = l32Var.f7052b - 1;
        int size = list.size();
        while (i >= 0) {
            boolean z = (((long) (1 << i)) & l32Var.f7051a) == 0;
            int iPow = (int) Math.pow(2.0d, i);
            i--;
            size -= iPow;
            if (z) {
                if2Var.m4077p(2, iPow, size);
            } else {
                if2Var.m4077p(2, iPow, size);
                size -= iPow;
                if2Var.m4077p(1, iPow, size);
            }
        }
        va1 va1Var = (xa1) if2Var.f5508d;
        if (va1Var == null) {
            va1Var = po2.f10422e;
        }
        return new m32(va1Var, comparator);
    }

    /* JADX INFO: renamed from: x */
    public static byte[] m4027x(ob2 ob2Var, String str, int i) {
        byte[] blob;
        byte[] bArr = new byte[i];
        int length = 1;
        int length2 = 0;
        while (length <= i) {
            s31 s31VarM5840g = ob2Var.m5840g("SELECT SUBSTR(contents, ?, ?) FROM remote_documents WHERE path = ?");
            s31VarM5840g.m7203m(Integer.valueOf(length), 1048576, str);
            Cursor cursorM7194V = s31VarM5840g.m7194V();
            try {
                if (cursorM7194V.moveToFirst()) {
                    blob = cursorM7194V.getBlob(0);
                    cursorM7194V.close();
                } else {
                    cursorM7194V.close();
                    blob = null;
                }
                if (blob == null || blob.length <= 0) {
                    C0933v1.m7860g(li2.m5067h("Failed to fetch chunk for massive document at path: ", str));
                    return null;
                }
                System.arraycopy(blob, 0, bArr, length2, blob.length);
                length2 += blob.length;
                length += blob.length;
            } catch (Throwable th) {
                if (cursorM7194V != null) {
                    try {
                        cursorM7194V.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (length2 == i) {
            return bArr;
        }
        StringBuilder sb = new StringBuilder("Failed to fetch all chunks for massive document at path: ");
        sb.append(str);
        sb.append(". Expected ");
        sb.append(i);
        sb.append(" bytes, but read ");
        C0933v1.m7860g(li2.m5070k(sb, length2, " bytes."));
        return null;
    }

    /* JADX INFO: renamed from: A */
    public kp1 m4028A(jb0 jb0Var) {
        return (kp1) m4032E(Collections.singletonList(jb0Var)).get(jb0Var);
    }

    /* JADX INFO: renamed from: B */
    public wm2 m4029B(AbstractC0861t3 abstractC0861t3) {
        ArrayList arrayList = (ArrayList) this.f5508d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            wm2 wm2Var = (wm2) arrayList.get(i);
            if (wm2Var != null && wm2Var.f13974b == abstractC0861t3) {
                return wm2Var;
            }
        }
        wm2 wm2Var2 = new wm2((Context) this.f5507c, abstractC0861t3);
        arrayList.add(wm2Var2);
        return wm2Var2;
    }

    /* JADX INFO: renamed from: C */
    public ArrayList m4030C() {
        ArrayList arrayList = new ArrayList();
        for (ht0 ht0Var : ((HashMap) this.f5507c).values()) {
            if (ht0Var != null) {
                arrayList.add(ht0Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public ArrayList m4031D() {
        ArrayList arrayList = new ArrayList();
        for (ht0 ht0Var : ((HashMap) this.f5507c).values()) {
            if (ht0Var != null) {
                arrayList.add(ht0Var.f5218c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E */
    public HashMap m4032E(Iterable iterable) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            jb0 jb0Var = (jb0) it.next();
            arrayList.add(mb1.m5304h(jb0Var.f6106a));
            map.put(jb0Var, kp1.m4846f(jb0Var));
        }
        C0482j4 c0482j4 = new C0482j4((ob2) this.f5506b, arrayList);
        C1021xf c1021xf = new C1021xf();
        while (((Iterator) c0482j4.f5992f).hasNext()) {
            c0482j4.m4360r().m7209t(new kb2(this, c1021xf, map, 1));
        }
        c1021xf.m8540a();
        ((wz1) this.f5509e).m8412o((ob2) this.f5506b);
        synchronized (map) {
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F */
    public HashMap m4033F(List list, C0309ee c0309ee, int i, qb2 qb2Var, C0058b5 c0058b5, di1 di1Var) {
        fr2 fr2Var = c0309ee.f3468a.f4542a;
        jb0 jb0Var = c0309ee.f3469b;
        StringBuilder sbM4609f = jw2.m4609f(li2.m5071l(new StringBuilder("SELECT CASE WHEN LENGTH(contents) <= 1048576 THEN contents ELSE NULL END, read_time_seconds, read_time_nanos, document_type, path, LENGTH(contents) FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? "), qb2Var == null ? "" : " AND (document_type IS NULL OR document_type = ?) ", "AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) "), list.size(), " UNION ");
        sbM4609f.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        boolean z = true;
        Object[] objArr = new Object[(list.size() * ((qb2Var != null ? 1 : 0) + 9)) + 1];
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            v82 v82Var = (v82) it.next();
            String strM5304h = mb1.m5304h(v82Var);
            int i3 = i2 + 1;
            objArr[i2] = strM5304h;
            int i4 = i2 + 2;
            StringBuilder sb = new StringBuilder(strM5304h);
            int length = sb.length() - (z ? 1 : 0);
            char cCharAt = sb.charAt(length);
            Object[] objArr2 = z ? 1 : 0;
            if (cCharAt != z) {
                z = false;
            }
            StringBuilder sb2 = sbM4609f;
            Iterator it2 = it;
            iw2.m4271v(z, "successor may only operate on paths generated by encode", new Object[0]);
            sb.setCharAt(length, (char) (cCharAt + 1));
            objArr[i3] = sb.toString();
            int i5 = i2 + 3;
            objArr[i4] = Integer.valueOf(v82Var.f11958a.size() + 1);
            if (qb2Var != null) {
                objArr[i5] = Integer.valueOf(qb2Var.f10836a);
                i5 = i2 + 4;
            }
            objArr[i5] = Long.valueOf(fr2Var.f4184a);
            objArr[i5 + 1] = Long.valueOf(fr2Var.f4184a);
            objArr[i5 + 2] = Integer.valueOf(fr2Var.f4185b);
            objArr[i5 + 3] = Long.valueOf(fr2Var.f4184a);
            objArr[i5 + 4] = Integer.valueOf(fr2Var.f4185b);
            i2 = i5 + 6;
            objArr[i5 + 5] = mb1.m5304h(jb0Var.f6106a);
            it = it2;
            z = objArr2 == true ? 1 : 0;
            sbM4609f = sb2;
        }
        objArr[i2] = Integer.valueOf(i);
        C1021xf c1021xf = new C1021xf();
        HashMap map = new HashMap();
        s31 s31VarM5840g = ((ob2) this.f5506b).m5840g(sbM4609f.toString());
        s31VarM5840g.m7203m(objArr);
        s31VarM5840g.m7209t(new ib2(this, c1021xf, map, c0058b5, 1));
        c1021xf.m8540a();
        ((wz1) this.f5509e).m8412o((ob2) this.f5506b);
        synchronized (map) {
        }
        return map;
    }

    /* JADX INFO: renamed from: G */
    public synchronized ArrayList m4034G(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.f5506b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ep1 ep1Var = (ep1) obj;
            if (!arrayList.contains(ep1Var.f3606b) && ep1Var.f3605a.isAssignableFrom(cls)) {
                arrayList.add(ep1Var.f3606b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: H */
    public b41 m4035H(Iterable iterable) {
        return m4041Q(((if2) this.f5506b).m4032E(iterable), new HashSet());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0044  */
    /* JADX INFO: renamed from: I */
    public b41 m4036I(o22 o22Var, C0309ee c0309ee, di1 di1Var) {
        HashMap mapM7177C;
        HashMap mapM4038K;
        String str;
        if2 if2Var = (if2) this.f5506b;
        o22Var.getClass();
        n42 n42Var = ((m22) o22Var).f7595a;
        x30 x30Var = n42Var.f8205a;
        cy1 cy1VarM4268r = iw2.m4268r(n42Var);
        ArrayList arrayList = n42Var.f8207c;
        int i = 0;
        cy1 cy1Var = cy1.f2779b;
        if (cy1VarM4268r == cy1Var) {
            if (iw2.m4268r(n42Var) == cy1Var) {
                iw2.m4271v(!arrayList.isEmpty(), "Pipeline source is CollectionGroup but stages are empty.", new Object[0]);
                cj2 cj2Var = (cj2) AbstractC0617ms.m5426L(arrayList);
                if (cj2Var instanceof C0506js) {
                    str = ((C0506js) cj2Var).f6388c;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            iw2.m4271v(str != null, "Pipeline source type is COLLECTION_GROUP but is missing", new Object[0]);
            b41 b41VarMo915w = fb0.f3858a;
            Iterator it = ((hb2) this.f5509e).m3676c(str).iterator();
            while (it.hasNext()) {
                v82 v82Var = (v82) ((v82) it.next()).m7279d(str);
                ArrayList arrayList2 = new ArrayList(AbstractC0699os.m6302H(arrayList, 10));
                int size = arrayList.size();
                int i2 = i;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    Object c0580ls = (cj2) obj;
                    if (c0580ls instanceof C0506js) {
                        c0580ls = new C0580ls(v82Var, x30Var, m71.f7649a);
                    }
                    arrayList2.add(c0580ls);
                }
                for (Map.Entry entry : m4036I(new m22(new n42(x30Var, n42Var.f8206b, arrayList2, null)), c0309ee, di1Var)) {
                    b41VarMo915w = b41VarMo915w.mo915w((jb0) entry.getKey(), (kp1) entry.getValue());
                }
                i = 0;
            }
            return b41VarMo915w;
        }
        int i3 = c0309ee.f3470c;
        s31 s31Var = (s31) this.f5508d;
        int iOrdinal = iw2.m4268r(n42Var).ordinal();
        if (iOrdinal == 0) {
            String strM4266p = iw2.m4266p(n42Var);
            iw2.m4271v(strM4266p != null, "Pipeline source type is COLLECTION but is missing", new Object[0]);
            mapM7177C = s31Var.m7177C(v82.m7942z(strM4266p), i3);
        } else {
            if (iOrdinal != 3) {
                p41.m6413m(n42Var, "GetOverlaysForPipeline: Unrecognized pipeline source type for pipeline ");
                return null;
            }
            List listAsList = Arrays.asList(iw2.m4267q(n42Var));
            iw2.m4271v(listAsList != null, "Pipeline source type is DOCUMENTS but is missing", new Object[0]);
            TreeSet treeSet = new TreeSet();
            Iterator it2 = listAsList.iterator();
            while (it2.hasNext()) {
                treeSet.add(new jb0(v82.m7942z((String) it2.next())));
            }
            mapM7177C = s31Var.m7178D(treeSet);
        }
        int iOrdinal2 = iw2.m4268r(n42Var).ordinal();
        if (iOrdinal2 == 0) {
            mapM4038K = if2Var.m4038K(o22Var, c0309ee, mapM7177C.keySet(), di1Var);
        } else {
            if (iOrdinal2 != 3) {
                p41.m6413m(n42Var, "Invalid pipeline source to execute offline: ");
                return null;
            }
            List listAsList2 = Arrays.asList(iw2.m4267q(n42Var));
            HashSet hashSet = new HashSet();
            Iterator it3 = listAsList2.iterator();
            while (it3.hasNext()) {
                hashSet.add(new jb0(v82.m7942z((String) it3.next())));
            }
            mapM4038K = if2Var.m4032E(hashSet);
        }
        return m4025i0(mapM7177C, mapM4038K, new C1084z4(n42Var, 27));
    }

    /* JADX INFO: renamed from: J */
    public b41 m4037J(o22 o22Var, C0309ee c0309ee, di1 di1Var) {
        C0834se c0834seM7206q;
        o22Var.getClass();
        if (!(o22Var instanceof n22)) {
            return m4036I(o22Var, c0309ee, di1Var);
        }
        i22 i22Var = ((n22) o22Var).f8147a;
        v82 v82Var = i22Var.f5344e;
        if (!jb0.m4437t(v82Var) || !i22Var.f5343d.isEmpty()) {
            HashMap mapM7177C = ((s31) this.f5508d).m7177C(i22Var.f5344e, c0309ee.f3470c);
            return m4025i0(mapM7177C, ((if2) this.f5506b).m4038K(new n22(i22Var), c0309ee, mapM7177C.keySet(), di1Var), new C1084z4(i22Var, 26));
        }
        C1090za c1090za = fb0.f3858a;
        jb0 jb0Var = new jb0(v82Var);
        s31 s31Var = (s31) this.f5508d;
        s31Var.getClass();
        v82 v82Var2 = jb0Var.f6106a;
        String strM5304h = mb1.m5304h((v82) v82Var2.m7284x());
        String strM7281u = v82Var2.m7281u();
        s31 s31VarM5840g = ((ob2) s31Var.f11801b).m5840g("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id = ?");
        s31VarM5840g.m7203m((String) s31Var.f11803d, strM5304h, strM7281u);
        Cursor cursorM7194V = s31VarM5840g.m7194V();
        try {
            if (cursorM7194V.moveToFirst()) {
                c0834seM7206q = s31Var.m7206q(cursorM7194V.getBlob(0), cursorM7194V.getInt(1));
                cursorM7194V.close();
            } else {
                cursorM7194V.close();
                c0834seM7206q = null;
            }
            kp1 kp1VarM4028A = (c0834seM7206q == null || (c0834seM7206q.f11933b instanceof fw1)) ? ((if2) this.f5506b).m4028A(jb0Var) : kp1.m4846f(jb0Var);
            if (c0834seM7206q != null) {
                c0834seM7206q.f11933b.mo2191a(kp1VarM4028A, mk0.f7888b, new fr2(new Date()));
            }
            return kp1VarM4028A.m4851d() ? c1090za.mo915w(kp1VarM4028A.f6890a, kp1VarM4028A) : c1090za;
        } catch (Throwable th) {
            if (cursorM7194V != null) {
                try {
                    cursorM7194V.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: K */
    public HashMap m4038K(o22 o22Var, C0309ee c0309ee, Set set, di1 di1Var) {
        v82 v82VarM7942z;
        v82 v82Var = v82.f13205b;
        o22Var.getClass();
        if (o22Var instanceof n22) {
            v82VarM7942z = ((n22) o22Var).f8147a.f5344e;
        } else {
            String strM4266p = iw2.m4266p(((m22) o22Var).f7595a);
            iw2.m4271v(strM4266p != null, "SQLiteRemoteDocumentCache.getDocumentsMatchingQuery receives pipeline without collection source.", new Object[0]);
            v82VarM7942z = v82.m7942z(strM4266p);
        }
        return m4033F(Collections.singletonList(v82VarM7942z), c0309ee, Integer.MAX_VALUE, qb2.FOUND_DOCUMENT, new C0058b5(27, o22Var, set), di1Var);
    }

    /* JADX INFO: renamed from: L */
    public List m4039L() {
        ArrayList arrayList;
        if (((ArrayList) this.f5506b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f5506b)) {
            arrayList = new ArrayList((ArrayList) this.f5506b);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M */
    public List m4040M() {
        if (((yi1) this.f5509e) == null) {
            this.f5509e = new yi1(this);
        }
        yi1 yi1Var = (yi1) this.f5509e;
        yi1Var.getClass();
        return yi1Var;
    }

    /* JADX INFO: renamed from: Q */
    public b41 m4041Q(Map map, HashSet hashSet) {
        HashMap map2 = new HashMap();
        m4056d0(map2, map.keySet());
        b41 b41VarMo915w = fb0.f3858a;
        for (Map.Entry entry : m4081t(map, map2, hashSet).entrySet()) {
            b41VarMo915w = b41VarMo915w.mo915w((jb0) entry.getKey(), ((rv1) entry.getValue()).f11688a);
        }
        return b41VarMo915w;
    }

    /* JADX INFO: renamed from: R */
    public t61 m4042R() {
        Matcher matcher = (Matcher) this.f5506b;
        return gf2.m3340G(matcher.start(), matcher.end());
    }

    /* JADX INFO: renamed from: S */
    public oz2 m4043S(C0845sp c0845sp, String str) {
        oz2 oz2Var;
        boolean zIsInstance;
        oz2 oz2VarMo1891a;
        synchronized (((sg1) this.f5509e)) {
            try {
                sz2 sz2Var = (sz2) this.f5506b;
                sz2Var.getClass();
                oz2Var = (oz2) sz2Var.f12166a.get(str);
                Class clsM2459j = c0845sp.f12082a;
                clsM2459j.getClass();
                Map map = C0845sp.f12081b;
                map.getClass();
                Integer num = (Integer) map.get(clsM2459j);
                if (num != null) {
                    zIsInstance = lt2.m5181z(num.intValue(), oz2Var);
                } else {
                    if (clsM2459j.isPrimitive()) {
                        clsM2459j = dy0.m2459j(y52.m8739a(clsM2459j));
                    }
                    zIsInstance = clsM2459j.isInstance(oz2Var);
                }
                if (zIsInstance) {
                    rz2 rz2Var = (rz2) this.f5507c;
                    if (rz2Var instanceof sc2) {
                        sc2 sc2Var = (sc2) rz2Var;
                        oz2Var.getClass();
                        jc1 jc1Var = sc2Var.f11919d;
                        if (jc1Var != null) {
                            ev1 ev1Var = sc2Var.f11920e;
                            ev1Var.getClass();
                            lt2.m5161f(oz2Var, ev1Var, jc1Var);
                        }
                    }
                    oz2Var.getClass();
                } else {
                    jp1 jp1Var = new jp1((a00) this.f5508d);
                    jp1Var.f3a.put(my0.f8102d, str);
                    rz2 rz2Var2 = (rz2) this.f5507c;
                    try {
                        try {
                            oz2VarMo1891a = rz2Var2.mo2255e(c0845sp, jp1Var);
                        } catch (AbstractMethodError unused) {
                            oz2VarMo1891a = rz2Var2.mo2253b(dy0.m2458i(c0845sp), jp1Var);
                        }
                    } catch (AbstractMethodError unused2) {
                        oz2VarMo1891a = rz2Var2.mo1891a(dy0.m2458i(c0845sp));
                    }
                    oz2Var = oz2VarMo1891a;
                    sz2 sz2Var2 = (sz2) this.f5506b;
                    sz2Var2.getClass();
                    oz2Var.getClass();
                    oz2 oz2Var2 = (oz2) sz2Var2.f12166a.put(str, oz2Var);
                    if (oz2Var2 != null) {
                        oz2Var2.m6369a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oz2Var;
    }

    /* JADX INFO: renamed from: T */
    public boolean m4044T(Context context) {
        if (((Boolean) this.f5508d) == null) {
            this.f5508d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.f5507c).booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return ((Boolean) this.f5508d).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public boolean m4045U(Context context) {
        if (((Boolean) this.f5507c) == null) {
            this.f5507c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!((Boolean) this.f5507c).booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return ((Boolean) this.f5507c).booleanValue();
    }

    /* JADX INFO: renamed from: V */
    public boolean m4046V(C0349fh c0349fh) {
        di2 di2Var = (di2) this.f5508d;
        return (di2Var == null || c0349fh == null || di2Var.f3012a.get() != c0349fh) ? false : true;
    }

    /* JADX INFO: renamed from: W */
    public void m4047W(ht0 ht0Var) {
        hs0 hs0Var = ht0Var.f5218c;
        String str = hs0Var.f5189f;
        HashMap map = (HashMap) this.f5507c;
        if (map.get(str) != null) {
            return;
        }
        map.put(hs0Var.f5189f, ht0Var);
        if (hs0Var.f5163I) {
            boolean z = hs0Var.f5162H;
            dt0 dt0Var = (dt0) this.f5509e;
            if (z) {
                dt0Var.m2388c(hs0Var);
            } else {
                dt0Var.m2390e(hs0Var);
            }
            hs0Var.f5163I = false;
        }
        if (at0.m668F(2)) {
            hs0Var.toString();
        }
    }

    /* JADX INFO: renamed from: X */
    public void m4048X(ht0 ht0Var) {
        HashMap map = (HashMap) this.f5507c;
        hs0 hs0Var = ht0Var.f5218c;
        if (hs0Var.f5162H) {
            ((dt0) this.f5509e).m2390e(hs0Var);
        }
        if (map.get(hs0Var.f5189f) == ht0Var && ((ht0) map.put(hs0Var.f5189f, null)) != null && at0.m668F(2)) {
            hs0Var.toString();
        }
    }

    /* JADX INFO: renamed from: Y */
    public boolean m4049Y(zp1 zp1Var) {
        e51 e51Var = (e51) this.f5507c;
        return e51Var.compare((zp1) this.f5508d, zp1Var) <= 0 && e51Var.compare(zp1Var, (zp1) this.f5509e) <= 0;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m4050Z(AbstractC0861t3 abstractC0861t3, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f5506b).onActionItemClicked(m4029B(abstractC0861t3), new ll1((Context) this.f5507c, (bn2) menuItem));
    }

    @Override // p000.hi2
    /* JADX INFO: renamed from: a */
    public rh2 mo3720a() {
        return (t50) this.f5509e;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m4051a0(AbstractC0861t3 abstractC0861t3, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f5506b;
        wm2 wm2VarM4029B = m4029B(abstractC0861t3);
        ah2 ah2Var = (ah2) this.f5509e;
        Menu vl1Var = (Menu) ah2Var.get(menu);
        if (vl1Var == null) {
            vl1Var = new vl1((Context) this.f5507c, (el1) menu);
            ah2Var.put(menu, vl1Var);
        }
        return callback.onCreateActionMode(wm2VarM4029B, vl1Var);
    }

    /* JADX INFO: renamed from: b0 */
    public void m4053b0(ak2 ak2Var) {
        synchronized (this.f5506b) {
            try {
                if (((ak2) this.f5508d) != null) {
                    return;
                }
                this.f5508d = ak2Var;
                boolean zIsEmpty = ((HashSet) this.f5507c).isEmpty();
                if (zIsEmpty) {
                    ((qh1) this.f5509e).f10933E.mo1059d(ak2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.hi2
    /* JADX INFO: renamed from: c */
    public oi2 mo3721c() {
        return (u50) this.f5508d;
    }

    /* JADX INFO: renamed from: c0 */
    public void m4054c0(C0349fh c0349fh) {
        synchronized (this.f5506b) {
            try {
                if (m4046V(c0349fh)) {
                    di2 di2Var = (di2) this.f5508d;
                    if (!di2Var.f3014c) {
                        di2Var.f3014c = true;
                        ((Handler) this.f5507c).removeCallbacksAndMessages(di2Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.hi2
    public void cancel() throws IOException {
        ((Socket) this.f5506b).close();
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m4055d(na1 na1Var, hg0 hg0Var) {
        C1009x3 c1009x3 = (C1009x3) ((HashMap) this.f5507c).put(na1Var, new C1009x3(na1Var, hg0Var, (ReferenceQueue) this.f5508d));
        if (c1009x3 != null) {
            c1009x3.f14217c = null;
            c1009x3.clear();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m4056d0(Map map, Set set) {
        TreeSet treeSet = new TreeSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            jb0 jb0Var = (jb0) it.next();
            if (!map.containsKey(jb0Var)) {
                treeSet.add(jb0Var);
            }
        }
        map.putAll(((s31) this.f5508d).m7178D(treeSet));
    }

    /* JADX INFO: renamed from: e */
    public void m4057e(kp1 kp1Var, gi2 gi2Var) {
        iw2.m4271v(!gi2Var.equals(gi2.f4541b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        jb0 jb0Var = kp1Var.f6890a;
        fr2 fr2Var = gi2Var.f4542a;
        x30 x30Var = (x30) ((C0777qv) this.f5507c).f11180b;
        bk1 bk1VarM1413C = ck1.m1413C();
        if (li2.m5061b(kp1Var.f6891b, 3)) {
            nr1 nr1VarM6294y = or1.m6294y();
            String strM8459h = x30Var.m8459h(jb0Var);
            nr1VarM6294y.m3527d();
            or1.m6291t((or1) nr1VarM6294y.f4710b, strM8459h);
            er2 er2VarM8453l = x30.m8453l(kp1Var.f6892c.f4542a);
            nr1VarM6294y.m3527d();
            or1.m6292u((or1) nr1VarM6294y.f4710b, er2VarM8453l);
            or1 or1Var = (or1) nr1VarM6294y.m3525b();
            bk1VarM1413C.m3527d();
            ck1.m1416u((ck1) bk1VarM1413C.f4710b, or1Var);
        } else if (kp1Var.m4851d()) {
            bb0 bb0VarM2207A = db0.m2207A();
            String strM8459h2 = x30Var.m8459h(jb0Var);
            bb0VarM2207A.m3527d();
            db0.m2208t((db0) bb0VarM2207A.f4710b, strM8459h2);
            Map mapM7004w = kp1Var.f6894e.m9254b().m3555P().m7004w();
            bb0VarM2207A.m3527d();
            db0.m2209u((db0) bb0VarM2207A.f4710b).putAll(mapM7004w);
            er2 er2VarM8453l2 = x30.m8453l(kp1Var.f6892c.f4542a);
            bb0VarM2207A.m3527d();
            db0.m2210v((db0) bb0VarM2207A.f4710b, er2VarM8453l2);
            db0 db0Var = (db0) bb0VarM2207A.m3525b();
            bk1VarM1413C.m3527d();
            ck1.m1417v((ck1) bk1VarM1413C.f4710b, db0Var);
        } else {
            if (!li2.m5061b(kp1Var.f6891b, 4)) {
                iw2.m4262l("Cannot encode invalid document %s", kp1Var);
                throw null;
            }
            iu2 iu2VarM4590y = ju2.m4590y();
            String strM8459h3 = x30Var.m8459h(jb0Var);
            iu2VarM4590y.m3527d();
            ju2.m4587t((ju2) iu2VarM4590y.f4710b, strM8459h3);
            er2 er2VarM8453l3 = x30.m8453l(kp1Var.f6892c.f4542a);
            iu2VarM4590y.m3527d();
            ju2.m4588u((ju2) iu2VarM4590y.f4710b, er2VarM8453l3);
            ju2 ju2Var = (ju2) iu2VarM4590y.m3525b();
            bk1VarM1413C.m3527d();
            ck1.m1418w((ck1) bk1VarM1413C.f4710b, ju2Var);
        }
        boolean zM5061b = li2.m5061b(kp1Var.f6895f, 2);
        bk1VarM1413C.m3527d();
        ck1.m1415t((ck1) bk1VarM1413C.f4710b, zM5061b);
        ((ob2) this.f5506b).m5835b("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, document_type, contents) VALUES (?, ?, ?, ?, ?, ?)", mb1.m5304h(jb0Var.f6106a), Integer.valueOf(jb0Var.f6106a.f11958a.size()), Long.valueOf(fr2Var.f4184a), Integer.valueOf(fr2Var.f4185b), Integer.valueOf(qb2.m6722a(kp1Var).f10836a), ((ck1) bk1VarM1413C.m3525b()).m6880d());
        ((hb2) this.f5508d).m3675a(jb0Var.m4440s());
    }

    /* JADX INFO: renamed from: e0 */
    public void m4058e0(C1021xf c1021xf, final HashMap map, Cursor cursor, final byte[] bArr, final tu0 tu0Var) {
        final int i = cursor.getInt(1);
        final int i2 = cursor.getInt(2);
        final boolean zIsNull = cursor.isNull(3);
        final String string = cursor.getString(4);
        Runnable runnable = new Runnable() { // from class: pb2
            @Override // java.lang.Runnable
            public final void run() {
                if2 if2Var = this.f10254a;
                byte[] bArr2 = bArr;
                int i3 = i;
                int i4 = i2;
                boolean z = zIsNull;
                String str = string;
                tu0 tu0Var2 = tu0Var;
                HashMap map2 = map;
                try {
                    kp1 kp1VarM6861B = ((C0777qv) if2Var.f5507c).m6861B(ck1.m1414D(bArr2));
                    kp1VarM6861B.f6893d = new gi2(new fr2(i4, i3));
                    if (z) {
                        wz1 wz1Var = (wz1) if2Var.f5509e;
                        wz1Var.getClass();
                        ((ConcurrentHashMap) wz1Var.f14159b).putIfAbsent(new rb2(str, i3, i4), qb2.m6722a(kp1VarM6861B));
                    }
                    if (tu0Var2 == null || ((Boolean) tu0Var2.apply(kp1VarM6861B)).booleanValue()) {
                        synchronized (map2) {
                            map2.put(kp1VarM6861B.f6890a, kp1VarM6861B);
                        }
                    }
                } catch (f81 e) {
                    iw2.m4262l("MaybeDocument failed to parse: %s", e);
                    throw null;
                }
            }
        };
        if (cursor.isFirst() && cursor.isLast()) {
            runnable.run();
        } else {
            c1021xf.m8541b(runnable);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m4059f(hs0 hs0Var) {
        if (((ArrayList) this.f5506b).contains(hs0Var)) {
            qm0.m6794d(hs0Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.f5506b)) {
            ((ArrayList) this.f5506b).add(hs0Var);
        }
        hs0Var.f5195r = true;
    }

    /* JADX INFO: renamed from: f0 */
    public HashMap m4060f0(Map map) {
        int i;
        C0482j4 c0482j4 = (C0482j4) this.f5507c;
        Set setKeySet = map.keySet();
        c0482j4.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(mb1.m5304h(((jb0) it.next()).f6106a));
        }
        C0482j4 c0482j5 = new C0482j4((ob2) c0482j4.f5988b, "SELECT DISTINCT dm.batch_id, SUBSTR(m.mutations, 1, ?) FROM document_mutations dm, mutations m WHERE dm.uid = ? AND dm.path IN (", Arrays.asList(1000000, (String) c0482j4.f5991e), arrayList, ") AND dm.uid = m.uid AND dm.batch_id = m.batch_id ORDER BY dm.batch_id");
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        while (true) {
            i = 0;
            if (!((Iterator) c0482j5.f5992f).hasNext()) {
                break;
            }
            c0482j5.m4360r().m7209t(new kb2(c0482j4, hashSet, arrayList2, i));
        }
        if (c0482j5.f5987a > 1) {
            Collections.sort(arrayList2, new ib0(8));
        }
        HashMap map2 = new HashMap();
        TreeMap treeMap = new TreeMap();
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            op1 op1Var = (op1) obj;
            for (jb0 jb0Var : op1Var.m6285b()) {
                kp1 kp1Var = (kp1) map.get(jb0Var);
                if (kp1Var != null) {
                    map2.put(jb0Var, op1Var.m6284a(kp1Var, map2.containsKey(jb0Var) ? (mk0) map2.get(jb0Var) : mk0.f7888b));
                    int i2 = op1Var.f9901a;
                    if (!treeMap.containsKey(Integer.valueOf(i2))) {
                        treeMap.put(Integer.valueOf(i2), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(i2))).add(jb0Var);
                }
            }
        }
        HashSet hashSet2 = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap map3 = new HashMap();
            for (jb0 jb0Var2 : (Set) entry.getValue()) {
                if (!hashSet2.contains(jb0Var2)) {
                    np1 np1VarM5667c = np1.m5667c((kp1) map.get(jb0Var2), (mk0) map2.get(jb0Var2));
                    if (np1VarM5667c != null) {
                        map3.put(jb0Var2, np1VarM5667c);
                    }
                    hashSet2.add(jb0Var2);
                }
            }
            ((s31) this.f5508d).m7191S(((Integer) entry.getKey()).intValue(), map3);
        }
        return map2;
    }

    /* JADX INFO: renamed from: g */
    public void m4061g(tq1 tq1Var) {
        if (((LinkedHashSet) this.f5509e).add(tq1Var)) {
            ((uq1) this.f5507c).m7790a(this, tq1Var, -1);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m4062g0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        b41 b41VarMo915w = fb0.f3858a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jb0 jb0Var = (jb0) obj;
            arrayList2.add(mb1.m5304h(jb0Var.f6106a));
            b41VarMo915w = b41VarMo915w.mo915w(jb0Var, kp1.m4847g(jb0Var, gi2.f4541b));
        }
        ob2 ob2Var = (ob2) this.f5506b;
        List list = Collections.EMPTY_LIST;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ArrayList arrayList3 = new ArrayList(list);
            for (int i2 = 0; it.hasNext() && i2 < 900 - list.size(); i2++) {
                arrayList3.add(it.next());
            }
            Object[] array = arrayList3.toArray();
            ob2Var.m5835b("DELETE FROM remote_documents WHERE path IN (" + ((Object) jw2.m4609f("?", array.length, ", ")) + ")", array);
        }
        ((hb2) this.f5508d).m3681i(b41VarMo915w);
    }

    @Override // p000.tr1
    public e51 getIndex() {
        return (e51) this.f5507c;
    }

    /* JADX INFO: renamed from: h */
    public void m4063h(fu1 fu1Var, int i) {
        if (i != 1 && i != 0) {
            C0933v1.m7864k(hl0.m3740e(i, "Unsupported priority value: "));
        } else if (((LinkedHashSet) this.f5509e).add(fu1Var)) {
            ((uq1) this.f5507c).m7790a(this, fu1Var, i);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m4064h0(C0349fh c0349fh) {
        synchronized (this.f5506b) {
            try {
                if (m4046V(c0349fh)) {
                    di2 di2Var = (di2) this.f5508d;
                    if (di2Var.f3014c) {
                        di2Var.f3014c = false;
                        m4069k0(di2Var);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: i */
    public C0777qv mo4065i() {
        return (C0777qv) this.f5506b;
    }

    /* JADX INFO: renamed from: j */
    public synchronized eo1 m4066j(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.f5506b;
            int size = arrayList2.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ep1 ep1Var = (ep1) obj;
                if (((HashSet) this.f5508d).contains(ep1Var)) {
                    z = true;
                } else if (ep1Var.f3605a.isAssignableFrom(cls) && ep1Var.f3606b.isAssignableFrom(cls2)) {
                    ((HashSet) this.f5508d).add(ep1Var);
                    arrayList.add(ep1Var.f3607c.mo169s(this));
                    ((HashSet) this.f5508d).remove(ep1Var);
                }
            }
            if (arrayList.size() > 1) {
                di1 di1Var = (di1) this.f5507c;
                o51 o51Var = (o51) this.f5509e;
                di1Var.getClass();
                return new C0526kb(2, arrayList, o51Var);
            }
            if (arrayList.size() == 1) {
                return (eo1) arrayList.get(0);
            }
            if (z) {
                return f5503p;
            }
            throw new m62("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            ((HashSet) this.f5508d).clear();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j0 */
    public Object m4067j0(AbstractC0704ox abstractC0704ox) throws Throwable {
        ya2 ya2Var;
        qp1 qp1Var;
        Throwable th;
        qp1 qp1Var2;
        if2 if2Var;
        if (abstractC0704ox instanceof ya2) {
            ya2Var = (ya2) abstractC0704ox;
            int i = ya2Var.f14814e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ya2Var.f14814e = i - Integer.MIN_VALUE;
            } else {
                ya2Var = new ya2(this, abstractC0704ox);
            }
        } else {
            ya2Var = new ya2(this, abstractC0704ox);
        }
        Object obj = ya2Var.f14812c;
        int i2 = ya2Var.f14814e;
        fu2 fu2Var = fu2.f4218a;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        try {
            if (i2 == 0) {
                iw2.m4236H(obj);
                if (!(((C0581lt) this.f5507c).m6716w() instanceof y41)) {
                    return fu2Var;
                }
                sp1 sp1Var = (sp1) this.f5506b;
                ya2Var.f14810a = this;
                ya2Var.f14811b = sp1Var;
                ya2Var.f14814e = 1;
                Object objM7340d = sp1Var.m7340d(ya2Var);
                qp1Var = sp1Var;
                if (objM7340d != enumC0475iy) {
                }
                return enumC0475iy;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qp1Var2 = ya2Var.f14811b;
                if2Var = ya2Var.f14810a;
                try {
                    iw2.m4236H(obj);
                    qp1Var2 = qp1Var2;
                    ((C0581lt) if2Var.f5507c).m6689C(fu2Var);
                    ((sp1) qp1Var2).m7343g(null);
                    return fu2Var;
                } catch (Throwable th2) {
                    th = th2;
                    ((sp1) qp1Var2).m7343g(null);
                    throw th;
                }
            }
            qp1 qp1Var3 = ya2Var.f14811b;
            if2 if2Var2 = ya2Var.f14810a;
            iw2.m4236H(obj);
            qp1Var = qp1Var3;
            this = if2Var2;
            if (!(((C0581lt) this.f5507c).m6716w() instanceof y41)) {
                ((sp1) qp1Var).m7343g(null);
                return fu2Var;
            }
            ya2Var.f14810a = this;
            ya2Var.f14811b = qp1Var;
            ya2Var.f14814e = 2;
            if (this.m4084w(ya2Var) != enumC0475iy) {
                if2Var = this;
                qp1Var2 = qp1Var;
                ((C0581lt) if2Var.f5507c).m6689C(fu2Var);
                ((sp1) qp1Var2).m7343g(null);
                return fu2Var;
            }
            return enumC0475iy;
        } catch (Throwable th3) {
            qp1 qp1Var4 = qp1Var;
            th = th3;
            qp1Var2 = qp1Var4;
            ((sp1) qp1Var2).m7343g(null);
            throw th;
        }
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: k */
    public i51 mo4068k(i51 i51Var, i51 i51Var2, C0844so c0844so) {
        i51 i51Var3;
        if (i51Var2.f5391a.mo1773j()) {
            i51Var3 = new i51(jf0.f6169e, (e51) this.f5507c);
        } else {
            i51Var3 = new i51(i51Var2.f5391a.mo1770g(jf0.f6169e), i51Var2.f5393c, i51Var2.f5392b);
            Iterator it = i51Var2.iterator();
            while (it.hasNext()) {
                zp1 zp1Var = (zp1) it.next();
                if (!m4049Y(zp1Var)) {
                    i51Var3 = i51Var3.m3973q(zp1Var.f15691a, jf0.f6169e);
                }
            }
        }
        ((C0777qv) this.f5506b).mo4068k(i51Var, i51Var3, c0844so);
        return i51Var3;
    }

    /* JADX INFO: renamed from: k0 */
    public void m4069k0(di2 di2Var) {
        Handler handler = (Handler) this.f5507c;
        int i = di2Var.f3013b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : 2750;
        }
        handler.removeCallbacksAndMessages(di2Var);
        handler.sendMessageDelayed(Message.obtain(handler, 0, di2Var), i);
    }

    /* JADX INFO: renamed from: l */
    public synchronized ArrayList m4070l(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.f5506b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ep1 ep1Var = (ep1) obj;
                if (!((HashSet) this.f5508d).contains(ep1Var) && ep1Var.f3605a.isAssignableFrom(cls)) {
                    ((HashSet) this.f5508d).add(ep1Var);
                    arrayList.add(ep1Var.f3607c.mo169s(this));
                    ((HashSet) this.f5508d).remove(ep1Var);
                }
            }
        } catch (Throwable th) {
            ((HashSet) this.f5508d).clear();
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l0 */
    public void m4071l0(Intent intent) {
        synchronized (((HashMap) this.f5507c)) {
            try {
                intent.getAction();
                intent.resolveTypeIfNeeded(((Context) this.f5506b).getContentResolver());
                intent.getData();
                intent.getScheme();
                intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) ((HashMap) this.f5508d).get(intent.getAction());
                if (arrayList != null) {
                    if (z) {
                        arrayList.toString();
                    }
                    if (arrayList.size() > 0) {
                        if (arrayList.get(0) != null) {
                            throw new ClassCastException();
                        }
                        if (!z) {
                            throw null;
                        }
                        throw null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: m */
    public boolean mo4072m() {
        return true;
    }

    /* JADX INFO: renamed from: m0 */
    public Bundle m4073m0(String str, Bundle bundle) {
        HashMap map = (HashMap) this.f5508d;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }

    /* JADX INFO: renamed from: n */
    public va1 m4074n(int i, int i2) {
        Map map = (Map) this.f5507c;
        List list = (List) this.f5506b;
        if (i2 == 0) {
            return po2.f10422e;
        }
        if (i2 == 1) {
            Object obj = list.get(i);
            return new ua1(obj, map.get(obj), null, null);
        }
        int i3 = i2 / 2;
        int i4 = i + i3;
        va1 va1VarM4074n = m4074n(i, i3);
        va1 va1VarM4074n2 = m4074n(i4 + 1, i3);
        Object obj2 = list.get(i4);
        return new ua1(obj2, map.get(obj2), va1VarM4074n, va1VarM4074n2);
    }

    /* JADX INFO: renamed from: n0 */
    public void m4075n0() {
        di2 di2Var = (di2) this.f5509e;
        if (di2Var != null) {
            this.f5508d = di2Var;
            this.f5509e = null;
            C0349fh c0349fh = (C0349fh) di2Var.f3012a.get();
            if (c0349fh == null) {
                this.f5508d = null;
            } else {
                Handler handler = AbstractC0459ih.f5533x;
                handler.sendMessage(handler.obtainMessage(0, c0349fh.f3948a));
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m4076o0() {
        int iMo3434a;
        b02 b02Var = (b02) this.f5507c;
        wz1 wz1Var = (wz1) this.f5506b;
        ViewPager2 viewPager2 = (ViewPager2) this.f5509e;
        int i = R.id.accessibilityActionPageLeft;
        fz2.m3210j(viewPager2, R.id.accessibilityActionPageLeft);
        fz2.m3208h(viewPager2, 0);
        fz2.m3210j(viewPager2, R.id.accessibilityActionPageRight);
        fz2.m3208h(viewPager2, 0);
        fz2.m3210j(viewPager2, R.id.accessibilityActionPageUp);
        fz2.m3208h(viewPager2, 0);
        fz2.m3210j(viewPager2, R.id.accessibilityActionPageDown);
        fz2.m3208h(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (iMo3434a = viewPager2.getAdapter().mo3434a()) == 0 || !viewPager2.f878x) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.f864d < iMo3434a - 1) {
                fz2.m3211k(viewPager2, new C0297e2(R.id.accessibilityActionPageDown), wz1Var);
            }
            if (viewPager2.f864d > 0) {
                fz2.m3211k(viewPager2, new C0297e2(R.id.accessibilityActionPageUp), b02Var);
                return;
            }
            return;
        }
        boolean z = viewPager2.f867m.m939C() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.f864d < iMo3434a - 1) {
            fz2.m3211k(viewPager2, new C0297e2(i2), wz1Var);
        }
        if (viewPager2.f864d > 0) {
            fz2.m3211k(viewPager2, new C0297e2(i), b02Var);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m4077p(int i, int i2, int i3) {
        va1 va1VarM4074n = m4074n(i3 + 1, i2 - 1);
        Object obj = ((List) this.f5506b).get(i3);
        Map map = (Map) this.f5507c;
        xa1 wa1Var = i == 1 ? new wa1(obj, map.get(obj), null, va1VarM4074n) : new ua1(obj, map.get(obj), null, va1VarM4074n);
        if (((xa1) this.f5508d) == null) {
            this.f5508d = wa1Var;
            this.f5509e = wa1Var;
        } else {
            ((xa1) this.f5509e).mo7672o(wa1Var);
            this.f5509e = wa1Var;
        }
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: q */
    public i51 mo4078q(i51 i51Var, C1067yo c1067yo, rr1 rr1Var, iw1 iw1Var, sr1 sr1Var, C0844so c0844so) {
        if (!m4049Y(new zp1(c1067yo, rr1Var))) {
            rr1Var = jf0.f6169e;
        }
        return ((C0777qv) this.f5506b).mo4078q(i51Var, c1067yo, rr1Var, iw1Var, sr1Var, c0844so);
    }

    /* JADX INFO: renamed from: r */
    public boolean m4079r(di2 di2Var, int i) {
        C0349fh c0349fh = (C0349fh) di2Var.f3012a.get();
        if (c0349fh == null) {
            return false;
        }
        ((Handler) this.f5507c).removeCallbacksAndMessages(di2Var);
        Handler handler = AbstractC0459ih.f5533x;
        handler.sendMessage(handler.obtainMessage(1, i, 0, c0349fh.f3948a));
        return true;
    }

    /* JADX INFO: renamed from: s */
    public void m4080s(C1009x3 c1009x3) {
        j82 j82Var;
        synchronized (this) {
            ((HashMap) this.f5507c).remove(c1009x3.f14215a);
            if (c1009x3.f14216b && (j82Var = c1009x3.f14217c) != null) {
                ((bg0) this.f5509e).m1040e(c1009x3.f14215a, new hg0(j82Var, true, false, c1009x3.f14215a, (bg0) this.f5509e));
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public HashMap m4081t(Map map, Map map2, Set set) {
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        for (kp1 kp1Var : map.values()) {
            jb0 jb0Var = kp1Var.f6890a;
            C0834se c0834se = (C0834se) map2.get(jb0Var);
            if (set.contains(jb0Var) && (c0834se == null || (c0834se.f11933b instanceof fw1))) {
                map3.put(jb0Var, kp1Var);
            } else if (c0834se != null) {
                np1 np1Var = c0834se.f11933b;
                map4.put(jb0Var, np1Var.mo2193d());
                np1Var.mo2191a(kp1Var, np1Var.mo2193d(), new fr2(new Date()));
            } else {
                map4.put(jb0Var, mk0.f7888b);
            }
        }
        map4.putAll(m4060f0(map3));
        HashMap map5 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            jb0 jb0Var2 = (jb0) entry.getKey();
            kp1 kp1Var2 = (kp1) entry.getValue();
            mk0 mk0Var = (mk0) map4.get(entry.getKey());
            rv1 rv1Var = new rv1();
            rv1Var.f11688a = kp1Var2;
            rv1Var.f11689b = mk0Var;
            map5.put(jb0Var2, rv1Var);
        }
        return map5;
    }

    public String toString() {
        switch (this.f5505a) {
            case 10:
                String string = ((Socket) this.f5506b).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m4082u(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            pt1.m6575i("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((ah2) this.f5507c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                m4082u(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: v */
    public void m4083v(tq1 tq1Var, rq1 rq1Var) {
        uq1 uq1Var = (uq1) this.f5507c;
        uq1Var.getClass();
        if (uq1Var.f12940g != 0) {
            return;
        }
        hu1 hu1VarM7792c = uq1Var.m7792c(-1);
        uq1Var.f12939f = hu1VarM7792c;
        uq1Var.f12940g = -1;
        uq1Var.f12941h = tq1Var;
        if (rq1Var != null) {
            if (hu1VarM7792c != null) {
                hu1VarM7792c.f5230d.getClass();
            }
            rj2 rj2Var = uq1Var.f12934a;
            wq1 wq1Var = new wq1(rq1Var);
            rj2Var.getClass();
            rj2Var.m7039F(null, wq1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m4084w(AbstractC0704ox abstractC0704ox) {
        v20 v20Var;
        a20 a20Var;
        s30 s30Var = (s30) this.f5509e;
        if (abstractC0704ox instanceof v20) {
            v20Var = (v20) abstractC0704ox;
            int i = v20Var.f13117d;
            if ((i & Integer.MIN_VALUE) != 0) {
                v20Var.f13117d = i - Integer.MIN_VALUE;
            } else {
                v20Var = new v20(this, abstractC0704ox);
            }
        } else {
            v20Var = new v20(this, abstractC0704ox);
        }
        Object objM7165e = v20Var.f13115b;
        int i2 = v20Var.f13117d;
        if (i2 == 0) {
            iw2.m4236H(objM7165e);
            List list = (List) this.f5508d;
            EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
            if (list == null || list.isEmpty()) {
                v20Var.f13114a = this;
                v20Var.f13117d = 1;
                objM7165e = s30.m7165e(s30Var, false, v20Var);
            } else {
                kh2 kh2VarM7166f = s30Var.m7166f();
                y20 y20Var = new y20(s30Var, this, null);
                v20Var.f13114a = this;
                v20Var.f13117d = 2;
                objM7165e = kh2VarM7166f.m4784b(y20Var, v20Var);
            }
            return enumC0475iy;
        }
        if (i2 == 1) {
            this = v20Var.f13114a;
            iw2.m4236H(objM7165e);
            a20Var = (a20) objM7165e;
        } else {
            if (i2 != 2) {
                C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = v20Var.f13114a;
            iw2.m4236H(objM7165e);
            a20Var = (a20) objM7165e;
        }
        ((s30) this.f5509e).f11794n.m8169y(a20Var);
        return fu2.f4218a;
    }

    /* JADX INFO: renamed from: y */
    public hs0 m4085y(String str) {
        ht0 ht0Var = (ht0) ((HashMap) this.f5507c).get(str);
        if (ht0Var != null) {
            return ht0Var.f5218c;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public hs0 m4086z(String str) {
        for (ht0 ht0Var : ((HashMap) this.f5507c).values()) {
            if (ht0Var != null) {
                hs0 hs0VarM4086z = ht0Var.f5218c;
                if (!str.equals(hs0VarM4086z.f5189f)) {
                    hs0VarM4086z = hs0VarM4086z.f5155A.f981c.m4086z(str);
                }
                if (hs0VarM4086z != null) {
                    return hs0VarM4086z;
                }
            }
        }
        return null;
    }

    @Override // p000.tr1
    /* JADX INFO: renamed from: b */
    public i51 mo4052b(i51 i51Var, rr1 rr1Var) {
        return i51Var;
    }

    public /* synthetic */ if2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f5505a = i;
        this.f5506b = obj;
        this.f5507c = obj2;
        this.f5508d = obj3;
        this.f5509e = obj4;
    }

    public if2(InterfaceC0440hy interfaceC0440hy, p30 p30Var, k20 k20Var) {
        this.f5505a = 23;
        this.f5506b = interfaceC0440hy;
        this.f5507c = k20Var;
        this.f5508d = xk1.m8583a(Integer.MAX_VALUE, null, 6);
        this.f5509e = new C0777qv(9);
        c91 c91Var = (c91) interfaceC0440hy.mo3907b().get(w11.f13681e);
        if (c91Var != null) {
            c91Var.invokeOnCompletion(new zg2(p30Var, this));
        }
    }

    public if2(p22 p22Var) {
        zp1 zp1VarMo2591c;
        zp1 zp1VarMo2592d;
        this.f5505a = 21;
        e51 e51Var = p22Var.f10097e;
        this.f5506b = new C0777qv(e51Var, 23);
        this.f5507c = e51Var;
        if (p22Var.m6393b()) {
            if (p22Var.m6393b()) {
                C1067yo c1067yo = p22Var.f10094b;
                c1067yo = c1067yo == null ? C1067yo.f15060b : c1067yo;
                e51 e51Var2 = p22Var.f10097e;
                if (p22Var.m6393b()) {
                    zp1VarMo2591c = e51Var2.mo2591c(c1067yo, p22Var.f10093a);
                } else {
                    pt1.m6581o("Cannot get index start value if start has not been set");
                    throw null;
                }
            } else {
                pt1.m6581o("Cannot get index start name if start has not been set");
                throw null;
            }
        } else {
            zp1VarMo2591c = zp1.f15689c;
        }
        this.f5508d = zp1VarMo2591c;
        rr1 rr1Var = p22Var.f10095c;
        if (rr1Var == null) {
            zp1VarMo2592d = p22Var.f10097e.mo2592d();
        } else if (rr1Var != null) {
            C1067yo c1067yo2 = p22Var.f10096d;
            c1067yo2 = c1067yo2 == null ? C1067yo.f15061c : c1067yo2;
            e51 e51Var3 = p22Var.f10097e;
            if (rr1Var != null) {
                zp1VarMo2592d = e51Var3.mo2591c(c1067yo2, rr1Var);
            } else {
                pt1.m6581o("Cannot get index end value if start has not been set");
                throw null;
            }
        } else {
            pt1.m6581o("Cannot get index end name if start has not been set");
            throw null;
        }
        this.f5509e = zp1VarMo2592d;
    }

    public if2(vq2 vq2Var) {
        this.f5505a = 6;
        this.f5507c = cy0.m2081j();
        this.f5508d = cy0.m2081j();
        this.f5509e = cy0.m2081j();
        this.f5506b = vq2Var;
    }

    public if2(sz2 sz2Var, rz2 rz2Var, a00 a00Var) {
        this.f5505a = 27;
        sz2Var.getClass();
        a00Var.getClass();
        this.f5506b = sz2Var;
        this.f5507c = rz2Var;
        this.f5508d = a00Var;
        this.f5509e = new sg1(12);
    }

    public if2(o51 o51Var) {
        this.f5505a = 2;
        this.f5506b = new ArrayList();
        this.f5508d = new HashSet();
        this.f5509e = o51Var;
        this.f5507c = f5502o;
    }

    public if2(Socket socket) {
        this.f5505a = 10;
        this.f5506b = socket;
        this.f5507c = new AtomicInteger();
        this.f5508d = new u50(this);
        this.f5509e = new t50(this);
    }

    public if2(ArrayList arrayList, tq2 tq2Var, cw1 cw1Var, ContentResolver contentResolver) {
        this.f5505a = 3;
        this.f5506b = tq2Var;
        this.f5507c = cw1Var;
        this.f5508d = contentResolver;
        this.f5509e = arrayList;
    }

    public if2(ij1 ij1Var) {
        this.f5505a = 18;
        this.f5506b = ij1Var;
        this.f5507c = new uq1();
        new LinkedHashSet();
        this.f5508d = new LinkedHashSet();
        this.f5509e = new LinkedHashSet();
    }

    public /* synthetic */ if2(ViewGroup viewGroup, TextView textView, View view, TextView textView2, View view2, int i) {
        this.f5505a = i;
        this.f5506b = textView;
        this.f5507c = view;
        this.f5508d = textView2;
        this.f5509e = view2;
    }

    public if2(ob2 ob2Var, C0777qv c0777qv) {
        this.f5505a = 22;
        this.f5509e = new wz1(5);
        this.f5506b = ob2Var;
        this.f5507c = c0777qv;
    }

    public if2(Typeface typeface, kn1 kn1Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.f5505a = 17;
        this.f5509e = typeface;
        this.f5506b = kn1Var;
        this.f5508d = new ln1(1024);
        int iM627b = kn1Var.m627b(6);
        if (iM627b != 0) {
            int i5 = iM627b + kn1Var.f946a;
            i = ((ByteBuffer) kn1Var.f949d).getInt(((ByteBuffer) kn1Var.f949d).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.f5507c = new char[i * 2];
        int iM627b2 = kn1Var.m627b(6);
        if (iM627b2 != 0) {
            int i6 = iM627b2 + kn1Var.f946a;
            i2 = ((ByteBuffer) kn1Var.f949d).getInt(((ByteBuffer) kn1Var.f949d).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            tt2 tt2Var = new tt2(this, i7);
            jn1 jn1VarM7594b = tt2Var.m7594b();
            int iM627b3 = jn1VarM7594b.m627b(4);
            Character.toChars(iM627b3 != 0 ? ((ByteBuffer) jn1VarM7594b.f949d).getInt(iM627b3 + jn1VarM7594b.f946a) : 0, (char[]) this.f5507c, i7 * 2);
            jn1 jn1VarM7594b2 = tt2Var.m7594b();
            int iM627b4 = jn1VarM7594b2.m627b(16);
            if (iM627b4 != 0) {
                int i8 = iM627b4 + jn1VarM7594b2.f946a;
                i3 = ((ByteBuffer) jn1VarM7594b2.f949d).getInt(((ByteBuffer) jn1VarM7594b2.f949d).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                ln1 ln1Var = (ln1) this.f5508d;
                jn1 jn1VarM7594b3 = tt2Var.m7594b();
                int iM627b5 = jn1VarM7594b3.m627b(16);
                if (iM627b5 != 0) {
                    int i9 = iM627b5 + jn1VarM7594b3.f946a;
                    i4 = ((ByteBuffer) jn1VarM7594b3.f949d).getInt(((ByteBuffer) jn1VarM7594b3.f949d).getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                ln1Var.m5113a(tt2Var, 0, i4 - 1);
            } else {
                pt1.m6581o("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public if2(Context context) {
        this.f5505a = 1;
        this.f5507c = new HashMap();
        this.f5508d = new HashMap();
        this.f5509e = new ArrayList();
        this.f5506b = context;
        new HandlerC0667o4(this, context.getMainLooper());
    }

    public if2(int i) {
        this.f5505a = i;
        switch (i) {
            case 4:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0972w3(0));
                this.f5507c = new HashMap();
                this.f5508d = new ReferenceQueue();
                this.f5506b = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new RunnableC0479j1(this, 1));
                break;
            case 8:
                break;
            case 12:
                this.f5506b = new ny1(10);
                this.f5507c = new ah2(0);
                this.f5508d = new ArrayList();
                this.f5509e = new HashSet();
                break;
            case 13:
                this.f5506b = new ArrayList();
                this.f5507c = new HashMap();
                this.f5508d = new HashMap();
                break;
            case 24:
                this.f5506b = new Object();
                this.f5507c = new Handler(Looper.getMainLooper(), new ox0(this, 1));
                break;
            case 26:
                this.f5506b = new C0942va(0);
                this.f5507c = new SparseArray();
                this.f5508d = new ig1();
                this.f5509e = new C0942va(0);
                break;
            default:
                this.f5506b = null;
                this.f5507c = null;
                this.f5508d = null;
                this.f5509e = new ArrayDeque();
                break;
        }
    }

    public if2(Context context, ActionMode.Callback callback) {
        this.f5505a = 25;
        this.f5507c = context;
        this.f5506b = callback;
        this.f5508d = new ArrayList();
        this.f5509e = new ah2(0);
    }

    public if2(List list, Map map) {
        this.f5505a = 20;
        this.f5506b = list;
        this.f5507c = map;
    }

    public if2(Matcher matcher, CharSequence charSequence) {
        this.f5505a = 16;
        charSequence.getClass();
        this.f5506b = matcher;
        this.f5507c = charSequence;
        this.f5508d = new zi1(this);
    }

    public if2(s30 s30Var, List list) {
        this.f5505a = 9;
        this.f5509e = s30Var;
        this.f5506b = new sp1();
        this.f5507c = f40.m2919a();
        this.f5508d = AbstractC0617ms.m5442b0(list);
    }

    public if2(URL url, C0833sd c0833sd, String str, String str2) {
        this.f5505a = 7;
        this.f5507c = url;
        this.f5508d = c0833sd;
        this.f5509e = str;
        this.f5506b = str2;
    }

    public if2(ViewPager2 viewPager2) {
        this.f5505a = 28;
        this.f5509e = viewPager2;
        this.f5506b = new wz1(this, 9);
        this.f5507c = new b02(this);
    }

    public if2(qh1 qh1Var) {
        this.f5505a = 15;
        this.f5509e = qh1Var;
        this.f5506b = new Object();
        this.f5507c = new HashSet();
    }
}
