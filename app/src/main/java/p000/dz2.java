package p000;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class dz2 {
    /* JADX INFO: renamed from: a */
    public static String[] m2483a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    /* JADX INFO: renamed from: b */
    public static C0365fx m2484b(View view, C0365fx c0365fx) {
        ContentInfo contentInfoMo2416j = c0365fx.f4244a.mo2416j();
        Objects.requireNonNull(contentInfoMo2416j);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoMo2416j);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoMo2416j ? c0365fx : new C0365fx(new ja2(contentInfoPerformReceiveContent));
    }
}
