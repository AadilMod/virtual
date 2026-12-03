package p000;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class f81 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f3823a;

    /* JADX INFO: renamed from: a */
    public static f81 m2992a() {
        return new f81("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: b */
    public static f81 m2993b() {
        return new f81("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: c */
    public static d81 m2994c() {
        return new d81("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: d */
    public static f81 m2995d() {
        return new f81("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: e */
    public static f81 m2996e() {
        return new f81("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: f */
    public static f81 m2997f() {
        return new f81("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: g */
    public static f81 m2998g() {
        return new f81("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
