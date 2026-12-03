package p000;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public interface na1 {

    /* JADX INFO: renamed from: a */
    public static final Charset f8329a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b */
    void mo1286b(MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
