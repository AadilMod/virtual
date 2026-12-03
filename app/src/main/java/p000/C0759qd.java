package p000;

/* JADX INFO: renamed from: qd */
/* JADX INFO: loaded from: classes.dex */
public final class C0759qd extends AbstractC0448i5 {

    /* JADX INFO: renamed from: a */
    public final Integer f10860a;

    /* JADX INFO: renamed from: b */
    public final String f10861b;

    /* JADX INFO: renamed from: c */
    public final String f10862c;

    /* JADX INFO: renamed from: d */
    public final String f10863d;

    /* JADX INFO: renamed from: e */
    public final String f10864e;

    /* JADX INFO: renamed from: f */
    public final String f10865f;

    /* JADX INFO: renamed from: g */
    public final String f10866g;

    /* JADX INFO: renamed from: h */
    public final String f10867h;

    /* JADX INFO: renamed from: i */
    public final String f10868i;

    /* JADX INFO: renamed from: j */
    public final String f10869j;

    /* JADX INFO: renamed from: k */
    public final String f10870k;

    /* JADX INFO: renamed from: l */
    public final String f10871l;

    public C0759qd(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f10860a = num;
        this.f10861b = str;
        this.f10862c = str2;
        this.f10863d = str3;
        this.f10864e = str4;
        this.f10865f = str5;
        this.f10866g = str6;
        this.f10867h = str7;
        this.f10868i = str8;
        this.f10869j = str9;
        this.f10870k = str10;
        this.f10871l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0448i5)) {
            return false;
        }
        AbstractC0448i5 abstractC0448i5 = (AbstractC0448i5) obj;
        if (!this.f10860a.equals(((C0759qd) abstractC0448i5).f10860a)) {
            return false;
        }
        if (!this.f10861b.equals(((C0759qd) abstractC0448i5).f10861b)) {
            return false;
        }
        if (!this.f10862c.equals(((C0759qd) abstractC0448i5).f10862c)) {
            return false;
        }
        if (!this.f10863d.equals(((C0759qd) abstractC0448i5).f10863d)) {
            return false;
        }
        if (!this.f10864e.equals(((C0759qd) abstractC0448i5).f10864e)) {
            return false;
        }
        if (!this.f10865f.equals(((C0759qd) abstractC0448i5).f10865f)) {
            return false;
        }
        if (!this.f10866g.equals(((C0759qd) abstractC0448i5).f10866g)) {
            return false;
        }
        if (!this.f10867h.equals(((C0759qd) abstractC0448i5).f10867h)) {
            return false;
        }
        if (!this.f10868i.equals(((C0759qd) abstractC0448i5).f10868i)) {
            return false;
        }
        if (!this.f10869j.equals(((C0759qd) abstractC0448i5).f10869j)) {
            return false;
        }
        if (this.f10870k.equals(((C0759qd) abstractC0448i5).f10870k)) {
            return this.f10871l.equals(((C0759qd) abstractC0448i5).f10871l);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10871l.hashCode() ^ ((((((((((((((((((((((this.f10860a.hashCode() ^ 1000003) * 1000003) ^ this.f10861b.hashCode()) * 1000003) ^ this.f10862c.hashCode()) * 1000003) ^ this.f10863d.hashCode()) * 1000003) ^ this.f10864e.hashCode()) * 1000003) ^ this.f10865f.hashCode()) * 1000003) ^ this.f10866g.hashCode()) * 1000003) ^ this.f10867h.hashCode()) * 1000003) ^ this.f10868i.hashCode()) * 1000003) ^ this.f10869j.hashCode()) * 1000003) ^ this.f10870k.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f10860a);
        sb.append(", model=");
        sb.append(this.f10861b);
        sb.append(", hardware=");
        sb.append(this.f10862c);
        sb.append(", device=");
        sb.append(this.f10863d);
        sb.append(", product=");
        sb.append(this.f10864e);
        sb.append(", osBuild=");
        sb.append(this.f10865f);
        sb.append(", manufacturer=");
        sb.append(this.f10866g);
        sb.append(", fingerprint=");
        sb.append(this.f10867h);
        sb.append(", locale=");
        sb.append(this.f10868i);
        sb.append(", country=");
        sb.append(this.f10869j);
        sb.append(", mccMnc=");
        sb.append(this.f10870k);
        sb.append(", applicationBuild=");
        return li2.m5071l(sb, this.f10871l, "}");
    }
}
