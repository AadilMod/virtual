package p000;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class g81 extends IOException {

    /* JADX INFO: renamed from: a */
    public boolean f4393a;

    /* JADX INFO: renamed from: a */
    public static g81 m3282a() {
        return new g81("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: b */
    public static e81 m3283b() {
        return new e81("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: c */
    public static g81 m3284c() {
        return new g81("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: d */
    public static g81 m3285d() {
        return new g81("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: e */
    public static g81 m3286e() {
        return new g81("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
