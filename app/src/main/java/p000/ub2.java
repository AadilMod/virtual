package p000;

import android.database.Cursor;

/* JADX INFO: loaded from: classes.dex */
public final class ub2 {

    /* JADX INFO: renamed from: a */
    public final ob2 f12726a;

    /* JADX INFO: renamed from: b */
    public final C0777qv f12727b;

    /* JADX INFO: renamed from: c */
    public int f12728c;

    /* JADX INFO: renamed from: d */
    public long f12729d;

    /* JADX INFO: renamed from: e */
    public gi2 f12730e = gi2.f4541b;

    /* JADX INFO: renamed from: f */
    public long f12731f;

    public ub2(ob2 ob2Var, C0777qv c0777qv) {
        this.f12726a = ob2Var;
        this.f12727b = c0777qv;
    }

    /* JADX INFO: renamed from: a */
    public final ip2 m7676a(byte[] bArr) {
        try {
            return this.f12727b.m6863D(bp2.m1131M(bArr));
        } catch (f81 e) {
            iw2.m4262l("TargetData failed to parse: %s", e);
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final gi2 m7677b() {
        return this.f12730e;
    }

    /* JADX INFO: renamed from: c */
    public final ip2 m7678c(iw2 iw2Var) {
        String strM4276e = iw2Var.m4276e();
        s31 s31VarM5840g = this.f12726a.m5840g("SELECT target_proto FROM targets WHERE canonical_id = ?");
        s31VarM5840g.m7203m(strM4276e);
        Cursor cursorM7194V = s31VarM5840g.m7194V();
        ip2 ip2Var = null;
        while (cursorM7194V.moveToNext()) {
            try {
                ip2 ip2VarM7676a = m7676a(cursorM7194V.getBlob(0));
                if (iw2Var.equals(ip2VarM7676a.f5713a)) {
                    ip2Var = ip2VarM7676a;
                }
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
        cursorM7194V.close();
        return ip2Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m7679d(ip2 ip2Var) {
        int i = ip2Var.f5714b;
        iw2 iw2Var = ip2Var.f5713a;
        String strM4276e = iw2Var.m4276e();
        gi2 gi2Var = ip2Var.f5717e;
        fr2 fr2Var = gi2Var.f4542a;
        C0777qv c0777qv = this.f12727b;
        c0777qv.getClass();
        q22 q22Var = ip2Var.f5716d;
        q22 q22Var2 = q22.f10639a;
        iw2.m4271v(q22Var2.equals(q22Var), "Only queries with purpose %s may be stored, got %s", q22Var2, q22Var);
        so2 so2VarM1130L = bp2.m1130L();
        so2VarM1130L.m3527d();
        bp2.m1135w((bp2) so2VarM1130L.f4710b, i);
        long j = ip2Var.f5715c;
        so2VarM1130L.m3527d();
        bp2.m1129B((bp2) so2VarM1130L.f4710b, j);
        x30 x30Var = (x30) c0777qv.f11180b;
        er2 er2VarM8453l = x30.m8453l(ip2Var.f5718f.f4542a);
        so2VarM1130L.m3527d();
        bp2.m1136x((bp2) so2VarM1130L.f4710b, er2VarM8453l);
        er2 er2VarM8453l2 = x30.m8453l(gi2Var.f4542a);
        so2VarM1130L.m3527d();
        bp2.m1138z((bp2) so2VarM1130L.f4710b, er2VarM8453l2);
        AbstractC0074bl abstractC0074bl = ip2Var.f5719g;
        so2VarM1130L.m3527d();
        bp2.m1128A((bp2) so2VarM1130L.f4710b, abstractC0074bl);
        iw2Var.getClass();
        if (iw2Var instanceof kp2) {
            ap2 ap2Var = ((kp2) iw2Var).f6896n;
            if (ap2Var.m602d()) {
                to2 to2VarM7783x = uo2.m7783x();
                String strM8452k = x30.m8452k(x30Var.f14219b, ap2Var.f919d);
                to2VarM7783x.m3527d();
                uo2.m7781t((uo2) to2VarM7783x.f4710b, strM8452k);
                uo2 uo2Var = (uo2) to2VarM7783x.m3525b();
                so2VarM1130L.m3527d();
                bp2.m1133u((bp2) so2VarM1130L.f4710b, uo2Var);
            } else {
                yo2 yo2VarM8461j = x30Var.m8461j(ap2Var);
                so2VarM1130L.m3527d();
                bp2.m1132t((bp2) so2VarM1130L.f4710b, yo2VarM8461j);
            }
        } else {
            vo2 vo2VarM8298x = wo2.m8298x();
            ll2 ll2VarM5543c = ((jp2) iw2Var).f6312n.m5543c();
            vo2VarM8298x.m3527d();
            wo2.m8296t((wo2) vo2VarM8298x.f4710b, ll2VarM5543c);
            so2VarM1130L.m3527d();
            bp2.m1134v((bp2) so2VarM1130L.f4710b, (wo2) vo2VarM8298x.m3525b());
        }
        this.f12726a.m5835b("INSERT OR REPLACE INTO targets (target_id, canonical_id, snapshot_version_seconds, snapshot_version_nanos, resume_token, last_listen_sequence_number, target_proto) VALUES (?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(i), strM4276e, Long.valueOf(fr2Var.f4184a), Integer.valueOf(fr2Var.f4185b), abstractC0074bl.m1087H(), Long.valueOf(j), ((bp2) so2VarM1130L.m3525b()).m6880d());
    }

    /* JADX INFO: renamed from: e */
    public final void m7680e(ip2 ip2Var) {
        boolean z;
        m7679d(ip2Var);
        int i = ip2Var.f5714b;
        boolean z2 = true;
        if (i > this.f12728c) {
            this.f12728c = i;
            z = true;
        } else {
            z = false;
        }
        long j = ip2Var.f5715c;
        if (j > this.f12729d) {
            this.f12729d = j;
        } else {
            z2 = z;
        }
        if (z2) {
            m7681f();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7681f() {
        this.f12726a.m5835b("UPDATE target_globals SET highest_target_id = ?, highest_listen_sequence_number = ?, last_remote_snapshot_version_seconds = ?, last_remote_snapshot_version_nanos = ?, target_count = ?", Integer.valueOf(this.f12728c), Long.valueOf(this.f12729d), Long.valueOf(this.f12730e.f4542a.f4184a), Integer.valueOf(this.f12730e.f4542a.f4185b), Long.valueOf(this.f12731f));
    }
}
