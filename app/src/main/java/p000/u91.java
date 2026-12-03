package p000;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class u91 implements hx2 {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f12708a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f12708a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // p000.pf0
    /* JADX INFO: renamed from: a */
    public final void mo144a(Object obj, Object obj2) {
        ((ix2) obj2).mo4279b(f12708a.format((Date) obj));
    }
}
