# DuoFold: Dolphin is minified as part of the DuoFold app. Its native code looks up Java classes, methods and fields by name (JNI), so nothing in it is renamed
# or removed.
-keep class org.dolphinemu.dolphinemu.** { *; }
-keep class androidx.core.util.Pair { <init>(java.lang.Object, java.lang.Object); }
-dontwarn org.bouncycastle.jsse.BCSSLParameters
-dontwarn org.bouncycastle.jsse.BCSSLSocket
-dontwarn org.bouncycastle.jsse.provider.BouncyCastleJsseProvider
-dontwarn org.conscrypt.Conscrypt$Version
-dontwarn org.conscrypt.Conscrypt
-dontwarn org.conscrypt.ConscryptHostnameVerifier
-dontwarn org.openjsse.javax.net.ssl.SSLParameters
-dontwarn org.openjsse.javax.net.ssl.SSLSocket
-dontwarn org.openjsse.net.ssl.OpenJSSE
