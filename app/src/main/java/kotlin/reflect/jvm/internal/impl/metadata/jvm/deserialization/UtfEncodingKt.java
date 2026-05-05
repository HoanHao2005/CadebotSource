package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: utfEncoding.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class UtfEncodingKt {
    public static final byte[] stringsToBytes(String[] strings) {
        int si;
        Intrinsics.checkNotNullParameter(strings, "strings");
        int length = strings.length;
        int i = 0;
        int length2 = 0;
        while (i < length) {
            String it = strings[i];
            i++;
            length2 += it.length();
        }
        int resultLength = length2;
        byte[] result = new byte[resultLength];
        int i2 = 0;
        int length3 = strings.length;
        int i3 = 0;
        while (i3 < length3) {
            String s = strings[i3];
            i3++;
            int length4 = s.length() - 1;
            if (length4 >= 0) {
                int i4 = 0;
                do {
                    si = i4;
                    i4++;
                    result[i2] = (byte) s.charAt(si);
                    i2++;
                } while (si != length4);
            }
        }
        if (i2 == result.length) {
            return result;
        }
        throw new AssertionError("Should have reached the end");
    }
}
