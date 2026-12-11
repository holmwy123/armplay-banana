# ArmPlay's own build of the native libraries

Workflow `build-native.yml` (run by hand: Actions > Build native libraries) builds Banana Native's native host from this repository's source
(`android/host`, `dm/host`, `dm/gfx`), common flavour with Lossless Scaling frame generation, as the release `native-latest`
(`native-libs.zip`: libnxhost, libnxlaunch, libnxprofile_<title ID> for every game, libnxadreno, the two hook libraries, and BUILD.txt with the commit, games and NDK).

ArmPlay's `:banana` module uses them with `-PbananaOwnNatives=true` (Gradle property; `-PbananaOwnNativesUrl=<zip>` for another file):
they replace the release APK's libraries of the same name. The hook libraries are skipped there (ArmPlay's PS4 host ships same-named ones).
Workflow `build-pack.yml` builds the packer's native side (`android/ondevice/build.sh`: CPython 3.14, libnxpack, libzbicdec, libcra, the shader translator libdmsh_xlate, SPIRV-Tools' validator) as the release `native-pack-latest` (`pack-libs.zip`); `-PbananaOwnNatives=true` takes those too (`-PbananaOwnPackUrl=<zip>` for another file). Only the assets (Python home, tools zip, fonts, tables) still come from the release APK.

Needs a phone test before it becomes the default: build ArmPlay with the property, start a game, compare with the release APK's libraries.
