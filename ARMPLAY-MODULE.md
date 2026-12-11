# ArmPlay's copy of the :banana module

This branch holds the module exactly as ArmPlay builds it: Hokkaido's packaging of Banana Native (see banana/UPSTREAM.txt) plus ArmPlay's changes:

- patches/0004-armplay-pad.patch and src/main/java/dev/nxnative/android/ArmPlayHook.java: ArmPlay's own touch controls over the game (Banana's own are switched off).
- Banana's game process renamed from ":game" to ":nxgame" (ArmPlay's own game process is ":game").
- build.gradle.kts: compileSdk 35, BuildConfig application id com.armplay, libhook_impl.so and libmain_hook.so are not taken from the release APK (ps4host ships its own).
- HokkaidoInGame is implemented by ArmPlay (ArmPlayInGame.kt in the app).

Banana Native: GPL-3.0-or-later (see LICENSE.txt). Hokkaido: GPL-3.0 (banana/HOKKAIDO-LICENSE.txt).
